package com.lab.dao;

import com.lab.model.Staff;
import com.lab.model.Student;
import com.lab.model.UserAccount;
import com.lab.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserAccountDAO {
    public boolean emailExists(String email) throws SQLException {
        String sql =
            "SELECT 1 FROM SYSTEM.USER_ACCOUNT WHERE LOWER(EMAIL) = LOWER(?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, email);
            try (ResultSet result = statement.executeQuery()) {
                return result.next();
            }
        }
    }

    public boolean studentEnrollmentExists(
            String enrollmentNo, int semester) throws SQLException {
        String sql =
            "SELECT 1 FROM SYSTEM.STUDENT " +
            "WHERE ENROLLMENT_NO = ? AND SEMESTER = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, enrollmentNo);
            statement.setInt(2, semester);
            try (ResultSet result = statement.executeQuery()) {
                return result.next();
            }
        }
    }

    public boolean staffIdentityExists(
            String employeeId, String designation) throws SQLException {
        String sql =
            "SELECT 1 FROM SYSTEM.STAFF " +
            "WHERE EMPLOYEE_ID = ? AND DESIGNATION = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, employeeId);
            statement.setString(2, designation);
            try (ResultSet result = statement.executeQuery()) {
                return result.next();
            }
        }
    }

    public UserAccount findByEmail(String email) throws SQLException {
        String sql =
            "SELECT USER_ID, FULL_NAME, EMAIL, PASSWORD_HASH, PHONE, " +
            "USER_TYPE, DEPARTMENT_DEPARTMENT_ID " +
            "FROM SYSTEM.USER_ACCOUNT WHERE LOWER(EMAIL) = LOWER(?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, email);
            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    return null;
                }

                UserAccount account = new UserAccount();
                account.setUserId(result.getLong("USER_ID"));
                account.setFullName(result.getString("FULL_NAME"));
                account.setEmail(result.getString("EMAIL"));
                account.setPasswordHash(result.getString("PASSWORD_HASH"));
                account.setPhone(result.getString("PHONE"));
                account.setUserType(result.getString("USER_TYPE"));
                long departmentId = result.getLong("DEPARTMENT_DEPARTMENT_ID");
                if (!result.wasNull()) {
                    account.setDepartmentId(departmentId);
                }
                return account;
            }
        }
    }

    public long registerStudent(
            UserAccount account, Student student) throws SQLException {
        Connection connection = null;
        try {
            connection = DBConnection.getConnection();
            connection.setAutoCommit(false);

            long userId = nextUserId(connection);
            insertUserAccount(connection, account, userId);

            String sql =
                "INSERT INTO SYSTEM.STUDENT " +
                "(ENROLLMENT_NO, USER_ID, COURSE, SEMESTER) " +
                "VALUES (?, ?, ?, ?)";
            try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {
                statement.setString(1, student.getEnrollmentNo());
                statement.setLong(2, userId);
                statement.setString(3, student.getCourse());
                statement.setInt(4, student.getSemester());
                statement.executeUpdate();
            }

            connection.commit();
            return userId;
        } catch (SQLException e) {
            rollback(connection);
            throw e;
        } finally {
            close(connection);
        }
    }

    public long registerStaff(
            UserAccount account, Staff staff) throws SQLException {
        Connection connection = null;
        try {
            connection = DBConnection.getConnection();
            connection.setAutoCommit(false);

            long userId = nextUserId(connection);
            insertUserAccount(connection, account, userId);

            String sql =
                "INSERT INTO SYSTEM.STAFF " +
                "(EMPLOYEE_ID, USER_ID, DESIGNATION) " +
                "VALUES (?, ?, ?)";
            try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {
                statement.setString(1, staff.getEmployeeId());
                statement.setLong(2, userId);
                statement.setString(3, staff.getDesignation());
                statement.executeUpdate();
            }

            connection.commit();
            return userId;
        } catch (SQLException e) {
            rollback(connection);
            throw e;
        } finally {
            close(connection);
        }
    }

    private long nextUserId(Connection connection) throws SQLException {
        String sql = "SELECT SYSTEM.LAB_USER_SEQ.NEXTVAL FROM DUAL";
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            if (!result.next()) {
                throw new SQLException("Could not generate USER_ID.");
            }
            return result.getLong(1);
        }
    }

    private void insertUserAccount(
            Connection connection,
            UserAccount account,
            long userId) throws SQLException {
        String sql =
            "INSERT INTO SYSTEM.USER_ACCOUNT " +
            "(USER_ID, FULL_NAME, EMAIL, PASSWORD_HASH, PHONE, " +
            "USER_TYPE, DEPARTMENT_DEPARTMENT_ID) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement statement =
                 connection.prepareStatement(sql)) {
            statement.setLong(1, userId);
            statement.setString(2, account.getFullName());
            statement.setString(3, account.getEmail());
            statement.setString(4, account.getPasswordHash());
            if (account.getPhone() == null || account.getPhone().trim().length() == 0) {
                statement.setString(5, null);
            } else {
                statement.setString(5, account.getPhone());
            }
            statement.setString(6, account.getUserType());
            if (account.getDepartmentId() == null) {
                statement.setObject(7, null);
            } else {
                statement.setLong(7, account.getDepartmentId());
            }
            statement.executeUpdate();
        }
    }

    private void rollback(Connection connection) {
        if (connection != null) {
            try {
                connection.rollback();
            } catch (SQLException ignored) {
            }
    }
    }

    private void close(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException ignored) {
            }
        }
    }
}
