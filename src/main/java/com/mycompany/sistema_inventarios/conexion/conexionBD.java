package com.mycompany.sistema_inventarios.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexionBD {

    // Cambia aquí si tu puerto de MySQL es diferente (el estándar es 3306)
    private static final String URL = "jdbc:mysql://localhost:3306/sistema_inventarios?serverTimezone=UTC&useSSL=false";
    private static final String USER = "root";
    
    // IMPORTANTE: Coloca aquí la contraseña real de tu MySQL Workbench. 
    // Si no le pusiste contraseña al instalar MySQL, déjala vacía: ""
    private static final String PASSWORD = "P4ssword"; 

    public static Connection obtenerConexion() throws SQLException {
        try {
            // Fuerza la carga del conector que agregamos en el pom.xml
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("¡Error! No se encontró el Driver de MySQL: " + e.getMessage());
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}