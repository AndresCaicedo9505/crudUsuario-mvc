package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
 // Configuración de la base de datos
    private static final String URL = "jdbc:mysql://localhost:3306/gestion_usuarios";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "Admin"; // CAMBIAR por tu contraseña
    
    // Método para obtener conexión
    public static Connection getConexion() {
        try {
            // Cargar el driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Crear conexión
            Connection conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            System.out.println(" Conexión exitosa a la base de datos");
            return conexion;
            
        } catch (ClassNotFoundException e) {
            System.err.println(" Error: Driver MySQL no encontrado");
            e.printStackTrace();
            return null;
        } catch (SQLException e) {
            System.err.println(" Error de conexión a la base de datos: " + e.getMessage());
            return null;
        }
    }
    
    // Método para cerrar conexión
    public static void cerrarConexion(Connection conexion) {
        if (conexion != null) {
            try {
                conexion.close();
                System.out.println(" Conexión cerrada");
            } catch (SQLException e) {
                System.err.println(" Error al cerrar conexión: " + e.getMessage());
            }
        }
    }
    
    // Método para probar conexión
    public static void main(String[] args) {
        Connection conexion = getConexion();
        if (conexion != null) {
            System.out.println(" Prueba de conexión exitosa!");
            cerrarConexion(conexion);
        } else {
            System.out.println(" Fallo en la conexión");
        }
    }
}

