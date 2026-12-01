package com.lab.dao;

import com.lab.model.Department;
import com.lab.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDAO {
    public List<Department> findAll() throws SQLException {
        List<Department> departments = new ArrayList<Department>();
        String sql =
            "SELECT DEPARTMENT_ID, DEPARTMENT_NAME, DEPARTMENT_CODE, LOCATION " +
            "FROM SYSTEM.DEPARTMENT ORDER BY DEPARTMENT_NAME";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                Department department = new Department();
                department.setDepartmentId(result.getLong("DEPARTMENT_ID"));
                department.setDepartmentName(result.getString("DEPARTMENT_NAME"));
                department.setDepartmentCode(result.getString("DEPARTMENT_CODE"));
                department.setLocation(result.getString("LOCATION"));
                departments.add(department);
            }
        }
        return departments;
    }

    public boolean exists(long departmentId) throws SQLException {
        String sql =
            "SELECT 1 FROM SYSTEM.DEPARTMENT " +
            "WHERE DEPARTMENT_ID = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, departmentId);
            try (ResultSet result = statement.executeQuery()) {
                return result.next();
            }
        }
    }
}
