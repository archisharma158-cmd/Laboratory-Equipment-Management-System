# Setup Guide

## Oracle sequence

In SQL Developer, run `database\LAB_APP_REGISTRATION_SETUP.sql` as SYSTEM.
It creates `SYSTEM.LAB_USER_SEQ` only if missing and grants SELECT to LAB_APP.

## Tomcat environment

Create or update Tomcat `bin\setenv.bat`:

```bat
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-8.0.514.1-hotspot
set LAB_DB_PASSWORD=your_local_password
set LAB_DB_URL=jdbc:oracle:thin:@localhost:1521:XE
set LAB_DB_USER=LAB_APP
```

Do not commit the password or `setenv.bat`.

## Build and deploy

```bat
build.bat
```

Stop Tomcat and copy `target\lab-management.war` to Tomcat's `webapps`
directory, then start Tomcat.

Access `http://localhost:8081/lab-management/`.
