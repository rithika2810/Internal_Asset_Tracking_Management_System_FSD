# FSD-26 Requirement Mapping

| FSD-26 requirement | Implemented in |
|---|---|
| USER and ADMIN roles | `Role.java`, `SecurityConfig.java`, React dashboard |
| Register and login | `AuthController.java`, React Auth component |
| JWT-protected APIs | `JwtService.java`, `JwtFilter.java`, `SecurityConfig.java` |
| ADMIN create/manage asset | `AssetController.java`, Create Asset form |
| Persist assets | MongoDB `assets` collection |
| USER request available asset | `RequestController.request()` |
| ADMIN assign asset | `RequestController.assign()` |
| USER mark asset returned | `RequestController.returnAsset()` |
| Admin view all requests | `GET /api/requests` |
| User view own requests/assignments | `GET /api/requests/my` |
| Critical no-reassignment-before-return rule | `RequestController.assign()` checks current status and active assignments |
| Dynamic asset availability | `GET /api/assets` queries MongoDB each time |
| README, backend/frontend structure | root README and folders |

# Data fields
- User: id, name, email, passwordHash, role, active, createdAt
- Asset: id, assetName, assetType, status, createdAt, updatedAt
- AssetRequest: id, assetId, assetName, requestedBy, requestedByName, adminId, status, assignedAt, returnedAt, createdAt, updatedAt
