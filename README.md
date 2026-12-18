# Internal Asset Tracking Management System (FSD-26)

Full-stack implementation of the assignment using Spring Boot, MongoDB, JWT authentication and React.

## Roles
- USER: register/login, view assigned assets, request available assets, mark assigned assets returned.
- ADMIN: register/login, create/manage assets, view requests and assignments, assign/unassign assets.

## Critical business rule
An asset with an active assignment cannot be assigned to another user. The backend rejects assignment until the current assignment has been returned.

## Tech stack
- Java 17, Spring Boot 3, Spring Security, Spring Data MongoDB
- JWT bearer authentication
- React + Vite + React Router
- MongoDB (persistent storage)

## Project structure
- `backend/` Spring Boot REST API
- `frontend/` React application

## Run locally
### 1. Start MongoDB
Use a local MongoDB service or MongoDB Atlas. Create a connection URI.

### 2. Backend
```bash
cd backend
cp .env.example .env
# Edit MONGODB_URI and JWT_SECRET in .env
mvn spring-boot:run
```
Backend runs at `http://localhost:8080`.

### 3. Frontend
```bash
cd frontend
npm install
cp .env.example .env
npm run dev
```
Frontend runs at `http://localhost:5173`.

## API endpoints
| Method | Endpoint | Access | Purpose |
|---|---|---|---|
| POST | `/api/auth/register` | Public | Register USER or ADMIN |
| POST | `/api/auth/login` | Public | Login and receive JWT |
| GET | `/api/auth/me` | Authenticated | Current profile |
| GET | `/api/assets` | Authenticated | List assets and current status |
| POST | `/api/assets` | ADMIN | Create asset |
| PUT | `/api/assets/{id}` | ADMIN | Update asset details/status |
| POST | `/api/requests` | USER | Request available asset |
| GET | `/api/requests/my` | USER | View own requests/assignments |
| GET | `/api/requests` | ADMIN | View all requests |
| POST | `/api/requests/{id}/assign` | ADMIN | Assign requested asset |
| POST | `/api/requests/{id}/return` | USER or ADMIN | Mark assigned asset returned |
| POST | `/api/requests/{id}/reject` | ADMIN | Reject request |

## Database collections
### users
`id`, `name`, `email`, `passwordHash`, `role`, `active`, `createdAt`

### assets
`id`, `assetName`, `assetType`, `status`, `createdAt`, `updatedAt`

### asset_requests
`id`, `assetId`, `assetName`, `requestedBy`, `requestedByName`, `status`, `assignedAt`, `returnedAt`, `adminId`, `createdAt`, `updatedAt`

Request statuses: `PENDING`, `ASSIGNED`, `RETURNED`, `REJECTED`.
Asset statuses: `AVAILABLE`, `ASSIGNED`, `MAINTENANCE`.

## Notes
- All asset and request state is stored in MongoDB; no in-memory or hardcoded business data is used.
- For demo convenience, registration supports USER and ADMIN roles. In production, ADMIN registration should be restricted or seeded securely.
- Replace the development JWT secret before deployment.
