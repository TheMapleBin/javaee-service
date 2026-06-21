---
name: client
description: "Skill for the Client area of javaee-service. 11 symbols across 9 files."
---

# Client

11 symbols | 9 files | Cohesion: 95%

## When to Use

- Working with code in `tms-service/`
- Understanding how FileClientImpl, UserClientImpl, saveFiles work
- Modifying client-related functionality

## Key Files

| File | Symbols |
|------|---------|
| `file-service/file-api/src/main/java/com/tjb/file/client/FileClient.java` | saveFiles, FileClient |
| `file-service/file-svc/src/main/java/com/tjb/file/service/client/FileClientImpl.java` | saveFiles, FileClientImpl |
| `tms-service/order-api/src/main/java/com/tjb/tms/order/client/OrderClient.java` | updateOrderStatus |
| `tms-service/logistics-svc/src/main/java/com/tjb/tms/logistics/service/LogisticsRecordService.java` | accept |
| `tms-service/logistics-svc/src/main/java/com/tjb/tms/logistics/converter/LogisticsConverter.java` | dtoToEntity |
| `tms-service/logistics-svc/src/main/java/com/tjb/tms/logistics/controller/LogisticsController.java` | accept |
| `tms-service/logistics-svc/src/main/java/com/tjb/tms/logistics/service/impl/LogisticsRecordServiceImpl.java` | accept |
| `tms-service/user-api/src/main/java/com/tjb/tms/user/client/UserClient.java` | UserClient |
| `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/client/UserClientImpl.java` | UserClientImpl |

## Entry Points

Start here when exploring this area:

- **`FileClientImpl`** (Class) — `file-service/file-svc/src/main/java/com/tjb/file/service/client/FileClientImpl.java:16`
- **`UserClientImpl`** (Class) — `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/client/UserClientImpl.java:11`
- **`saveFiles`** (Method) — `file-service/file-api/src/main/java/com/tjb/file/client/FileClient.java:9`
- **`updateOrderStatus`** (Method) — `tms-service/order-api/src/main/java/com/tjb/tms/order/client/OrderClient.java:7`
- **`accept`** (Method) — `tms-service/logistics-svc/src/main/java/com/tjb/tms/logistics/service/LogisticsRecordService.java:16`

## Key Symbols

| Symbol | Type | File | Line |
|--------|------|------|------|
| `FileClientImpl` | Class | `file-service/file-svc/src/main/java/com/tjb/file/service/client/FileClientImpl.java` | 16 |
| `UserClientImpl` | Class | `tms-service/user-svc/src/main/java/com/tjb/tms/user/service/client/UserClientImpl.java` | 11 |
| `FileClient` | Interface | `file-service/file-api/src/main/java/com/tjb/file/client/FileClient.java` | 8 |
| `UserClient` | Interface | `tms-service/user-api/src/main/java/com/tjb/tms/user/client/UserClient.java` | 6 |
| `saveFiles` | Method | `file-service/file-api/src/main/java/com/tjb/file/client/FileClient.java` | 9 |
| `updateOrderStatus` | Method | `tms-service/order-api/src/main/java/com/tjb/tms/order/client/OrderClient.java` | 7 |
| `accept` | Method | `tms-service/logistics-svc/src/main/java/com/tjb/tms/logistics/service/LogisticsRecordService.java` | 16 |
| `dtoToEntity` | Method | `tms-service/logistics-svc/src/main/java/com/tjb/tms/logistics/converter/LogisticsConverter.java` | 15 |
| `accept` | Method | `tms-service/logistics-svc/src/main/java/com/tjb/tms/logistics/controller/LogisticsController.java` | 28 |
| `saveFiles` | Method | `file-service/file-svc/src/main/java/com/tjb/file/service/client/FileClientImpl.java` | 24 |
| `accept` | Method | `tms-service/logistics-svc/src/main/java/com/tjb/tms/logistics/service/impl/LogisticsRecordServiceImpl.java` | 32 |

## Execution Flows

| Flow | Type | Steps |
|------|------|-------|
| `Accept → DtoToEntity` | intra_community | 3 |
| `Accept → UpdateOrderStatus` | intra_community | 3 |
| `Accept → SaveFiles` | intra_community | 3 |
| `Accept → SaveFiles` | intra_community | 3 |

## Connected Areas

| Area | Connections |
|------|-------------|
| Impl | 1 calls |

## How to Explore

1. `gitnexus_context({name: "FileClientImpl"})` — see callers and callees
2. `gitnexus_query({query: "client"})` — find related execution flows
3. Read key files listed above for implementation details
