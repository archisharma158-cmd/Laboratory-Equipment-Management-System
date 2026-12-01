package com.lab.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {
    private static final String DEFAULT_URL =
        "jdbc:oracle:thin:@localhost:1521:XE";

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        String url = getValue("LAB_DB_URL", "lab.db.url", DEFAULT_URL);
        String user = getValue("LAB_DB_USER", "lab.db.user", "LAB_APP");
        String password = getValue("LAB_DB_PASSWORD", "lab.db.password", null);

        if (password == null || password.trim().length() == 0) {
            throw new SQLException(
                "Database password is not configured. Set LAB_DB_PASSWORD.");
        }

        try {
            Class.forName("oracle.jdbc.OracleDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Oracle JDBC driver is not available.", e);
        }

        return DriverManager.getConnection(url, user, password);
    }

    private static String getValue(
            String environmentName, String propertyName, String defaultValue) {
        String value = System.getProperty(propertyName);
        if (value != null && value.trim().length() > 0) {
            return value.trim();
        }

        value = System.getenv(environmentName);
        if (value != null && value.trim().length() > 0) {
            return value.trim();
        }
        return defaultValue;
    }
}
