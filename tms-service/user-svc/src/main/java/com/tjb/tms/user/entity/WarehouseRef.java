package com.tjb.tms.user.entity;

import com.mybatisflex.annotation.Table;
import com.tjb.tms.database.BaseModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author tjb
 * @since 2026-05-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Table("base_warehouse")
public class WarehouseRef extends BaseModel implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260514L;

    private String warehouseCode;
    private String warehouseName;
}