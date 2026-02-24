package com.dels.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class DatabaseManager {

    private static final String URL = "jdbc:sqlite:evidencias.db";
    private static final String PASSWORD = "Admin_DFI_2026!";

    public static Connection connect() throws SQLException {
        Properties props = new Properties();
        props.setProperty("password", PASSWORD);

        return DriverManager.getConnection(URL, props);
    }

    public static void initializeDatabase() {
    
        String sql = """
            CREATE TABLE IF NOT EXISTS evidences (
                id INTEGER PRIMARY KEY,
                description TEXT NOT NULL,
                file_hash TEXT NOT NULL,
                officer_name TEXT NOT NULL
            );
            """;

    
        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            
    
            stmt.execute(sql);
            
        } catch (SQLException e) {
            System.out.println("Error CRÍTICO de base de datos: " + e.getMessage());
        }
    }
}