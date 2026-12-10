package com.tecnostore.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Clase centralizada de gestión de conexión a base de datos
public class ConexionDB {
    private static final String URL = "jdbc:mysql://localhost:3306/tecnostore_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // <-- Pon aquí tu clave de MySQL si tienes

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void cerrarConexion(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar conexión: " + e.getMessage());
            }
        }
    }
}
