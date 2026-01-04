package clases;
import java.sql.*;
/**
 *
 * @author Dango
 */
public class Conexion {
    //Conexion local
    public static Connection conectar() {
        try {
            Connection cn = DriverManager.getConnection("jdbc:mysql://localhost/bd_ds","root", "");
            return cn;
            
        } catch (SQLException e) {
            System.out.println("Error en la coexion local." + e);
        }
        return (null);
    }
    
    
}
