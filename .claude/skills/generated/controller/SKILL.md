---
name: controller
description: "Skill for the Controller area of javaee-service. 74 symbols across 26 files."
---

# Controller

74 symbols | 26 files | Cohesion: 73%

## When to Use

- Working with code in `tms-service/`
- Understanding how ok, upload, listByModule work
- Modifying controller-related functionality

## Key Files

| File | Symbols |
|------|---------|
| `tms-service/system-svc/src/main/java/com/tjb/tms/system/controller/SystemManagementController.java` | warehousePage, addWarehouse, updateWarehouse, deleteWarehouse, sitePage (+3) |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/controller/AuthController.java` | mineLogs, login, refreshToken, mine, parseToken |
| `tms-service/system-svc/src/main/java/com/tjb/tms/system/service/WarehouseService.java` | page, add, update, delete |
| `tms-service/system-svc/src/main/java/com/tjb/tms/system/controller/WarehouseController.java` | page, add, update, delete |
| `tms-service/system-svc/src/main/java/com/tjb/tms/system/service/impl/WarehouseServiceImpl.java` | page, add, update, delete |
| `tms-service/system-svc/src/main/java/com/tjb/tms/system/service/SiteService.java` | page, add, update, delete |
| `tms-service/system-svc/src/main/java/com/tjb/tms/system/controller/SiteController.java` | page, add, update, delete |
| `tms-service/system-svc/src/main/java/com/tjb/tms/system/service/impl/SiteServiceImpl.java` | page, add, update, delete |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/UserService.java` | page, findByUsername, toVO |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/controller/RouteController.java` | asyncRoutes, route, child |

## Entry Points

Start here when exploring this area:

- **`ok`** (Method) — `tms-service/common/src/main/java/com/tjb/tms/common/ApiResponse.java:20`
- **`upload`** (Method) — `file-service/file-svc/src/main/java/com/tjb/file/service/FileService.java:17`
- **`listByModule`** (Method) — `file-service/file-svc/src/main/java/com/tjb/file/service/FileService.java:28`
- **`upload`** (Method) — `file-service/file-svc/src/main/java/com/tjb/file/controller/FileController.java:24`
- **`listByModule`** (Method) — `file-service/file-svc/src/main/java/com/tjb/file/controller/FileController.java:40`

## Key Symbols

| Symbol | Type | File | Line |
|--------|------|------|------|
| `ok` | Method | `tms-service/common/src/main/java/com/tjb/tms/common/ApiResponse.java` | 20 |
| `upload` | Method | `file-service/file-svc/src/main/java/com/tjb/file/service/FileService.java` | 17 |
| `listByModule` | Method | `file-service/file-svc/src/main/java/com/tjb/file/service/FileService.java` | 28 |
| `upload` | Method | `file-service/file-svc/src/main/java/com/tjb/file/controller/FileController.java` | 24 |
| `listByModule` | Method | `file-service/file-svc/src/main/java/com/tjb/file/controller/FileController.java` | 40 |
| `page` | Method | `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/UserService.java` | 18 |
| `stationPage` | Method | `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/StaffService.java` | 13 |
| `warehousePage` | Method | `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/StaffService.java` | 21 |
| `page` | Method | `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/DriverService.java` | 21 |
| `page` | Method | `tms-service/user-svc/src/main/java/com/tjb/tms/user/controller/UserController.java` | 44 |
| `pageByBody` | Method | `tms-service/user-svc/src/main/java/com/tjb/tms/user/controller/UserController.java` | 50 |
| `stationPage` | Method | `tms-service/user-svc/src/main/java/com/tjb/tms/user/controller/StaffController.java` | 27 |
| `warehousePage` | Method | `tms-service/user-svc/src/main/java/com/tjb/tms/user/controller/StaffController.java` | 50 |
| `asyncRoutes` | Method | `tms-service/user-svc/src/main/java/com/tjb/tms/user/controller/RouteController.java` | 15 |
| `route` | Method | `tms-service/user-svc/src/main/java/com/tjb/tms/user/controller/RouteController.java` | 39 |
| `child` | Method | `tms-service/user-svc/src/main/java/com/tjb/tms/user/controller/RouteController.java` | 43 |
| `page` | Method | `tms-service/user-svc/src/main/java/com/tjb/tms/user/controller/DriverController.java` | 49 |
| `pageByBody` | Method | `tms-service/user-svc/src/main/java/com/tjb/tms/user/controller/DriverController.java` | 55 |
| `mineLogs` | Method | `tms-service/user-svc/src/main/java/com/tjb/tms/user/controller/AuthController.java` | 100 |
| `detail` | Method | `tms-service/order-svc/src/main/java/com/tjb/tms/order/service/OrderService.java` | 29 |

## Execution Flows

| Flow | Type | Steps |
|------|------|-------|
| `Page → Base` | cross_community | 5 |
| `PageByBody → Base` | cross_community | 5 |
| `Page → Base` | cross_community | 5 |
| `PageByBody → Base` | cross_community | 5 |
| `StationPage → StaffVO` | cross_community | 5 |
| `WarehousePage → StaffVO` | cross_community | 5 |
| `MaterialPage → Base` | cross_community | 5 |
| `Register → FindByUsername` | cross_community | 4 |
| `MaterialPage → Of` | cross_community | 4 |
| `DriverWaybillPage → DriverWaybillVO` | cross_community | 4 |

## Connected Areas

| Area | Connections |
|------|-------------|
| Impl | 25 calls |

## How to Explore

1. `gitnexus_context({name: "ok"})` — see callers and callees
2. `gitnexus_query({query: "controller"})` — find related execution flows
3. Read key files listed above for implementation details
