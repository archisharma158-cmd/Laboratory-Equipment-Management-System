package com.lab.util;

import java.io.Console;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LabAppConnectionTest {
    public static void main(String[] args) {
        Console console = System.console();
        if (console == null) {
            System.out.println(
                "Run this test in a Windows console with an interactive terminal.");
            return;
        }

        char[] password = console.readPassword("Enter LAB_APP password: ");
        System.setProperty("lab.db.password", new String(password));
        java.util.Arrays.fill(password, ' ');

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                 connection.prepareStatement("SELECT 1 FROM DUAL");
             ResultSet result = statement.executeQuery()) {
            if (result.next()) {
                System.out.println("LAB_APP Oracle connection successful.");
            }
        } catch (Exception e) {
            System.out.println("LAB_APP Oracle connection failed.");
        } finally {
            System.clearProperty("lab.db.password");
        }
    }
}
