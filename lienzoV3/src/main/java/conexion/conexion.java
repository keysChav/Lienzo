package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexion {
    Connection cx = null;
    
    public Connection conectar() {
        try {
        	Class.forName("org.sqlite.JDBC");
            cx = DriverManager.getConnection("jdbc:sqlite:gestionartista.db");
            System.out.println("¡Conectado a SQLite exitosamente!");
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error al conectar a la base de datos:");
            e.printStackTrace();
        }
        return cx;
    }
    
    public void desconectar() {
        try {
            if (cx != null && !cx.isClosed()) {
                cx.close();
                System.out.println("Desconectado de la base de datos.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }   
}