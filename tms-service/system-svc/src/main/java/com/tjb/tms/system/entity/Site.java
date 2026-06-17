package com.tjb.tms.system.entity;

import com.mybatisflex.annotation.Table;
import com.tjb.tms.database.BaseModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 站点
 * @author tjb
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Table("base_site")
public class Site extends BaseModel {
    private String siteName;
    private String siteCode;
    private String address;
    private String contactPerson;
    private String contactPhone;
    private Integer status;
}
