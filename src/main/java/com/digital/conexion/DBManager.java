package com.digital.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author user
 */
public class DBManager {
    
    private static final String URL = "jdbc:mysql://localhost:3306/db_rrhh_antioquia?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "1028140666";
    
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Driver MySQL no encontrado", e);
        }
    }
    
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    
    public static boolean probarConexion() {
        try (Connection conn = getConnection()) {
            System.out.println("✓ Conexión exitosa");
            return true;
        } catch (SQLException e) {
            System.err.println("✗ Error: " + e.getMessage());
            return false;
        }
       
    }
}