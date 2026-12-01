package com.lab.model;

public class Staff extends UserAccount {
    private static final long serialVersionUID = 1L;

    private String employeeId;
    private String designation;

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }
}
