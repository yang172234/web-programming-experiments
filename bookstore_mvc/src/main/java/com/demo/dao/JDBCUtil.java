package com.demo.dao;

import java.sql.*;

public class JDBCUtil {
    private static final String DB_URL = "jdbc:sqlite:D:/dropbox/bookstore.db";
    private static final String DB_DRIVER = "org.sqlite.JDBC";

    public static Connection getConnection() {
        try {
            Class.forName(DB_DRIVER);
            return DriverManager.getConnection(DB_URL);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try { conn.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }
}