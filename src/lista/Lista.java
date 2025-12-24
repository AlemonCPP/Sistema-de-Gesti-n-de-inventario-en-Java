/*
 * Universidad Politécnica de San Luis Potosi
 * Programacion III Java
 * Programacion Orientada a Objetos
 */
package lista;

import proyecto1.Persona;
import proyecto1.Producto;

/**
 *
 * @author Emiliano Lopez Aleman, 182883@upslp.edu.mx, 182883
 */
public class Lista {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        /*
        Producto objProducto1=new Producto("sopa",2,10,1);
        Producto objProducto2=new Producto("Aceite",3,40,23);
        Producto objProducto3=new Producto("Sal",2,15,65);
        Producto objProducto4=new Producto("crema",5,100,12);
        ListaProducto objLista= new ListaProducto();
        objLista.creaLista(objProducto1);
        objLista.creaLista(objProducto2);
        objLista.creaLista(objProducto3);
        objLista.creaLista(objProducto4);
        objLista.realizaCompra();
        objLista.imprimeCompra();
        objLista.modificaCompra(1, 30);
        System.out.println("----------------");
        objLista.imprimeCompra();
        
        ListaProducto objLista5 = new  ListaProducto();
        objLista5.creaLista(objProducto1);
        objLista5.creaLista(objProducto2);
        objLista5.creaLista(objProducto3);
        objLista5.creaLista(objProducto4);
        objLista5.realizaCompra();
        
         ListaProducto objLista6 = new  ListaProducto();           
        
         objLista6.creaLista(objProducto1);
        objLista6.creaLista(objProducto2);
        objLista6.creaLista(objProducto3);
        objLista6.realizaCompra();
        
        ListaProducto objLista7 = new  ListaProducto();  
        objLista7.creaLista(objProducto3);
        objLista7.creaLista(objProducto4);
         objLista7.realizaCompra();
         
         objLista7.imprimeCompra();  
         System.out.println("------------");
       Producto objProducto5=new Producto("Sustituye el objeto",6,123,17);
       objLista.sutituirPosicion(objProducto5, 1);
       objLista.imprimeCompra();
        System.out.println("---------------");
        
        objLista5.elminaCompra();
        System.out.println("1");
        
        ListadeListas objListota = new ListadeListas();
        objListota.creaLista(objLista5.getListaProductos());
         objListota.creaLista(objLista6.getListaProductos());
          objListota.creaLista(objLista7.getListaProductos());
           objListota.imprimeLista();

        Persona objPersona = new Persona("Emiliano", 18,"Lopez Aleman", 75.5f,"REP DE COLOMBIA", "ITI", "NOSE", 24,"Croqueta", "aksj182383", "masculino", "cafe", "quemado", "negro", "ondulado", 1.85f, "mexicano'1");
        Unidimensional obj=new Unidimensional ();
        obj.insertaDato();
        obj.imprimeForEach();
        System.out.println("\n\n");
        
        obj.imprimeIterator();
        System.out.println("\n\n");
        
        obj.imprimeGet();
        System.out.println("\n\n");
        
        Bidimensional aml=new Bidimensional();
        aml.bidiArrayList();
        aml.bidiArrayList(objPersona,10,"cadenita");
        aml.imprimeGet();
        aml.imprimeIterator();
        aml.imprimeClase(2);
        
    */  Almacenamiento objInv1=new Almacenamiento("sopa",2,10,1,5);
        Almacenamiento objInv2=new Almacenamiento("Aceite",3,40,23,5);
         Almacenamiento objInv3=new Almacenamiento("Sal",2,15,65,5);
         Almacenamiento objInv4=new Almacenamiento("crema",5,100,12,5);
       ListaAlmacenamiento lista = new ListaAlmacenamiento();
       lista.creaLista(objInv1);
       lista.creaLista(objInv2);
       lista.creaLista(objInv3);
       lista.creaLista(objInv4);
       lista.imprimeInventario();
        Producto objProducto1=new Producto("sopa",2,10,1);
        Producto objProducto2=new Producto("Aceite",3,40,23);
        Producto objProducto3=new Producto("Sal",2,15,65);
        Producto objProducto4=new Producto("crema",5,100,12);
        lista.modificarCostoVenta(0, 100);
        lista.realizarCompra(objProducto1, 0,1);
        lista.agragarInventario(2, 10);
               lista.imprimeInventario();
    }

    
}
