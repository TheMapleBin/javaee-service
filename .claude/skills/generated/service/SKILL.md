---
name: service
description: "Skill for the Service area of javaee-service. 56 symbols across 33 files."
---

# Service

56 symbols | 33 files | Cohesion: 86%

## When to Use

- Working with code in `tms-service/`
- Understanding how User, IdsRequest, UserSaveDTO work
- Modifying service-related functionality

## Key Files

| File | Symbols |
|------|---------|
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/UserService.java` | add, update, delete, register, phoneExists (+1) |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/controller/UserController.java` | add, update, deleteByBody, delete, register (+1) |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/impl/UserServiceImpl.java` | add, update, delete, register, phoneExists (+1) |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/pojo/dto/UserSaveDTO.java` | effectiveTel, UserSaveDTO |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/UserRoleService.java` | deleteByUserIds, UserRoleService |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/impl/UserRoleServiceImpl.java` | deleteByUserIds, UserRoleServiceImpl |
| `tms-service/order-svc/src/main/java/com/tjb/tms/app/service/AppCredentialService.java` | verifySignature, AppCredentialService |
| `tms-service/order-svc/src/main/java/com/tjb/tms/order/service/OrderService.java` | sync, OrderService |
| `tms-service/order-svc/src/main/java/com/tjb/tms/order/controller/OrderController.java` | sync, read |
| `file-service/file-svc/src/main/java/com/tjb/file/service/FileService.java` | download, FileService |

## Entry Points

Start here when exploring this area:

- **`User`** (Class) — `tms-service/user-svc/src/main/java/com/tjb/tms/user/entity/User.java:15`
- **`IdsRequest`** (Class) — `tms-service/common/src/main/java/com/tjb/tms/common/IdsRequest.java:13`
- **`UserSaveDTO`** (Class) — `tms-service/user-svc/src/main/java/com/tjb/tms/user/pojo/dto/UserSaveDTO.java:11`
- **`FileServiceImpl`** (Class) — `file-service/file-svc/src/main/java/com/tjb/file/service/impl/FileServiceImpl.java:27`
- **`UserServiceImpl`** (Class) — `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/impl/UserServiceImpl.java:33`

## Key Symbols

| Symbol | Type | File | Line |
|--------|------|------|------|
| `User` | Class | `tms-service/user-svc/src/main/java/com/tjb/tms/user/entity/User.java` | 15 |
| `IdsRequest` | Class | `tms-service/common/src/main/java/com/tjb/tms/common/IdsRequest.java` | 13 |
| `UserSaveDTO` | Class | `tms-service/user-svc/src/main/java/com/tjb/tms/user/pojo/dto/UserSaveDTO.java` | 11 |
| `FileServiceImpl` | Class | `file-service/file-svc/src/main/java/com/tjb/file/service/impl/FileServiceImpl.java` | 27 |
| `UserServiceImpl` | Class | `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/impl/UserServiceImpl.java` | 33 |
| `UserRoleServiceImpl` | Class | `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/impl/UserRoleServiceImpl.java` | 20 |
| `StaffServiceImpl` | Class | `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/impl/StaffServiceImpl.java` | 31 |
| `RoleServiceImpl` | Class | `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/impl/RoleServiceImpl.java` | 22 |
| `DriverServiceImpl` | Class | `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/impl/DriverServiceImpl.java` | 29 |
| `WarehouseServiceImpl` | Class | `tms-service/system-svc/src/main/java/com/tjb/tms/system/service/impl/WarehouseServiceImpl.java` | 15 |
| `SiteServiceImpl` | Class | `tms-service/system-svc/src/main/java/com/tjb/tms/system/service/impl/SiteServiceImpl.java` | 15 |
| `AppCredentialServiceImpl` | Class | `tms-service/order-svc/src/main/java/com/tjb/tms/app/service/impl/AppCredentialServiceImpl.java` | 29 |
| `OrderServiceImpl` | Class | `tms-service/order-svc/src/main/java/com/tjb/tms/order/service/impl/OrderServiceImpl.java` | 48 |
| `OrderItemServiceImpl` | Class | `tms-service/order-svc/src/main/java/com/tjb/tms/order/service/impl/OrderItemServiceImpl.java` | 13 |
| `DriverWaybillServiceImpl` | Class | `tms-service/order-svc/src/main/java/com/tjb/tms/order/service/impl/DriverWaybillServiceImpl.java` | 14 |
| `LogisticsRecordServiceImpl` | Class | `tms-service/logistics-svc/src/main/java/com/tjb/tms/logistics/service/impl/LogisticsRecordServiceImpl.java` | 24 |
| `FileService` | Interface | `file-service/file-svc/src/main/java/com/tjb/file/service/FileService.java` | 15 |
| `UserService` | Interface | `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/UserService.java` | 17 |
| `UserRoleService` | Interface | `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/UserRoleService.java` | 12 |
| `StaffService` | Interface | `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/StaffService.java` | 12 |

## Execution Flows

| Flow | Type | Steps |
|------|------|-------|
| `Sync → Base` | cross_community | 6 |
| `Update → NormalizedRoleIds` | cross_community | 5 |
| `CheckPhone → Base` | cross_community | 5 |
| `Sync → SortNode` | cross_community | 4 |
| `Register → FindByUsername` | cross_community | 4 |
| `Register → User` | cross_community | 4 |
| `Register → TrimToNull` | cross_community | 4 |
| `Register → EffectiveTel` | cross_community | 4 |
| `Update → RoleBindingDTO` | cross_community | 4 |
| `Update → Bind` | cross_community | 4 |

## Connected Areas

| Area | Connections |
|------|-------------|
| Impl | 13 calls |
| Controller | 4 calls |

## How to Explore

1. `gitnexus_context({name: "User"})` — see callers and callees
2. `gitnexus_query({query: "service"})` — find related execution flows
3. Read key files listed above for implementation details
