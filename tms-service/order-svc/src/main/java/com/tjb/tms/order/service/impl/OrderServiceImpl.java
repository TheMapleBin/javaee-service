package com.tjb.tms.order.service.impl;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.tjb.tms.common.PageQuery;
import com.tjb.tms.common.PageResult;
import com.tjb.tms.order.entity.DriverWaybill;
import com.tjb.tms.order.entity.Order;
import com.tjb.tms.order.entity.OrderItem;
import com.tjb.tms.order.mapper.OrderItemMapper;
import com.tjb.tms.order.mapper.OrderMapper;
import com.tjb.tms.order.service.DriverWaybillService;
import com.tjb.tms.order.pojo.dto.DriverWaybillActionDTO;
import com.tjb.tms.order.pojo.dto.DriverWaybillQueryDTO;
import com.tjb.tms.order.pojo.dto.DriverWaybillReceiveDTO;
import com.tjb.tms.order.pojo.dto.MaterialPageDTO;
import com.tjb.tms.order.pojo.dto.OrderDetailDTO;
import com.tjb.tms.order.pojo.dto.OrderItemSyncDTO;
import com.tjb.tms.order.pojo.dto.OrderPageDTO;
import com.tjb.tms.order.pojo.dto.OrderSyncDTO;
import com.tjb.tms.order.pojo.vo.DriverWaybillVO;
import com.tjb.tms.order.pojo.vo.MaterialVO;
import com.tjb.tms.order.pojo.vo.OrderDetailVO;
import com.tjb.tms.order.pojo.vo.OrderItemVO;
import com.tjb.tms.order.pojo.vo.OrderVO;
import com.tjb.tms.order.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static com.tjb.tms.order.entity.table.OrderItemTableDef.ORDER_ITEM;
import static com.tjb.tms.order.entity.table.OrderTableDef.ORDER;

/**
 * @author tjb
 * @since 2026-04-02
 */
@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {
    private static final DateTimeFormatter DATE_TIME = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final OrderItemMapper orderItemMapper;
    private final DriverWaybillService driverWaybillService;

    public OrderServiceImpl(OrderItemMapper orderItemMapper, DriverWaybillService driverWaybillService) {
        this.orderItemMapper = orderItemMapper;
        this.driverWaybillService = driverWaybillService;
    }

    @Override
    @Transactional
    public void sync(OrderSyncDTO dto) {
        if (!StringUtils.hasText(dto.getOrderCode())) {
            throw new IllegalArgumentException("订单号不能为空");
        }
        String orderCode = dto.getOrderCode().trim();
        Order existing = getOne(QueryWrapper.create().where(ORDER.ORDER_CODE.eq(orderCode)));
        Order order = Order.builder()
                .erpId(trimToNull(dto.getErpId()))
                .orderCode(orderCode)
                .customer(trimToNull(dto.getCustomer()))
                .orderDate(parseDate(dto.getOrderDate(), "订单日期"))
                .orderStatus(trimToNull(dto.getOrderStatus()))
                .carrierCompany(trimToNull(dto.getCarrierCompany()))
                .deliveryDate(parseDate(dto.getDeliveryDate(), "发货日期"))
                .warehouseCode(trimToNull(dto.getWarehouseCode()))
                .deliveryProvince(trimToNull(dto.getDeliveryProvince()))
                .deliveryCity(trimToNull(dto.getDeliveryCity()))
                .deliveryDistrict(trimToNull(dto.getDeliveryDistrict()))
                .deliveryAddress(trimToNull(dto.getDeliveryAddress()))
                .deliveryTel(trimToNull(dto.getDeliveryTel()))
                .quantity(dto.getQuantity())
                .build();
        if (existing == null) {
            save(order);
        } else {
            order.setId(existing.getId());
            updateById(order);
        }
        orderItemMapper.deleteByQuery(QueryWrapper.create().where(ORDER_ITEM.ORDER_CODE.eq(orderCode)));
        List<OrderItem> items = buildItems(dto, orderCode);
        if (!items.isEmpty()) {
            orderItemMapper.insertBatch(items);
        }
    }

    @Override
    public PageResult<Order> page(OrderPageDTO dto) {
        QueryWrapper qw = QueryWrapper.create();
        if (StringUtils.hasText(dto.getOrderCode())) {
            qw.and(ORDER.ORDER_CODE.like(dto.getOrderCode()));
        }
        if (StringUtils.hasText(dto.getCustomer())) {
            qw.and(ORDER.CUSTOMER.like(dto.getCustomer()));
        }
        if (StringUtils.hasText(dto.getOrderStatus())) {
            qw.and(ORDER.ORDER_STATUS.like(dto.getOrderStatus()));
        }
        if (StringUtils.hasText(dto.getKeyword())) {
            qw.and(q -> q.or(ORDER.ORDER_CODE.like(dto.getKeyword()), ORDER.CUSTOMER.like(dto.getKeyword()), ORDER.ORDER_STATUS.like(dto.getKeyword())));
        }
        qw.orderBy("create_time", false);
        Page<Order> page = mapper.paginate(Page.of(dto.safePageNumber(), dto.safePageSize()), qw);
        return PageResult.of(page.getRecords(), page.getTotalRow(), dto.safePageSize(), dto.safePageNumber());
    }

    @Override
    public Map<String, Object> detail(OrderDetailDTO dto) {
        if (!StringUtils.hasText(dto.getOrderCode())) {
            throw new IllegalArgumentException("订单号不能为空");
        }
        Order order = getOne(QueryWrapper.create().where(ORDER.ORDER_CODE.eq(dto.getOrderCode().trim())));
        if (order == null) {
            throw new IllegalArgumentException("订单不存在");
        }
        List<OrderItem> items = orderItemMapper.selectListByQuery(QueryWrapper.create().where(ORDER_ITEM.ORDER_CODE.eq(order.getOrderCode())));
        return Map.of("order", order, "items", items, "logistics", List.of());
    }

    @Override
    public PageResult<MaterialVO> materialPage(MaterialPageDTO dto) {
        QueryWrapper qw = QueryWrapper.create()
                .select("material_code", "material_name", "manufacturer", "unit",
                        "sum(quantity) as total_quantity", "avg(unit_price) as avg_unit_price",
                        "count(distinct order_code) as order_count",
                        "max(modify_time) as update_time", "max(create_time) as create_time")
                .where(ORDER_ITEM.MATERIAL_CODE.isNotNull())
                .and(ORDER_ITEM.MATERIAL_CODE.ne(""))
                .groupBy("material_code", "material_name", "manufacturer", "unit");
        List<OrderItem> aggregated = orderItemMapper.selectListByQuery(qw);
        List<MaterialVO> materials = new ArrayList<>();
        int index = 1;
        for (OrderItem item : aggregated) {
            MaterialVO vo = new MaterialVO();
            vo.setId(index++);
            vo.setMaterialCode(item.getMaterialCode());
            vo.setMaterialName(item.getMaterialName());
            vo.setManufacturer(item.getManufacturer());
            vo.setUnit(item.getUnit());
            vo.setTotalQuantity(item.getQuantity() != null ? item.getQuantity() : 0);
            vo.setAvgUnitPrice(item.getUnitPrice() != null ? item.getUnitPrice() : BigDecimal.ZERO);
            vo.setOrderCount(item.getOrderCode() != null ? Integer.parseInt(item.getOrderCode()) : 0);
            vo.setUpdateTime(item.getModifyTime() != null ? item.getModifyTime() : item.getCreateTime());
            materials.add(vo);
        }
        List<MaterialVO> filtered = materials.stream()
                .filter(material -> contains(material.getMaterialCode(), dto.getMaterialCode()))
                .filter(material -> contains(material.getMaterialName(), dto.getMaterialName()))
                .filter(material -> contains(material.getManufacturer(), dto.getManufacturer()))
                .filter(material -> !StringUtils.hasText(dto.getKeyword())
                        || contains(material.getMaterialCode(), dto.getKeyword())
                        || contains(material.getMaterialName(), dto.getKeyword())
                        || contains(material.getManufacturer(), dto.getKeyword()))
                .toList();
        return page(filtered, dto.safePageNumber(), dto.safePageSize());
    }

    @Override
    public PageResult<DriverWaybillVO> driverWaybillPage(DriverWaybillQueryDTO dto) {
        if (!StringUtils.hasText(dto.getDriverUsername())) {
            throw new IllegalArgumentException("司机账号不能为空");
        }
        QueryWrapper qw = QueryWrapper.create()
                .where("driver_username = {0}", dto.getDriverUsername())
                .orderBy("create_time", false);
        Page<DriverWaybill> page = driverWaybillService.getMapper().paginate(
                Page.of(dto.safePageNumber(), dto.safePageSize()), qw);
        List<DriverWaybillVO> vos = page.getRecords().stream().map(this::toWaybillVO).toList();
        return PageResult.of(vos, page.getTotalRow(), dto.safePageSize(), dto.safePageNumber());
    }

    @Override
    @Transactional
    public Map<String, Object> receiveDriverOrder(DriverWaybillReceiveDTO dto) {
        if (!StringUtils.hasText(dto.getDriverUsername())) {
            throw new IllegalArgumentException("司机账号不能为空");
        }
        List<String> orderCodes = parseOrderCodes(dto.getOrderCode());
        if (orderCodes.isEmpty()) {
            throw new IllegalArgumentException("订单号不能为空");
        }
        validateProof(dto.getProvince(), dto.getCity(), dto.getDistrict(), dto.getAddress(), dto.getImages());
        List<DriverWaybillVO> success = new ArrayList<>();
        List<String> failed = new ArrayList<>();
        for (String code : orderCodes) {
            Order order = getOne(QueryWrapper.create().where(ORDER.ORDER_CODE.eq(code)));
            boolean duplicate = driverWaybillService.getMapper().selectCountByQuery(
                    QueryWrapper.create().where("order_code = {0}", code).and("driver_username = {0}", dto.getDriverUsername())) > 0;
            if (order == null || duplicate) {
                failed.add(code);
                continue;
            }
            String imagesJson = toJson(dto.getImages());
            DriverWaybill entity = DriverWaybill.builder()
                    .driverUsername(dto.getDriverUsername())
                    .orderCode(order.getOrderCode())
                    .customer(order.getCustomer())
                    .deliveryCity(order.getDeliveryCity())
                    .deliveryAddress(join(order.getDeliveryDistrict(), order.getDeliveryAddress()))
                    .status("在途")
                    .receiveTime(now())
                    .latestActionType("接收")
                    .latestActionTime(now())
                    .currentLocationText(join(dto.getProvince(), dto.getCity(), dto.getDistrict(), dto.getAddress()))
                    .longitude(defaultString(dto.getLongitude()))
                    .latitude(defaultString(dto.getLatitude()))
                    .remark(defaultString(dto.getRemark()))
                    .imageCount(dto.getImages() != null ? dto.getImages().size() : 0)
                    .images(imagesJson)
                    .build();
            driverWaybillService.save(entity);
            success.add(toWaybillVO(entity));
        }
        if (success.isEmpty()) {
            throw new IllegalArgumentException("接收失败，请检查订单号和提交信息");
        }
        return Map.of("successCount", success.size(), "failedOrderCodes", failed, "list", success);
    }

    @Override
    @Transactional
    public Map<String, Object> submitDriverAction(DriverWaybillActionDTO dto) {
        if (!StringUtils.hasText(dto.getDriverUsername())) {
            throw new IllegalArgumentException("司机账号不能为空");
        }
        if (CollectionUtils.isEmpty(dto.getOrderCodes())) {
            throw new IllegalArgumentException("请先选择订单");
        }
        String actionLabel = actionLabel(dto.getActionKey());
        String status = actionStatus(dto.getActionKey());
        validateProof(dto.getProvince(), dto.getCity(), dto.getDistrict(), dto.getAddress(), dto.getImages());
        int count = 0;
        for (String code : dto.getOrderCodes()) {
            if (!StringUtils.hasText(code)) {
                continue;
            }
            DriverWaybill entity = driverWaybillService.getOne(
                    QueryWrapper.create().where("order_code = {0}", code).and("driver_username = {0}", dto.getDriverUsername()));
            if (entity == null) {
                continue;
            }
            entity.setStatus(status);
            entity.setLatestActionType(actionLabel);
            entity.setLatestActionTime(now());
            entity.setCurrentLocationText(join(dto.getProvince(), dto.getCity(), dto.getDistrict(), dto.getAddress()));
            entity.setLongitude(defaultString(dto.getLongitude()));
            entity.setLatitude(defaultString(dto.getLatitude()));
            entity.setRemark(defaultString(dto.getRemark()));
            String imagesJson = toJson(dto.getImages());
            entity.setImages(imagesJson);
            entity.setImageCount(dto.getImages() != null ? dto.getImages().size() : 0);
            driverWaybillService.updateById(entity);
            count++;
        }
        if (count == 0) {
            throw new IllegalArgumentException("未找到可更新的运单记录");
        }
        return Map.of("count", count);
    }

    @Override
    public PageResult<OrderVO> page(PageQuery query) {
        Page<Order> page = mapper.paginate(
                Page.of(query.getPageNumber(), query.getPageSize()),
                QueryWrapper.create().orderBy("create_time", false)
        );
        List<OrderVO> vos = page.getRecords().stream().map(order -> {
            OrderVO vo = new OrderVO();
            vo.setId(order.getId());
            vo.setOrderNo(order.getOrderCode());
            vo.setSenderName(order.getCustomer());
            vo.setReceiverName(order.getDeliveryAddress());
            vo.setStatus(order.getOrderStatus());
            vo.setCreateTime(order.getCreateTime());
            return vo;
        }).toList();
        return PageResult.of(vos, page.getTotalRow(), query.getPageSize(), query.getPageNumber());
    }

    @Override
    public OrderDetailVO getDetail(Integer id) {
        Order order = mapper.selectOneById(id);
        if (order == null) return null;
        OrderDetailVO vo = new OrderDetailVO();
        vo.setId(order.getId());
        vo.setOrderNo(order.getOrderCode());
        vo.setSenderName(order.getCustomer());
        vo.setSenderPhone(null);
        vo.setSenderAddress(order.getWarehouseCode());
        vo.setReceiverName(order.getDeliveryAddress());
        vo.setReceiverPhone(order.getDeliveryTel());
        vo.setReceiverAddress(join(order.getDeliveryProvince(), order.getDeliveryCity(),
                order.getDeliveryDistrict(), order.getDeliveryAddress()));
        vo.setGoodsName(null);
        vo.setWeight(null);
        vo.setVolume(null);
        vo.setStatus(order.getOrderStatus());
        vo.setCreateTime(order.getCreateTime());
        // Query order items
        List<OrderItem> items = orderItemMapper.selectListByQuery(
                QueryWrapper.create().where(ORDER_ITEM.ORDER_CODE.eq(order.getOrderCode())));
        vo.setItems(items.stream().map(item -> {
            OrderItemVO itemVO = new OrderItemVO();
            itemVO.setId(item.getId());
            itemVO.setGoodsName(item.getMaterialName());
            itemVO.setQuantity(item.getQuantity());
            itemVO.setWeight(null);
            itemVO.setVolume(null);
            return itemVO;
        }).toList());
        return vo;
    }

    private List<OrderItem> buildItems(OrderSyncDTO dto, String orderCode) {
        if (dto.getItems() == null) {
            return List.of();
        }
        List<OrderItem> items = new ArrayList<>();
        for (OrderItemSyncDTO itemDto : dto.getItems()) {
            String itemOrderCode = StringUtils.hasText(itemDto.getOrderCode()) ? itemDto.getOrderCode().trim() : orderCode;
            if (!orderCode.equals(itemOrderCode)) {
                throw new IllegalArgumentException("明细中的订单编码必须与主订单一致");
            }
            if (!StringUtils.hasText(itemDto.getMaterialCode())) {
                throw new IllegalArgumentException("物料编码不能为空");
            }
            items.add(OrderItem.builder()
                    .erpId(trimToNull(itemDto.getErpId()))
                    .orderCode(itemOrderCode)
                    .materialCode(itemDto.getMaterialCode().trim())
                    .materialName(trimToNull(itemDto.getMaterialName()))
                    .quantity(itemDto.getQuantity())
                    .unit(trimToNull(itemDto.getUnit()))
                    .unitPrice(itemDto.getUnitPrice())
                    .manufacturer(trimToNull(itemDto.getManufacturer()))
                    .build());
        }
        return items;
    }

    private void validateProof(String province, String city, String district, String address, List<Integer> images) {
        if (!StringUtils.hasText(province) || !StringUtils.hasText(city) || !StringUtils.hasText(district)) {
            throw new IllegalArgumentException("请选择省市区");
        }
        if (!StringUtils.hasText(address)) {
            throw new IllegalArgumentException("请填写详细地址");
        }
        if (images == null || images.isEmpty()) {
            throw new IllegalArgumentException("请上传图片");
        }
    }

    private DriverWaybillVO toWaybillVO(DriverWaybill entity) {
        DriverWaybillVO vo = new DriverWaybillVO();
        vo.setId(entity.getId().longValue());
        vo.setOrderCode(entity.getOrderCode());
        vo.setCustomer(entity.getCustomer());
        vo.setDeliveryCity(entity.getDeliveryCity());
        vo.setDeliveryAddress(entity.getDeliveryAddress());
        vo.setStatus(entity.getStatus());
        vo.setReceiveTime(entity.getReceiveTime());
        vo.setLatestActionType(entity.getLatestActionType());
        vo.setLatestActionTime(entity.getLatestActionTime());
        vo.setCurrentLocationText(entity.getCurrentLocationText());
        vo.setLongitude(entity.getLongitude());
        vo.setLatitude(entity.getLatitude());
        vo.setImageCount(entity.getImageCount());
        vo.setRemark(entity.getRemark());
        vo.setImages(parseImageIds(entity.getImages()));
        return vo;
    }

    private String toJson(List<Integer> ids) {
        if (ids == null || ids.isEmpty()) {
            return "[]";
        }
        return "[" + ids.stream().map(String::valueOf).reduce((a, b) -> a + "," + b).orElse("") + "]";
    }

    private List<Integer> parseImageIds(String json) {
        if (!StringUtils.hasText(json) || json.length() <= 2) {
            return new ArrayList<>();
        }
        List<Integer> ids = new ArrayList<>();
        for (String part : json.substring(1, json.length() - 1).split(",")) {
            String trimmed = part.trim();
            if (!trimmed.isEmpty()) {
                try {
                    ids.add(Integer.parseInt(trimmed));
                } catch (NumberFormatException ignored) {
                }
            }
        }
        return ids;
    }

    private List<String> parseOrderCodes(String value) {
        if (!StringUtils.hasText(value)) {
            return List.of();
        }
        return List.of(value.split("[\\s,，]+"))
                .stream()
                .map(String::trim)
                .filter(StringUtils::hasText)
                .toList();
    }

    private String actionLabel(String actionKey) {
        return switch (defaultString(actionKey)) {
            case "arrived" -> "到达";
            case "completed" -> "完成";
            case "abnormal" -> "异常完成";
            default -> throw new IllegalArgumentException("不支持的操作类型");
        };
    }

    private String actionStatus(String actionKey) {
        return switch (defaultString(actionKey)) {
            case "arrived" -> "到达";
            case "completed" -> "完成";
            case "abnormal" -> "异常完成";
            default -> throw new IllegalArgumentException("不支持的操作类型");
        };
    }

    private boolean contains(String source, String keyword) {
        return !StringUtils.hasText(keyword) || (source != null && source.contains(keyword));
    }

    private <T> PageResult<T> page(List<T> list, int pageNumber, int pageSize) {
        int from = Math.min((pageNumber - 1) * pageSize, list.size());
        int to = Math.min(from + pageSize, list.size());
        return PageResult.of(list.subList(from, to), list.size(), pageSize, pageNumber);
    }

    private LocalDate parseDate(String value, String fieldName) {
        if (!StringUtils.hasText(value)) {
            return null;
        }
        try {
            return LocalDate.parse(value.trim());
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException(fieldName + "格式必须为yyyy-MM-dd", ex);
        }
    }

    private String trimToNull(String value) {
        return StringUtils.hasText(value) ? value.trim() : null;
    }

    private String defaultString(String value) {
        return value == null ? "" : value;
    }

    private String now() {
        return LocalDateTime.now().format(DATE_TIME);
    }

    private String join(String... values) {
        return String.join("", java.util.Arrays.stream(values).filter(StringUtils::hasText).toList());
    }
}