---
name: cluster-9
description: "Skill for the Cluster_9 area of javaee-service. 7 symbols across 2 files."
---

# Cluster_9

7 symbols | 2 files | Cohesion: 100%

## When to Use

- Working with code in `tms-service/`
- Understanding how business, validation, constraint work
- Modifying cluster_9-related functionality

## Key Files

| File | Symbols |
|------|---------|
| `tms-service/common/src/main/java/com/tjb/tms/common/GlobalExceptionHandler.java` | business, validation, constraint, unreadable, server |
| `tms-service/common/src/main/java/com/tjb/tms/common/ApiResponse.java` | failure, getMessage |

## Entry Points

Start here when exploring this area:

- **`business`** (Method) — `tms-service/common/src/main/java/com/tjb/tms/common/GlobalExceptionHandler.java:16`
- **`validation`** (Method) — `tms-service/common/src/main/java/com/tjb/tms/common/GlobalExceptionHandler.java:21`
- **`constraint`** (Method) — `tms-service/common/src/main/java/com/tjb/tms/common/GlobalExceptionHandler.java:29`
- **`unreadable`** (Method) — `tms-service/common/src/main/java/com/tjb/tms/common/GlobalExceptionHandler.java:34`
- **`server`** (Method) — `tms-service/common/src/main/java/com/tjb/tms/common/GlobalExceptionHandler.java:39`

## Key Symbols

| Symbol | Type | File | Line |
|--------|------|------|------|
| `business` | Method | `tms-service/common/src/main/java/com/tjb/tms/common/GlobalExceptionHandler.java` | 16 |
| `validation` | Method | `tms-service/common/src/main/java/com/tjb/tms/common/GlobalExceptionHandler.java` | 21 |
| `constraint` | Method | `tms-service/common/src/main/java/com/tjb/tms/common/GlobalExceptionHandler.java` | 29 |
| `unreadable` | Method | `tms-service/common/src/main/java/com/tjb/tms/common/GlobalExceptionHandler.java` | 34 |
| `server` | Method | `tms-service/common/src/main/java/com/tjb/tms/common/GlobalExceptionHandler.java` | 39 |
| `failure` | Method | `tms-service/common/src/main/java/com/tjb/tms/common/ApiResponse.java` | 28 |
| `getMessage` | Method | `tms-service/common/src/main/java/com/tjb/tms/common/ApiResponse.java` | 42 |

## How to Explore

1. `gitnexus_context({name: "business"})` — see callers and callees
2. `gitnexus_query({query: "cluster_9"})` — find related execution flows
3. Read key files listed above for implementation details
