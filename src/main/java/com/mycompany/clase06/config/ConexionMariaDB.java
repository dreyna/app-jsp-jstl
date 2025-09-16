
package com.mycompany.clase06.config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author Docente
 */
public class ConexionMariaDB {
    // Configuración de conexión
    private static final String URL = "jdbc:mariadb://localhost:3306/dbusuario";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConexion() throws SQLException {
        try {
            Class.forName("org.mariadb.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontró el driver de MariaDB", e);
        }
    }   
}
