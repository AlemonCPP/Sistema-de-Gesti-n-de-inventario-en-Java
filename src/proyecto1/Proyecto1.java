/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto1;//la primer linea de codigo en el programa

import BaseDeDatos.Conexion;
import BaseDeDatos.Personabd;
import java.sql.Connection;
import java.sql.SQLException;

/**
 *
 * @author 182883
 */
public class Proyecto1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws SQLException {
        // TODO code application logic here
        Conexion conexion = new Conexion();
        Connection con =conexion.conectar();
        /*
        Persona objPersona1 = new Persona();
        System.out.println(Persona.getCantidad());
        Persona objPersona2 = new Persona("Emiliano");
        Persona objPersona3 = new Persona(24,75);
        Persona objPersona4 = new Persona("Emiliano",19,"Rep de colombia");

        System.out.println(objPersona2.imprimeRegistro());
        System.out.println(objPersona1.ejercitarse(2));
        System.out.println(objPersona2.consumirAlimento("carne"));
        System.out.println(objPersona3.estudiar("ITI"));
        System.out.println(objPersona4.trabajar("local"));
         
        Producto objProducto1 = new Producto("sopa",2,10,1);
        Producto objProducto2 = new Producto("aceite",3,40,23);
        Producto objProducto3 = new Producto("sopa",2,15,65);
        Producto objProducto4 = new Producto("sopa",5,100,12);
        System.out.println(Producto.getTIENDA());
        objProducto1.realizarCompra();
        objProducto2.realizarCompra();
        objProducto3.realizarCompra();
        objProducto4.realizarCompra();
        System.out.println(objProducto1.imprimirTicket());
        System.out.println(objProducto2.imprimirTicket());
        System.out.println(objProducto3.imprimirTicket());
        System.out.println(objProducto4.imprimirTicket());
        System.out.println(Producto.getTotal());
    */
        Persona objPersona = new Persona();
        //Persona objPersona2 = new Persona();
      //  Persona objPersona3 = new Persona();
        objPersona.setNombre("Emiliano");
        objPersona.setApellidos("Lopez");
        //objPersona2.setNombre("Francisco");
       // objPersona2.setApellidos("Javier");
       // objPersona3.setNombre("Emiliano"); 
       // objPersona3.setApellidos("Lopez");
       Mascota objMascota = new Mascota();
       objMascota.setNombre("priscila");
       
       Producto objProducto = new Producto("sopa",2,10,1);
       objProducto.realizarCompra();
     
        
        RecordGame objRecordGame1=new RecordGame(objPersona,"comoNO",1,34,"FACIL");
        objRecordGame1.jugar();
        objRecordGame1.setPuntos(10);
        objRecordGame1.jugar();
        objRecordGame1.setPuntos(20);
        objRecordGame1.jugar();
        objRecordGame1.setPuntos(30);
        objRecordGame1.jugar();
        objRecordGame1.setPuntos(40);
        objRecordGame1.jugar();
        
        RelacionClase objRClase = new RelacionClase(objMascota,objPersona,objProducto,objRecordGame1);
        System.out.println(objRClase.jugar());
        System.out.println(objRClase.tenerMascota());
        System.out.println(objRClase.comprar());
        
    }
    
}
