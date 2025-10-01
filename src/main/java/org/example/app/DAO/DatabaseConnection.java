package org.example.app.DAO;

import org.example.app.db.AppProperties;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.IOException;

public class DatabaseConnection {
    private static final String DB_URL_KEY = "db_url";
    private static Connection connection = null;

    public static Connection getConnection() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            return connection;
        }
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            AppProperties properties = AppProperties.getInstance();
            String url = properties.getProperty(DB_URL_KEY);
            connection = DriverManager.getConnection(url);
            return connection;
        } catch (ClassNotFoundException e) {
            throw new SQLException("SQL Server JDBC Driver not found", e);
        } catch (IOException e) {
            throw new SQLException("Failed to load application properties", e);
        }
    }

    public static boolean testConnection() {
        try {
            AppProperties properties = AppProperties.getInstance();
            properties.load();
            Connection conn = getConnection();
            return conn != null && !conn.isClosed();
        } catch (SQLException | IOException e) {
            return false;
        }
    }

    public static void closeConnection() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            try {
                connection.close();
            } finally {
                connection = null;
            }
        }
    }
}