package com.satyakirah.backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbUtil {

    // Reads from environment variables when set (use these on the live server),
    // falls back to local defaults so it also works straight away on your machine.
    private static final String URL =
            System.getenv().getOrDefault("DB_URL",
                    "jdbc:mysql://localhost:3306/Satya_Ki_Rah?useSSL=false&serverTimezone=UTC");
    private static final String USER =
            System.getenv().getOrDefault("DB_USER", "skrapp");
    private static final String PASSWORD =
            System.getenv().getOrDefault("DB_PASSWORD", "lakshay15");

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL JDBC driver not found on classpath", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}