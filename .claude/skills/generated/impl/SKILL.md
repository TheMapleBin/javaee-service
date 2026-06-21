---
name: impl
description: "Skill for the Impl area of javaee-service. 137 symbols across 39 files."
---

# Impl

137 symbols | 39 files | Cohesion: 78%

## When to Use

- Working with code in `tms-service/`
- Understanding how DriverVO, OrderVO, MaterialVO work
- Modifying impl-related functionality

## Key Files

| File | Symbols |
|------|---------|
| `tms-service/order-svc/src/main/java/com/tjb/tms/order/service/impl/OrderServiceImpl.java` | page, materialPage, driverWaybillPage, page, contains (+16) |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/impl/StaffServiceImpl.java` | stationPage, warehousePage, keyword, contains, addStation (+11) |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/impl/DriverServiceImpl.java` | page, toVO, contains, add, update (+5) |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/impl/RoleServiceImpl.java` | listAll, nameById, toVO, code, fallbackRoles (+3) |
| `tms-service/common/src/main/java/com/tjb/tms/common/volcengine/VikingDbFilters.java` | publicOrOwnedByUser, must, and, or, logical (+1) |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/impl/UserServiceImpl.java` | page, bind, emailExists, trimToNull, bindRoleIfPresent (+1) |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/StaffService.java` | addStation, updateStation, addWarehouse, updateWarehouse, deleteStation (+1) |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/controller/StaffController.java` | addStation, updateStation, addWarehouse, updateWarehouse, deleteStation (+1) |
| `tms-service/order-svc/src/main/java/com/tjb/tms/order/service/OrderService.java` | page, page, receiveDriverOrder, submitDriverAction |
| `tms-service/order-svc/src/main/java/com/tjb/tms/order/controller/OrderController.java` | page, page, receive, action |

## Entry Points

Start here when exploring this area:

- **`DriverVO`** (Class) — `tms-service/user-svc/src/main/java/com/tjb/tms/user/pojo/vo/DriverVO.java:13`
- **`OrderVO`** (Class) — `tms-service/order-svc/src/main/java/com/tjb/tms/order/pojo/vo/OrderVO.java:10`
- **`MaterialVO`** (Class) — `tms-service/order-svc/src/main/java/com/tjb/tms/order/pojo/vo/MaterialVO.java:13`
- **`DriverWaybillVO`** (Class) — `tms-service/order-svc/src/main/java/com/tjb/tms/order/pojo/vo/DriverWaybillVO.java:13`
- **`Driver`** (Class) — `tms-service/user-svc/src/main/java/com/tjb/tms/user/entity/Driver.java:16`

## Key Symbols

| Symbol | Type | File | Line |
|--------|------|------|------|
| `DriverVO` | Class | `tms-service/user-svc/src/main/java/com/tjb/tms/user/pojo/vo/DriverVO.java` | 13 |
| `OrderVO` | Class | `tms-service/order-svc/src/main/java/com/tjb/tms/order/pojo/vo/OrderVO.java` | 10 |
| `MaterialVO` | Class | `tms-service/order-svc/src/main/java/com/tjb/tms/order/pojo/vo/MaterialVO.java` | 13 |
| `DriverWaybillVO` | Class | `tms-service/order-svc/src/main/java/com/tjb/tms/order/pojo/vo/DriverWaybillVO.java` | 13 |
| `Driver` | Class | `tms-service/user-svc/src/main/java/com/tjb/tms/user/entity/Driver.java` | 16 |
| `RoleVO` | Class | `tms-service/user-svc/src/main/java/com/tjb/tms/user/pojo/vo/RoleVO.java` | 14 |
| `RoleBindingDTO` | Class | `tms-service/user-svc/src/main/java/com/tjb/tms/user/pojo/dto/RoleBindingDTO.java` | 13 |
| `UserVO` | Class | `tms-service/user-svc/src/main/java/com/tjb/tms/user/pojo/vo/UserVO.java` | 12 |
| `StaffVO` | Class | `tms-service/user-svc/src/main/java/com/tjb/tms/user/pojo/vo/StaffVO.java` | 12 |
| `token` | Method | `gateway-service/src/main/java/com/tjb/gatewayservice/filter/CustomFilterFunctions.java` | 33 |
| `of` | Method | `tms-service/common/src/main/java/com/tjb/tms/common/PageResult.java` | 26 |
| `safePageNumber` | Method | `tms-service/common/src/main/java/com/tjb/tms/common/PageQuery.java` | 20 |
| `safePageSize` | Method | `tms-service/common/src/main/java/com/tjb/tms/common/PageQuery.java` | 24 |
| `page` | Method | `tms-service/order-svc/src/main/java/com/tjb/tms/order/service/OrderService.java` | 27 |
| `page` | Method | `tms-service/order-svc/src/main/java/com/tjb/tms/order/service/OrderService.java` | 42 |
| `page` | Method | `tms-service/order-svc/src/main/java/com/tjb/tms/order/controller/OrderController.java` | 64 |
| `page` | Method | `tms-service/order-svc/src/main/java/com/tjb/tms/order/controller/OrderController.java` | 94 |
| `publicOrOwnedByUser` | Method | `tms-service/common/src/main/java/com/tjb/tms/common/volcengine/VikingDbFilters.java` | 19 |
| `must` | Method | `tms-service/common/src/main/java/com/tjb/tms/common/volcengine/VikingDbFilters.java` | 32 |
| `and` | Method | `tms-service/common/src/main/java/com/tjb/tms/common/volcengine/VikingDbFilters.java` | 45 |

## Execution Flows

| Flow | Type | Steps |
|------|------|-------|
| `Sync → Base` | cross_community | 6 |
| `Page → Base` | intra_community | 5 |
| `Page → Base` | intra_community | 5 |
| `Page → Base` | cross_community | 5 |
| `PageByBody → Base` | cross_community | 5 |
| `Page → RoleVO` | cross_community | 5 |
| `Page → Code` | cross_community | 5 |
| `Page → Base` | cross_community | 5 |
| `PageByBody → Base` | cross_community | 5 |
| `Update → NormalizedRoleIds` | cross_community | 5 |

## Connected Areas

| Area | Connections |
|------|-------------|
| Controller | 10 calls |

## How to Explore

1. `gitnexus_context({name: "DriverVO"})` — see callers and callees
2. `gitnexus_query({query: "impl"})` — find related execution flows
3. Read key files listed above for implementation details
