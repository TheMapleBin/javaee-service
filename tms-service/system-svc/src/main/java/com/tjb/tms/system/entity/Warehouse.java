package com.tjb.tms.system.entity;

import com.mybatisflex.annotation.Table;
import com.tjb.tms.database.BaseModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 仓库
 * @author tjb
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Table("base_warehouse")
public class Warehouse extends BaseModel {
    private String warehouseName;
    private String warehouseCode;
    private Integer siteId;
    private String address;
    private Double capacity;
    private Integer status;
}
