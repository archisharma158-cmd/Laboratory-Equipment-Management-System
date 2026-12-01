package com.lab.controller;

import com.lab.dao.DepartmentDAO;
import com.lab.model.Department;
import com.lab.service.RegistrationService;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegistrationServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final RegistrationService registrationService =
        new RegistrationService();
    private final DepartmentDAO departmentDAO = new DepartmentDAO();

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        loadDepartments(request, response);
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String role = trim(request.getParameter("userType"));

        try {
            long departmentId = Long.parseLong(
                trim(request.getParameter("departmentId")));

            if ("STUDENT".equalsIgnoreCase(role)) {
                int semester = Integer.parseInt(
                    trim(request.getParameter("semester")));
                registrationService.registerStudent(
                    trim(request.getParameter("fullName")),
                    trim(request.getParameter("email")),
                    request.getParameter("password"),
                    request.getParameter("confirmPassword"),
                    trim(request.getParameter("phone")),
                    departmentId,
                    trim(request.getParameter("enrollmentNo")),
                    trim(request.getParameter("course")),
                    semester);
            } else if ("STAFF".equalsIgnoreCase(role)) {
                registrationService.registerStaff(
                    trim(request.getParameter("fullName")),
                    trim(request.getParameter("email")),
                    request.getParameter("password"),
                    request.getParameter("confirmPassword"),
                    trim(request.getParameter("phone")),
                    departmentId,
                    trim(request.getParameter("employeeId")),
                    trim(request.getParameter("designation")));
            } else {
                throw new IllegalArgumentException(
                    "User type must be STUDENT or STAFF.");
            }

            request.getSession(true).setAttribute(
                "registrationSuccess",
                "Registration completed successfully.");
            response.sendRedirect(request.getContextPath() + "/login");
        } catch (NumberFormatException e) {
            request.setAttribute(
                "errorMessage", "Department and semester must be valid numbers.");
            loadDepartments(request, response);
        } catch (IllegalArgumentException e) {
            request.setAttribute("errorMessage", e.getMessage());
            loadDepartments(request, response);
        } catch (SQLException e) {
            request.setAttribute(
                "errorMessage",
                "The registration could not be completed. " +
                "Please verify the database configuration and try again.");
            loadDepartments(request, response);
        } catch (Exception e) {
            request.setAttribute(
                "errorMessage", "An unexpected registration error occurred.");
            loadDepartments(request, response);
        }
    }

    private void loadDepartments(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<Department> departments = departmentDAO.findAll();
            request.setAttribute("departments", departments);
            request.getRequestDispatcher("/jsp/register.jsp")
                .forward(request, response);
        } catch (SQLException e) {
            request.setAttribute(
                "errorMessage",
                "Department records could not be loaded from Oracle.");
            request.getRequestDispatcher("/jsp/register.jsp")
                .forward(request, response);
        }
    }

    private String trim(String value) {
        return value == null ? "" : value.trim();
    }
}
