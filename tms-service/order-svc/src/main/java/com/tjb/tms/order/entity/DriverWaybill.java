package com.tjb.tms.order.entity;

import com.mybatisflex.annotation.Table;
import com.tjb.tms.database.BaseModel;
import com.tjb.tms.database.CommonFieldSetter;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * 司机运单表 实体类。
 *
 * @author tjb
 * @since 2026-06-17
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Table(value = "tms_driver_waybill", onInsert = CommonFieldSetter.class, onUpdate = CommonFieldSetter.class)
public class DriverWaybill extends BaseModel implements Serializable {

    @Serial
    private static final long serialVersionUID = 20260617L;

    /**
     * 司机账号
     */
    private String driverUsername;

    /**
     * 订单编号
     */
    private String orderCode;

    /**
     * 客户名称
     */
    private String customer;

    /**
     * 收货城市
     */
    private String deliveryCity;

    /**
     * 收货地址
     */
    private String deliveryAddress;

    /**
     * 状态（在途/到达/完成/异常完成）
     */
    private String status;

    /**
     * 接收时间
     */
    private String receiveTime;

    /**
     * 最近操作类型（接收/到达/完成/异常完成）
     */
    private String latestActionType;

    /**
     * 最近操作时间
     */
    private String latestActionTime;

    /**
     * 当前位置描述
     */
    private String currentLocationText;

    /**
     * 经度
     */
    private String longitude;

    /**
     * 纬度
     */
    private String latitude;

    /**
     * 图片数量
     */
    private Integer imageCount;

    /**
     * 图片ID列表（JSON数组字符串）
     */
    private String images;

    /**
     * 备注
     */
    private String remark;
}
