# Database Setup

The application uses only the existing schema and does not alter tables,
constraints, triggers, or relationships.

Registration writes to:

- SYSTEM.USER_ACCOUNT
- SYSTEM.STUDENT
- SYSTEM.STAFF

Department selection reads SYSTEM.DEPARTMENT.

The approved sequence script creates SYSTEM.LAB_USER_SEQ and grants:
GRANT SELECT ON SYSTEM.LAB_USER_SEQ TO LAB_APP;

The remaining modules require additional permissions for LAB, VENDOR,
EQUIPMENT_CATEGORY, EQUIPMENT, ISSUE_RETURN, and MAINTENANCE.
