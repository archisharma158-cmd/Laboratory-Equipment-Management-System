package com.lab.service;

import com.lab.dao.UserAccountDAO;
import com.lab.model.UserAccount;
import com.lab.util.PasswordUtil;

import java.sql.SQLException;

public class AuthenticationService {
    private final UserAccountDAO accountDAO = new UserAccountDAO();

    public UserAccount authenticate(
            String email, String password)
            throws SQLException, IllegalArgumentException {
        if (email == null || email.trim().length() == 0 ||
            password == null || password.length() == 0) {
            throw new IllegalArgumentException(
                "Email and password are required.");
        }

        UserAccount account =
            accountDAO.findByEmail(email.trim());
        if (account == null ||
            !PasswordUtil.verify(password, account.getPasswordHash())) {
            throw new IllegalArgumentException(
                "Invalid email or password.");
        }
        return account;
    }
}
