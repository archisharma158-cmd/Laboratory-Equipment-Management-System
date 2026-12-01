# Laboratory Equipment Management System

Java 8, Java Servlet/JSP, Oracle 11g XE, and Apache Tomcat 9 application.

## Implemented

- Centralized LAB_APP Oracle JDBC connection
- PBKDF2WithHmacSHA256 password hashing
- Student and staff registration
- Transactional registration with rollback
- Email and subtype duplicate checks
- Login, logout, and 30-minute sessions
- Authentication filter
- Login, registration, and dashboard JSP pages

## Build

```bat
build.bat
```

Output: `target\lab-management.war`

## Credential configuration

Never place the LAB_APP password in Java source or Git. Set:

```bat
set LAB_DB_PASSWORD=your_local_password
set LAB_DB_URL=jdbc:oracle:thin:@localhost:1521:XE
set LAB_DB_USER=LAB_APP
```

## Runtime

1. Run `database\LAB_APP_REGISTRATION_SETUP.sql` as SYSTEM.
2. Configure Tomcat's `LAB_DB_PASSWORD`.
3. Deploy `target\lab-management.war`.
4. Open `http://localhost:8081/lab-management/`.
