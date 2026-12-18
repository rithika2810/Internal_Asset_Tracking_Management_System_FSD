# HTML / Frontend Guide Mapping

This project uses React components to implement the frontend requirements from the FSD-26 guide.

| Guide requirement | Frontend implementation |
|---|---|
| Login page | `frontend/src/App.jsx` — `Auth` component |
| Registration page | `Auth` component, register mode |
| Role-based dashboard | `Dashboard` checks `user.role` |
| Asset listing/status | Asset Inventory section |
| USER request asset | Request asset button for available assets |
| USER return asset | Mark returned action for active assignment |
| ADMIN create asset | Create Asset form |
| ADMIN view requests | All Requests & Assignments table |
| API integration | `frontend/src/api.js` |
| UI styles | `frontend/src/style.css` |

The backend remains the authority for authentication, permissions, database state and business-rule enforcement.
