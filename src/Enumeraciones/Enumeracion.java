/*
 * Universidad Politécnica de San Luis Potosi
 * Programacion III Java
 * Programacion Orientada a Objetos
 */
package Enumeraciones;



/**
 *
 * @author Emiliano Lopez Aleman, 182883@upslp.edu.mx, 182883
 */

public class Enumeracion {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Datos objDato=new Datos();
        objDato.imprimirRegistro(Alumno.ALUMNO1);
        objDato.imprimirRegistro(182890);
        objDato.imprimirRegistro(10f);
        objDato.imprimirTodos();
        objDato.buscarNombre("Hotel Vaquero");
        objDato.imprimirHoteles();
        objDato.modificarCosto(Registro.REGISTRO1, 100);
    }

   
    
}
