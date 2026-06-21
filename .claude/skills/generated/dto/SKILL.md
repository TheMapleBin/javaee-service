---
name: dto
description: "Skill for the Dto area of javaee-service. 10 symbols across 10 files."
---

# Dto

10 symbols | 10 files | Cohesion: 100%

## When to Use

- Working with code in `tms-service/`
- Understanding how PageQuery, UserQueryDTO, StaffPageDTO work
- Modifying dto-related functionality

## Key Files

| File | Symbols |
|------|---------|
| `tms-service/common/src/main/java/com/tjb/tms/common/PageQuery.java` | PageQuery |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/pojo/dto/UserQueryDTO.java` | UserQueryDTO |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/pojo/dto/StaffPageDTO.java` | StaffPageDTO |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/pojo/dto/RoleQueryDTO.java` | RoleQueryDTO |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/pojo/dto/DriverPageDTO.java` | DriverPageDTO |
| `tms-service/system-svc/src/main/java/com/tjb/tms/system/pojo/dto/WarehousePageDTO.java` | WarehousePageDTO |
| `tms-service/system-svc/src/main/java/com/tjb/tms/system/pojo/dto/SitePageDTO.java` | SitePageDTO |
| `tms-service/order-svc/src/main/java/com/tjb/tms/order/pojo/dto/OrderPageDTO.java` | OrderPageDTO |
| `tms-service/order-svc/src/main/java/com/tjb/tms/order/pojo/dto/MaterialPageDTO.java` | MaterialPageDTO |
| `tms-service/order-svc/src/main/java/com/tjb/tms/order/pojo/dto/DriverWaybillQueryDTO.java` | DriverWaybillQueryDTO |

## Entry Points

Start here when exploring this area:

- **`PageQuery`** (Class) — `tms-service/common/src/main/java/com/tjb/tms/common/PageQuery.java:11`
- **`UserQueryDTO`** (Class) — `tms-service/user-svc/src/main/java/com/tjb/tms/user/pojo/dto/UserQueryDTO.java:12`
- **`StaffPageDTO`** (Class) — `tms-service/user-svc/src/main/java/com/tjb/tms/user/pojo/dto/StaffPageDTO.java:12`
- **`RoleQueryDTO`** (Class) — `tms-service/user-svc/src/main/java/com/tjb/tms/user/pojo/dto/RoleQueryDTO.java:12`
- **`DriverPageDTO`** (Class) — `tms-service/user-svc/src/main/java/com/tjb/tms/user/pojo/dto/DriverPageDTO.java:12`

## Key Symbols

| Symbol | Type | File | Line |
|--------|------|------|------|
| `PageQuery` | Class | `tms-service/common/src/main/java/com/tjb/tms/common/PageQuery.java` | 11 |
| `UserQueryDTO` | Class | `tms-service/user-svc/src/main/java/com/tjb/tms/user/pojo/dto/UserQueryDTO.java` | 12 |
| `StaffPageDTO` | Class | `tms-service/user-svc/src/main/java/com/tjb/tms/user/pojo/dto/StaffPageDTO.java` | 12 |
| `RoleQueryDTO` | Class | `tms-service/user-svc/src/main/java/com/tjb/tms/user/pojo/dto/RoleQueryDTO.java` | 12 |
| `DriverPageDTO` | Class | `tms-service/user-svc/src/main/java/com/tjb/tms/user/pojo/dto/DriverPageDTO.java` | 12 |
| `WarehousePageDTO` | Class | `tms-service/system-svc/src/main/java/com/tjb/tms/system/pojo/dto/WarehousePageDTO.java` | 12 |
| `SitePageDTO` | Class | `tms-service/system-svc/src/main/java/com/tjb/tms/system/pojo/dto/SitePageDTO.java` | 12 |
| `OrderPageDTO` | Class | `tms-service/order-svc/src/main/java/com/tjb/tms/order/pojo/dto/OrderPageDTO.java` | 12 |
| `MaterialPageDTO` | Class | `tms-service/order-svc/src/main/java/com/tjb/tms/order/pojo/dto/MaterialPageDTO.java` | 12 |
| `DriverWaybillQueryDTO` | Class | `tms-service/order-svc/src/main/java/com/tjb/tms/order/pojo/dto/DriverWaybillQueryDTO.java` | 12 |

## How to Explore

1. `gitnexus_context({name: "PageQuery"})` — see callers and callees
2. `gitnexus_query({query: "dto"})` — find related execution flows
3. Read key files listed above for implementation details
