---
name: vo
description: "Skill for the Vo area of javaee-service. 5 symbols across 5 files."
---

# Vo

5 symbols | 5 files | Cohesion: 80%

## When to Use

- Working with code in `tms-service/`
- Understanding how OrderItemVO, OrderDetailVO, getDetail work
- Modifying vo-related functionality

## Key Files

| File | Symbols |
|------|---------|
| `tms-service/order-svc/src/main/java/com/tjb/tms/order/service/OrderService.java` | getDetail |
| `tms-service/order-svc/src/main/java/com/tjb/tms/order/controller/OrderController.java` | detail |
| `tms-service/order-svc/src/main/java/com/tjb/tms/order/service/impl/OrderServiceImpl.java` | getDetail |
| `tms-service/order-svc/src/main/java/com/tjb/tms/order/pojo/vo/OrderItemVO.java` | OrderItemVO |
| `tms-service/order-svc/src/main/java/com/tjb/tms/order/pojo/vo/OrderDetailVO.java` | OrderDetailVO |

## Entry Points

Start here when exploring this area:

- **`OrderItemVO`** (Class) — `tms-service/order-svc/src/main/java/com/tjb/tms/order/pojo/vo/OrderItemVO.java:10`
- **`OrderDetailVO`** (Class) — `tms-service/order-svc/src/main/java/com/tjb/tms/order/pojo/vo/OrderDetailVO.java:12`
- **`getDetail`** (Method) — `tms-service/order-svc/src/main/java/com/tjb/tms/order/service/OrderService.java:47`
- **`detail`** (Method) — `tms-service/order-svc/src/main/java/com/tjb/tms/order/controller/OrderController.java:99`
- **`getDetail`** (Method) — `tms-service/order-svc/src/main/java/com/tjb/tms/order/service/impl/OrderServiceImpl.java:290`

## Key Symbols

| Symbol | Type | File | Line |
|--------|------|------|------|
| `OrderItemVO` | Class | `tms-service/order-svc/src/main/java/com/tjb/tms/order/pojo/vo/OrderItemVO.java` | 10 |
| `OrderDetailVO` | Class | `tms-service/order-svc/src/main/java/com/tjb/tms/order/pojo/vo/OrderDetailVO.java` | 12 |
| `getDetail` | Method | `tms-service/order-svc/src/main/java/com/tjb/tms/order/service/OrderService.java` | 47 |
| `detail` | Method | `tms-service/order-svc/src/main/java/com/tjb/tms/order/controller/OrderController.java` | 99 |
| `getDetail` | Method | `tms-service/order-svc/src/main/java/com/tjb/tms/order/service/impl/OrderServiceImpl.java` | 290 |

## Execution Flows

| Flow | Type | Steps |
|------|------|-------|
| `Detail → OrderDetailVO` | intra_community | 3 |
| `Detail → Join` | cross_community | 3 |
| `Detail → OrderItemVO` | intra_community | 3 |

## Connected Areas

| Area | Connections |
|------|-------------|
| Controller | 1 calls |
| Impl | 1 calls |

## How to Explore

1. `gitnexus_context({name: "OrderItemVO"})` — see callers and callees
2. `gitnexus_query({query: "vo"})` — find related execution flows
3. Read key files listed above for implementation details
