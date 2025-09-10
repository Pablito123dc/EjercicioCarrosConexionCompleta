/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciocarrosconeccioncompleta;

/**
 *
 * @author Pablo Alexander
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    // Ajusta estos valores a tu base de datos
    private static final String URL = "jdbc:mysql://localhost:3306/vehiculos";
    private static final String USER = "root"; 
    private static final String PASSWORD = ""; 

    public static Connection conectar() {
        Connection con = null;
        try {
            con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Conexion exitosa a la base de datos.");
        } catch (SQLException e) {
            System.out.println("❌ Error de conexion: " + e.getMessage());
        }
        return con;
    }
}