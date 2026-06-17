create table base_driver
(
    id                   int unsigned auto_increment comment '主键ID'
        primary key,
    user_id              int unsigned                         not null comment '关联用户ID（关联tms_user表的id）',
    name                 varchar(50)                          not null comment '司机姓名',
    sex                  tinyint unsigned                     null comment '性别（0：未知，1：男，2：女）',
    tel                  varchar(20)                          null comment '联系电话',
    birthday             date                                 null comment '出生日期',
    driving_license      varchar(50)                          null comment '驾驶证号',
    identification_card  varchar(18)                          null comment '身份证号',
    license_plate_number varchar(20)                          null comment '车牌号',
    create_time          datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    create_user          varchar(50)                          null comment '创建人',
    modify_time          datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    modify_user          varchar(50)                          null comment '修改人',
    is_delete            tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）'
)
    comment 'TMS司机表';

create index idx_license_plate
    on base_driver (license_plate_number)
    comment '车牌号索引';

create index idx_tel
    on base_driver (tel)
    comment '联系电话索引';

create index idx_user_id
    on base_driver (user_id)
    comment '用户ID索引';

create table base_material
(
    id            int unsigned auto_increment comment '主键ID'
        primary key,
    erp_id        varchar(50)                          not null comment 'ERP系统ID',
    material_code varchar(50)                          not null comment '物料编码',
    material_name varchar(100)                         not null comment '物料名称',
    unit          varchar(20)                          null comment '单位',
    unit_price    decimal(10, 2)                       null comment '单价',
    manufacturer  varchar(100)                         null comment '制造商',
    weight        decimal(10, 3)                       null comment '重量（单位：kg）',
    create_time   datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    create_user   varchar(50)                          null comment '创建人',
    modify_time   datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    modify_user   varchar(50)                          null comment '修改人',
    is_delete     tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）',
    constraint idx_erp_id
        unique (erp_id) comment 'ERP ID普通索引',
    constraint uk_material_code
        unique (material_code) comment '物料编码唯一索引'
)
    comment '物料表';

create table base_role
(
    id          int unsigned auto_increment comment '主键ID'
        primary key,
    role_name   varchar(50)                          not null comment '角色名称',
    create_time datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    create_user varchar(50)                          null comment '创建人',
    modify_time datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    modify_user varchar(50)                          null comment '修改人',
    is_delete   tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）',
    constraint uk_role_name
        unique (role_name) comment '角色名称唯一索引'
)
    comment 'TMS角色表';

create table base_site
(
    id          int unsigned auto_increment comment '主键ID'
        primary key,
    site_code   varchar(50)                          not null comment '站点编码',
    site_name   varchar(100)                         not null comment '站点名称',
    longitude   decimal(10, 7)                       null comment '经度（单位：度）',
    latitude    decimal(10, 7)                       null comment '纬度（单位：度）',
    province    varchar(50)                          null comment '省',
    city        varchar(50)                          null comment '市',
    district    varchar(50)                          null comment '区/县',
    address     varchar(255)                         null comment '详细地址',
    create_time datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    create_user varchar(50)                          null comment '创建人',
    modify_time datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    modify_user varchar(50)                          null comment '修改人',
    is_delete   tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）',
    constraint uk_site_code
        unique (site_code) comment '站点编码唯一索引'
)
    comment '站点表';

create table base_user
(
    id          int unsigned auto_increment comment '主键ID'
        primary key,
    username    varchar(50)                          not null comment '用户名',
    password    varchar(255)                         not null comment '密码（哈希值）',
    tel         varchar(20)                          null comment '联系电话',
    email       varchar(100)                         null comment '邮箱',
    create_time datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    create_user varchar(50)                          null comment '创建人',
    modify_time datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    modify_user varchar(50)                          null comment '修改人',
    is_delete   tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）',
    constraint uk_email
        unique (email) comment '邮箱唯一索引',
    constraint uk_username
        unique (username) comment '用户名唯一索引'
)
    comment 'TMS用户表';

create index idx_tel
    on base_user (tel)
    comment '联系电话普通索引';

create table base_warehouse
(
    id             int unsigned auto_increment comment '主键ID'
        primary key,
    warehouse_code varchar(50)                          not null comment '仓库编码',
    warehouse_name varchar(100)                         not null comment '仓库名称',
    province       varchar(50)                          null comment '省',
    city           varchar(50)                          null comment '市',
    district       varchar(50)                          null comment '区/县',
    address        varchar(255)                         null comment '详细地址',
    create_time    datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    create_user    varchar(50)                          null comment '创建人',
    modify_time    datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    modify_user    varchar(50)                          null comment '修改人',
    is_delete      tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）',
    constraint uk_warehouse_code
        unique (warehouse_code) comment '仓库编码唯一索引'
)
    comment '仓库表';

create table rel_driver_assigned_order
(
    id              int unsigned auto_increment comment '主键ID'
        primary key,
    driver_id       int unsigned                         not null comment '司机ID（关联司机表）',
    order_number    varchar(50)                          not null comment '订单号',
    delivery_status varchar(20)                          null comment '配送状态',
    create_time     datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    create_user     varchar(50)                          null comment '创建人',
    modify_time     datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    modify_user     varchar(50)                          null comment '修改人',
    is_delete       tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）'
)
    comment 'TMS司机配送订单分配表';

create index idx_driver_id
    on rel_driver_assigned_order (driver_id)
    comment '司机ID索引';

create index idx_order_number
    on rel_driver_assigned_order (order_number)
    comment '订单号索引';

create table rel_site_staff
(
    id          int unsigned auto_increment comment '主键ID'
        primary key,
    user_id     int unsigned                         not null comment '用户ID（关联tms_user表的id）',
    site_id     int unsigned                         not null comment '站点ID（关联tms_site表的id）',
    create_time datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    create_user varchar(50)                          null comment '创建人',
    modify_time datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    modify_user varchar(50)                          null comment '修改人',
    is_delete   tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）',
    constraint uk_user_site
        unique (user_id, site_id) comment '用户-站点唯一组合索引（防止重复关联）'
)
    comment 'TMS站点人员关联表';

create index idx_site_id
    on rel_site_staff (site_id)
    comment '站点ID索引';

create table rel_user_role
(
    id          int unsigned auto_increment comment '主键ID'
        primary key,
    user_id     int unsigned                         not null comment '用户ID（关联用户表）',
    role_id     int unsigned                         not null comment '角色ID（关联角色表）',
    create_time datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    create_user varchar(50)                          null comment '创建人',
    modify_time datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    modify_user varchar(50)                          null comment '修改人',
    is_delete   tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）',
    constraint uk_user_role
        unique (user_id, role_id) comment '用户-角色唯一组合索引'
)
    comment 'TMS用户角色关联表';

create index idx_role_id
    on rel_user_role (role_id)
    comment '角色ID索引';

create table tms_logistics_record
(
    id                  int unsigned auto_increment comment '主键ID'
        primary key,
    order_id            int unsigned                         not null comment '订单ID（关联订单表）',
    operator_username   varchar(50)                          not null comment '操作人用户名',
    operator_name       varchar(50)                          not null comment '操作人姓名',
    role_id             int unsigned                         not null comment '角色ID',
    role_name           varchar(50)                          not null comment '角色名称',
    operation_type      tinyint(1)                           not null comment '操作类型',
    operation_type_name varchar(50)                          not null comment '操作类型名称',
    longitude           decimal(10, 7)                       null comment '经度（单位：度）',
    latitude            decimal(10, 7)                       null comment '纬度（单位：度）',
    province            varchar(50)                          null comment '省',
    city                varchar(50)                          null comment '市',
    district            varchar(50)                          null comment '区/县',
    address             varchar(255)                         null comment '详细地址',
    create_time         datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    create_user         varchar(50)                          null comment '创建人',
    modify_time         datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    modify_user         varchar(50)                          null comment '修改人',
    is_delete           tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）'
)
    comment 'TMS物流操作记录表';

create index idx_operator_username
    on tms_logistics_record (operator_username)
    comment '操作人用户名索引';

create index idx_order_id
    on tms_logistics_record (order_id)
    comment '订单ID索引';

create index idx_role_id
    on tms_logistics_record (role_id)
    comment '角色ID索引';

create table tms_order
(
    id                int unsigned auto_increment comment '主键ID'
        primary key,
    erp_id            varchar(50)                          null comment 'ERP系统ID',
    order_code        varchar(50)                          not null comment '订单编码',
    customer          varchar(100)                         null comment '客户名称',
    order_date        date                                 null comment '订单日期',
    order_status      varchar(20)                          null comment '订单状态',
    carrier_company   varchar(100)                         null comment '承运公司',
    delivery_date     date                                 null comment '发货日期',
    warehouse_code    varchar(50)                          null comment '仓库编码',
    delivery_province varchar(50)                          null comment '收货省份',
    delivery_city     varchar(50)                          null comment '收货城市',
    delivery_district varchar(50)                          null comment '收货区/县（字段名保持原样）',
    delivery_address  varchar(255)                         null comment '收货详细地址（字段名保持原样）',
    delivery_tel      varchar(20)                          null comment '收货联系电话',
    quantity          int                                  null comment '数量',
    create_time       datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    create_user       varchar(50)                          null comment '创建人',
    modify_time       datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    modify_user       varchar(50)                          null comment '修改人',
    is_delete         tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）',
    constraint uk_order_code
        unique (order_code) comment '订单编码唯一索引'
)
    comment '订单表';

create table tms_order_item
(
    id            int unsigned auto_increment comment '主键ID'
        primary key,
    erp_id        varchar(50)                          null comment 'ERP系统ID',
    order_code    varchar(50)                          not null comment '订单编码',
    material_code varchar(50)                          not null comment '物料编码',
    material_name varchar(100)                         null comment '物料名称',
    quantity      int                                  null comment '数量',
    unit          varchar(20)                          null comment '单位',
    unit_price    decimal(10, 2)                       null comment '单价',
    manufacturer  varchar(100)                         null comment '制造商',
    create_time   datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    create_user   varchar(50)                          null comment '创建人',
    modify_time   datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    modify_user   varchar(50)                          null comment '修改人',
    is_delete     tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）'
)
    comment '订单明细表';

create index idx_material_code
    on tms_order_item (material_code)
    comment '物料编码索引';

create index idx_order_code
    on tms_order_item (order_code)
    comment '订单编码索引';

create table tms_return_order
(
    id                  bigint unsigned auto_increment comment '主键ID'
        primary key,
    return_order_code   varchar(50)                          not null comment '退货单编码',
    original_order_id   bigint unsigned                      null comment '原始订单ID（关联tms_order表的id）',
    original_order_code varchar(50)                          not null comment '原始订单编码',
    return_source       varchar(50)                          null comment '退货来源',
    return_reason_type  varchar(50)                          null comment '退货原因类型',
    return_reason       varchar(255)                         null comment '退货详细原因',
    return_status       varchar(20)                          null comment '退货单状态',
    delivery_province   varchar(50)                          null comment '收货省份',
    delivery_city       varchar(50)                          null comment '收货城市',
    delivery_district   varchar(50)                          null comment '收货区/县（字段名保持原样）',
    delivery_address    varchar(255)                         null comment '收货详细地址（字段名保持原样）',
    quantity            decimal(10, 2)                       null comment '退货数量',
    create_time         datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    create_user         varchar(50)                          null comment '创建人',
    modify_time         datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    modify_user         varchar(50)                          null comment '修改人',
    is_delete           tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）',
    constraint uk_return_order_code
        unique (return_order_code) comment '退货单编码唯一索引'
)
    comment 'TMS退货单表';

create index idx_original_order_code
    on tms_return_order (original_order_code)
    comment '原始订单编码索引';

create index idx_original_order_id
    on tms_return_order (original_order_id)
    comment '原始订单ID索引';

create table tms_return_order_item
(
    id                   int unsigned auto_increment comment '主键ID'
        primary key,
    return_order_id      int unsigned                         not null comment '退货单ID（关联tms_return_order表的id）',
    return_order_item_id int unsigned                         null comment '原始订单明细ID（若需关联原始订单明细）',
    material_code        varchar(50)                          not null comment '物料编码',
    material_name        varchar(100)                         null comment '物料名称',
    quantity             decimal(10, 2)                       null comment '原始数量',
    return_quantity      decimal(10, 2)                       null comment '退货数量',
    unit                 varchar(20)                          null comment '单位',
    unit_price           decimal(10, 2)                       null comment '单价',
    manufacturer         varchar(100)                         null comment '制造商',
    create_time          datetime   default CURRENT_TIMESTAMP not null comment '创建时间',
    create_user          varchar(50)                          null comment '创建人',
    modify_time          datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '修改时间',
    modify_user          varchar(50)                          null comment '修改人',
    is_delete            tinyint(1) default 0                 not null comment '逻辑删除标记（0：未删除，1：已删除）'
)
    comment 'TMS退货单明细表';

create index idx_material_code
    on tms_return_order_item (material_code)
    comment '物料编码索引';

create index idx_return_order_id
    on tms_return_order_item (return_order_id)
    comment '退货单ID索引';


create table base_file
(
    id                 int unsigned auto_increment comment 'Primary key'
        primary key,
    original_file_name varchar(255)                         not null comment 'Original file name',
    storage_file_name  varchar(100)                         not null comment 'Storage file name',
    module_name        varchar(50)                          null comment 'Module name',
    module_primary_key varchar(50)                          null comment 'Module primary key',
    storage_prefix     varchar(20)                          not null comment 'Storage prefix',
    file_size          bigint                               not null comment 'File size in bytes',
    content_type       varchar(50)                          not null comment 'Content type',
    create_time        datetime   default CURRENT_TIMESTAMP not null comment 'Create time',
    create_user        varchar(50)                          null comment 'Create user',
    modify_time        datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment 'Modify time',
    modify_user        varchar(50)                          null comment 'Modify user',
    is_delete          tinyint(1) default 0                 not null comment 'Logical delete flag'
)
    comment 'File management';

create table base_app_credential
(
    id          int unsigned auto_increment comment 'Primary key'
        primary key,
    app_name    varchar(100)                         not null comment 'Application name',
    app_key     varchar(64)                          not null comment 'Application key',
    app_secret  varchar(128)                         not null comment 'Application secret',
    status      tinyint(1) default 1                 not null comment 'Status: 1 enabled, 0 disabled',
    create_time datetime   default CURRENT_TIMESTAMP not null comment 'Create time',
    create_user varchar(50)                          null comment 'Create user',
    modify_time datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment 'Modify time',
    modify_user varchar(50)                          null comment 'Modify user',
    is_delete   tinyint(1) default 0                 not null comment 'Logical delete flag',
    constraint uk_app_key
        unique (app_key) comment 'Unique application key'
)
    comment 'Application credentials';

create table rel_warehouse_staff
(
    id           int unsigned auto_increment comment 'Primary key'
        primary key,
    user_id      int unsigned                         not null comment 'User id',
    warehouse_id int unsigned                         not null comment 'Warehouse id',
    create_time  datetime   default CURRENT_TIMESTAMP not null comment 'Create time',
    create_user  varchar(50)                          null comment 'Create user',
    modify_time  datetime   default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment 'Modify time',
    modify_user  varchar(50)                          null comment 'Modify user',
    is_delete    tinyint(1) default 0                 not null comment 'Logical delete flag',
    constraint uk_user_warehouse
        unique (user_id, warehouse_id) comment 'User warehouse unique index'
)
    comment 'TMS warehouse staff relation';

create index idx_warehouse_id
    on rel_warehouse_staff (warehouse_id)
    comment 'Warehouse id index';