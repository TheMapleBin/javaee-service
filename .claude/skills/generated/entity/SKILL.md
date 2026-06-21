---
name: entity
description: "Skill for the Entity area of javaee-service. 15 symbols across 15 files."
---

# Entity

15 symbols | 15 files | Cohesion: 93%

## When to Use

- Working with code in `tms-service/`
- Understanding how BaseModel, File, WarehouseStaff work
- Modifying entity-related functionality

## Key Files

| File | Symbols |
|------|---------|
| `tms-service/database/src/main/java/com/tjb/tms/database/BaseModel.java` | BaseModel |
| `file-service/file-svc/src/main/java/com/tjb/file/entity/File.java` | File |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/entity/WarehouseStaff.java` | WarehouseStaff |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/entity/WarehouseRef.java` | WarehouseRef |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/entity/UserRole.java` | UserRole |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/entity/SiteStaff.java` | SiteStaff |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/entity/SiteRef.java` | SiteRef |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/entity/Role.java` | Role |
| `tms-service/system-svc/src/main/java/com/tjb/tms/system/entity/Warehouse.java` | Warehouse |
| `tms-service/system-svc/src/main/java/com/tjb/tms/system/entity/Site.java` | Site |

## Entry Points

Start here when exploring this area:

- **`BaseModel`** (Class) — `tms-service/database/src/main/java/com/tjb/tms/database/BaseModel.java:13`
- **`File`** (Class) — `file-service/file-svc/src/main/java/com/tjb/file/entity/File.java:15`
- **`WarehouseStaff`** (Class) — `tms-service/user-svc/src/main/java/com/tjb/tms/user/entity/WarehouseStaff.java:18`
- **`WarehouseRef`** (Class) — `tms-service/user-svc/src/main/java/com/tjb/tms/user/entity/WarehouseRef.java:14`
- **`UserRole`** (Class) — `tms-service/user-svc/src/main/java/com/tjb/tms/user/entity/UserRole.java:15`

## Key Symbols

| Symbol | Type | File | Line |
|--------|------|------|------|
| `BaseModel` | Class | `tms-service/database/src/main/java/com/tjb/tms/database/BaseModel.java` | 13 |
| `File` | Class | `file-service/file-svc/src/main/java/com/tjb/file/entity/File.java` | 15 |
| `WarehouseStaff` | Class | `tms-service/user-svc/src/main/java/com/tjb/tms/user/entity/WarehouseStaff.java` | 18 |
| `WarehouseRef` | Class | `tms-service/user-svc/src/main/java/com/tjb/tms/user/entity/WarehouseRef.java` | 14 |
| `UserRole` | Class | `tms-service/user-svc/src/main/java/com/tjb/tms/user/entity/UserRole.java` | 15 |
| `SiteStaff` | Class | `tms-service/user-svc/src/main/java/com/tjb/tms/user/entity/SiteStaff.java` | 18 |
| `SiteRef` | Class | `tms-service/user-svc/src/main/java/com/tjb/tms/user/entity/SiteRef.java` | 14 |
| `Role` | Class | `tms-service/user-svc/src/main/java/com/tjb/tms/user/entity/Role.java` | 18 |
| `Warehouse` | Class | `tms-service/system-svc/src/main/java/com/tjb/tms/system/entity/Warehouse.java` | 11 |
| `Site` | Class | `tms-service/system-svc/src/main/java/com/tjb/tms/system/entity/Site.java` | 11 |
| `AppCredential` | Class | `tms-service/order-svc/src/main/java/com/tjb/tms/app/entity/AppCredential.java` | 18 |
| `OrderItem` | Class | `tms-service/order-svc/src/main/java/com/tjb/tms/order/entity/OrderItem.java` | 16 |
| `Order` | Class | `tms-service/order-svc/src/main/java/com/tjb/tms/order/entity/Order.java` | 16 |
| `DriverWaybill` | Class | `tms-service/order-svc/src/main/java/com/tjb/tms/order/entity/DriverWaybill.java` | 20 |
| `LogisticsRecord` | Class | `tms-service/logistics-svc/src/main/java/com/tjb/tms/logistics/entity/LogisticsRecord.java` | 16 |

## How to Explore

1. `gitnexus_context({name: "BaseModel"})` — see callers and callees
2. `gitnexus_query({query: "entity"})` — find related execution flows
3. Read key files listed above for implementation details
