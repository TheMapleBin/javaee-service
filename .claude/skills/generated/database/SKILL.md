---
name: database
description: "Skill for the Database area of javaee-service. 3 symbols across 1 files."
---

# Database

3 symbols | 1 files | Cohesion: 100%

## When to Use

- Working with code in `tms-service/`
- Understanding how onInsert, username, onUpdate work
- Modifying database-related functionality

## Key Files

| File | Symbols |
|------|---------|
| `tms-service/database/src/main/java/com/tjb/tms/database/CommonFieldSetter.java` | onInsert, username, onUpdate |

## Entry Points

Start here when exploring this area:

- **`onInsert`** (Method) — `tms-service/database/src/main/java/com/tjb/tms/database/CommonFieldSetter.java:12`
- **`username`** (Method) — `tms-service/database/src/main/java/com/tjb/tms/database/CommonFieldSetter.java:24`
- **`onUpdate`** (Method) — `tms-service/database/src/main/java/com/tjb/tms/database/CommonFieldSetter.java:29`

## Key Symbols

| Symbol | Type | File | Line |
|--------|------|------|------|
| `onInsert` | Method | `tms-service/database/src/main/java/com/tjb/tms/database/CommonFieldSetter.java` | 12 |
| `username` | Method | `tms-service/database/src/main/java/com/tjb/tms/database/CommonFieldSetter.java` | 24 |
| `onUpdate` | Method | `tms-service/database/src/main/java/com/tjb/tms/database/CommonFieldSetter.java` | 29 |

## How to Explore

1. `gitnexus_context({name: "onInsert"})` — see callers and callees
2. `gitnexus_query({query: "database"})` — find related execution flows
3. Read key files listed above for implementation details
