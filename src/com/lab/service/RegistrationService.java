package com.lab.service;

import com.lab.dao.DepartmentDAO;
import com.lab.dao.UserAccountDAO;
import com.lab.model.Staff;
import com.lab.model.Student;
import com.lab.model.UserAccount;
import com.lab.util.PasswordUtil;

import java.sql.SQLException;

public class RegistrationService {
    private final UserAccountDAO accountDAO = new UserAccountDAO();
    private final DepartmentDAO departmentDAO = new DepartmentDAO();

    public long registerStudent(
            String fullName,
            String email,
            String password,
            String confirmPassword,
            String phone,
            long departmentId,
            String enrollmentNo,
            String course,
            int semester) throws Exception {
        validateCommon(fullName, email, password, confirmPassword, phone);

        if (enrollmentNo == null || enrollmentNo.trim().length() == 0) {
            throw new IllegalArgumentException("Enrollment number is required.");
        }
        if (course == null || course.trim().length() == 0) {
            throw new IllegalArgumentException("Course is required.");
        }
        if (semester < 1 || semester > 12) {
            throw new IllegalArgumentException("Semester must be between 1 and 12.");
        }

        checkDepartmentAndDuplicates(
            email, departmentId, enrollmentNo, null, null, semester);

        Student student = new Student();
        UserAccount account = buildAccount(
            fullName, email, password, phone, departmentId, "STUDENT");
        student.setEnrollmentNo(enrollmentNo.trim());
        student.setCourse(course.trim());
        student.setSemester(semester);

        return accountDAO.registerStudent(account, student);
    }

    public long registerStaff(
            String fullName,
            String email,
            String password,
            String confirmPassword,
            String phone,
            long departmentId,
            String employeeId,
            String designation) throws Exception {
        validateCommon(fullName, email, password, confirmPassword, phone);

        if (employeeId == null || employeeId.trim().length() == 0) {
            throw new IllegalArgumentException("Employee ID is required.");
        }
        if (designation == null || designation.trim().length() == 0) {
            throw new IllegalArgumentException("Designation is required.");
        }

        checkDepartmentAndDuplicates(
            email, departmentId, null, employeeId, designation, 0);

        Staff staff = new Staff();
        UserAccount account = buildAccount(
            fullName, email, password, phone, departmentId, "STAFF");
        staff.setEmployeeId(employeeId.trim());
        staff.setDesignation(designation.trim());

        return accountDAO.registerStaff(account, staff);
    }

    private void validateCommon(
            String fullName,
            String email,
            String password,
            String confirmPassword,
            String phone) {
        if (fullName == null || fullName.trim().length() < 2) {
            throw new IllegalArgumentException("Full name must contain at least 2 characters.");
        }
        if (email == null || !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new IllegalArgumentException("A valid email address is required.");
        }
        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException(
                "Password must contain at least 8 characters.");
        }
        if (!password.equals(confirmPassword)) {
            throw new IllegalArgumentException("Passwords do not match.");
        }
        if (phone != null && phone.trim().length() > 15) {
            throw new IllegalArgumentException("Phone number is too long.");
        }
    }

    private void checkDepartmentAndDuplicates(
            String email,
            long departmentId,
            String enrollmentNo,
            String employeeId,
            String designation,
            int semester) throws SQLException {
        if (!departmentDAO.exists(departmentId)) {
            throw new IllegalArgumentException("A valid department is required.");
        }
        if (accountDAO.emailExists(email.trim())) {
            throw new IllegalArgumentException(
                "An account with this email already exists.");
        }
        if (enrollmentNo != null &&
            accountDAO.studentEnrollmentExists(enrollmentNo.trim(), semester)) {
            throw new IllegalArgumentException(
                "This student enrollment and semester already exist.");
        }
        if (employeeId != null &&
            accountDAO.staffIdentityExists(employeeId.trim(), designation.trim())) {
            throw new IllegalArgumentException(
                "This employee ID and designation already exist.");
        }
    }

    private UserAccount buildAccount(
            String fullName,
            String email,
            String password,
            String phone,
            long departmentId,
            String userType) {
        UserAccount account = new UserAccount();
        account.setFullName(fullName.trim());
        account.setEmail(email.trim().toLowerCase());
        account.setPasswordHash(PasswordUtil.hash(password));
        account.setPhone(phone == null ? null : phone.trim());
        account.setUserType(userType);
        account.setDepartmentId(departmentId);
        return account;
    }
}
