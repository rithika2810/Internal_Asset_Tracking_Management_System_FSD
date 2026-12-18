# Verification Checklist

Run these checks after starting MongoDB, backend and frontend.

## Build checks
- [ ] Backend compiles: `mvn clean package`
- [ ] Backend tests pass: `mvn test`
- [ ] Frontend installs: `npm install`
- [ ] Frontend production build succeeds: `npm run build`

## Assignment requirements
- [ ] Register a USER and log in
- [ ] Register an ADMIN and log in
- [ ] Unauthenticated API calls are rejected
- [ ] USER cannot create or update assets
- [ ] ADMIN can create an asset and it appears in the database-backed list
- [ ] USER can request an AVAILABLE asset
- [ ] ADMIN can assign a pending request
- [ ] Assigned asset status changes to ASSIGNED
- [ ] User can mark their assigned asset returned
- [ ] Returned request status persists as RETURNED
- [ ] Asset becomes AVAILABLE after return
- [ ] Assignment attempt while an asset is still assigned is rejected
- [ ] ADMIN can view all requests; USER sees only their own requests

## Manual API examples
Use a valid JWT in the `Authorization: Bearer <token>` header for protected endpoints.

- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/assets`
- `POST /api/assets` (ADMIN)
- `POST /api/requests` (USER)
- `GET /api/requests` (ADMIN)
- `GET /api/requests/my` (USER)
- `POST /api/requests/{id}/assign` (ADMIN)
- `POST /api/requests/{id}/return` (assigned USER or ADMIN)
- `POST /api/requests/{id}/reject` (ADMIN)
