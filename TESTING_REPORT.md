# Testing Report

## 1. Build and Compilation Testing

| Test                        | Result |
| --------------------------- | ------ |
| JDK 8 compilation           | Passed |
| Servlet/JSP API compilation | Passed |
| WAR packaging               | Passed |
| Application deployment      | Passed |

## 2. Database Connectivity Testing

| Test                         | Result |
| ---------------------------- | ------ |
| Oracle 11g XE connectivity   | Passed |
| LAB_APP database connection  | Passed |
| Department records retrieval | Passed |

## 3. Application Testing

| Test                          | Result |
| ----------------------------- | ------ |
| Student registration          | Passed |
| Student dashboard access      | Passed |
| Login with registered account | Passed |
| Logout                        | Passed |

## 4. Verification

The student registration process was successfully tested. The registered user information was verified in the Oracle database, including the USER_ACCOUNT and STUDENT tables and the associated department.

The application was also tested by logging out and logging in again using the registered account.

## 5. Tests Not Yet Verified

The following tests have not been independently verified and are not claimed as passed:

- Staff registration
- Duplicate email rejection
- Duplicate subtype rejection
- Invalid password handling
- Session timeout
- Transaction rollback
- Equipment issue and return operations
- Maintenance operations

## 6. Conclusion

The Java web application was successfully built, deployed and tested with Oracle Database 11g XE. Student registration, database connectivity, login and dashboard access were verified successfully.
