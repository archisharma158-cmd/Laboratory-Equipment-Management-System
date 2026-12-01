package com.lab.controller;

import com.lab.model.UserAccount;
import com.lab.service.AuthenticationService;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final AuthenticationService authenticationService =
        new AuthenticationService();

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("currentUser") != null) {
            response.sendRedirect(request.getContextPath() + "/dashboard");
            return;
        }
        request.getRequestDispatcher("/jsp/login.jsp")
            .forward(request, response);
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            UserAccount account =
                authenticationService.authenticate(email, password);
            HttpSession session = request.getSession(true);
            session.setAttribute("currentUser", account);
            session.setAttribute("userId", account.getUserId());
            session.setAttribute("fullName", account.getFullName());
            session.setAttribute("userType", account.getUserType());
            session.setMaxInactiveInterval(30 * 60);
            response.sendRedirect(request.getContextPath() + "/dashboard");
        } catch (IllegalArgumentException e) {
            request.setAttribute("errorMessage", e.getMessage());
            request.getRequestDispatcher("/jsp/login.jsp")
                .forward(request, response);
        } catch (SQLException e) {
            request.setAttribute(
                "errorMessage",
                "Authentication is temporarily unavailable.");
            request.getRequestDispatcher("/jsp/login.jsp")
                .forward(request, response);
        }
    }
}
