package com.tjb.tms.order.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tjb.tms.app.service.AppCredentialService;
import com.tjb.tms.common.ApiResponse;
import com.tjb.tms.common.PageQuery;
import com.tjb.tms.common.PageResult;
import com.tjb.tms.order.entity.Order;
import com.tjb.tms.order.pojo.dto.DriverWaybillActionDTO;
import com.tjb.tms.order.pojo.dto.DriverWaybillQueryDTO;
import com.tjb.tms.order.pojo.dto.DriverWaybillReceiveDTO;
import com.tjb.tms.order.pojo.dto.MaterialPageDTO;
import com.tjb.tms.order.pojo.dto.OrderDetailDTO;
import com.tjb.tms.order.pojo.dto.OrderPageDTO;
import com.tjb.tms.order.pojo.dto.OrderSyncDTO;
import com.tjb.tms.order.pojo.vo.DriverWaybillVO;
import com.tjb.tms.order.pojo.vo.MaterialVO;
import com.tjb.tms.order.pojo.vo.OrderDetailVO;
import com.tjb.tms.order.pojo.vo.OrderVO;
import com.tjb.tms.order.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotBlank;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * @author tjb
 * @since 2026-04-05
 */
@RestController
@Validated
@Tag(name = "Order APIs")
public class OrderController {
    private final OrderService orderService;
    private final AppCredentialService appCredentialService;
    private final ObjectMapper objectMapper;

    public OrderController(OrderService orderService, AppCredentialService appCredentialService, ObjectMapper objectMapper) {
        this.orderService = orderService;
        this.appCredentialService = appCredentialService;
        this.objectMapper = objectMapper;
    }

    @PostMapping("/v1/order/sync")
    @Operation(summary = "Synchronize order data")
    public ApiResponse<Void> sync(@RequestBody JsonNode payload,
                                  @RequestParam("appKey") @NotBlank String appKey,
                                  @RequestParam("signature") @NotBlank String signature) {
        OrderSyncDTO dto = read(payload);
        appCredentialService.verifySignature(appKey, signature, payload);
        orderService.sync(dto);
        return ApiResponse.ok();
    }

    @PostMapping({"/v1/order/page", "/order-list"})
    public ApiResponse<PageResult<Order>> page(@RequestBody OrderPageDTO dto) {
        return ApiResponse.ok(orderService.page(dto));
    }

    @PostMapping({"/v1/order/detail", "/order-detail"})
    public ApiResponse<Map<String, Object>> detail(@RequestBody OrderDetailDTO dto) {
        return ApiResponse.ok(orderService.detail(dto));
    }

    @PostMapping({"/v1/material/page", "/material-list"})
    public ApiResponse<PageResult<MaterialVO>> materialPage(@RequestBody MaterialPageDTO dto) {
        return ApiResponse.ok(orderService.materialPage(dto));
    }

    @PostMapping({"/v1/driver/waybill/page", "/driver-waybill-list"})
    public ApiResponse<PageResult<DriverWaybillVO>> driverWaybillPage(@RequestBody DriverWaybillQueryDTO dto) {
        return ApiResponse.ok(orderService.driverWaybillPage(dto));
    }

    @PostMapping({"/v1/driver/waybill/receive", "/driver-waybill-receive"})
    public ApiResponse<Map<String, Object>> receive(@RequestBody DriverWaybillReceiveDTO dto) {
        return ApiResponse.ok(orderService.receiveDriverOrder(dto));
    }

    @PostMapping({"/v1/driver/waybill/action", "/driver-waybill-action"})
    public ApiResponse<Map<String, Object>> action(@RequestBody DriverWaybillActionDTO dto) {
        return ApiResponse.ok(orderService.submitDriverAction(dto));
    }

    @PostMapping("/page")
    public ApiResponse<PageResult<OrderVO>> page(@RequestBody PageQuery query) {
        return ApiResponse.ok(orderService.page(query));
    }

    @GetMapping("/{id}")
    public ApiResponse<OrderDetailVO> detail(@PathVariable Integer id) {
        return ApiResponse.ok(orderService.getDetail(id));
    }

    private OrderSyncDTO read(JsonNode payload) {
        if (payload == null || payload.isNull()) {
            throw new IllegalArgumentException("请求体不能为空");
        }
        try {
            return objectMapper.treeToValue(payload, OrderSyncDTO.class);
        } catch (JsonProcessingException ex) {
            throw new IllegalArgumentException("请求体不是合法JSON", ex);
        }
    }
}