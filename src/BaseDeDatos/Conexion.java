/*
 * Universidad Politécnica de San Luis Potosi
 * Programacion III Java
 * Programacion Orientada a Objetos
 */
package BaseDeDatos;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author Emiliano Lopez Aleman, 182883@upslp.edu.mx, 182883
 */
public class Conexion {
    private Connection con;
    public Connection conectar(){
        try{
            Class.forName("com.mysql.cj.jbdc.Driver");
            con=DriverManager.getConnection("jbdc:mysql://localhost:3306/upslpbd","root","");
            System.out.println("OK :");
            
        }catch(ClassNotFoundException | SQLException e){
            System.out.println("Error : ("+e);
        }
        return con;
    }
    
}
