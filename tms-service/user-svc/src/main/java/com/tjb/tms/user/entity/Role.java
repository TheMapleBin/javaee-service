package com.tjb.tms.user.entity;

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
 * @author tjb
 * @since 2026-05-14
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Table(value = "base_role", onInsert = CommonFieldSetter.class, onUpdate = CommonFieldSetter.class)
public class Role extends BaseModel implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260514L;

    private String roleName;
}