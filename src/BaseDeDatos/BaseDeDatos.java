/*
 * Universidad Politécnica de San Luis Potosi
 * Programacion III Java
 * Programacion Orientada a Objetos
 */
package BaseDeDatos;
import java.sql.Connection;
//import PdfClase.Reporte1;

/**
 *
 * @author Emiliano Lopez Aleman, 182883@upslp.edu.mx, 182883
 */
public class BaseDeDatos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Conexion conexion = new Conexion();
        Connection con = conexion.conectar();
        ListaPersonaDB obj= new ListaPersonaDB(con);
        obj.creaLista();
        obj.imprimeIterator();
        //Reporte1 objrep=new Reporte1(obj);
        //objRep.pdfPersona("Prueba.pdf");
        
        
    }
    
}
