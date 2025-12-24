/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lista;

import java.util.ArrayList;
import proyecto1.Producto;

/**
 *
 * @author hp
 */
public class ListaAlmacenamiento {
    private ArrayList <Almacenamiento> listaAlmacenamiento = new ArrayList<>();

    public ListaAlmacenamiento() {
    }
    
    public void creaLista(Almacenamiento obj){
        this.getListaAlmacenamiento().add(obj);//agrego nodos a mi lista
    }

     public void imprimeInventario(){
        for(int i=0;i<this.getListaAlmacenamiento().size();i++){
            System.out.println(this.getListaAlmacenamiento().get(i).imprimirInventario()+" ");//imprime el ticket de cada nodo
        }
         System.out.println("\n---------------------");
    }
     public void realizarCompra(int e){
         this.listaAlmacenamiento.get(e).modificarCantidad(1);
     }
    public void agragarInventario(int nodo, int cant){
           this.getListaAlmacenamiento().get(nodo).modificarCantidad(-cant);
    }
      public void modificarCostoVenta(int nodo,int valor){
        this.getListaAlmacenamiento().get(nodo).setCostoVenta(valor);
    }
      public void realizarCompra(Producto obj,int nodo,int cantidad){
          obj.realizarCompra();
          this.listaAlmacenamiento.get(nodo).modificarCantidad(cantidad);
      }
    /**
     * @return the listaAlmacenamiento
     */
    
    
    
    
    
    
    
    /////ENCAPSULAMIENTO
    public ArrayList <Almacenamiento> getListaAlmacenamiento() {
        return listaAlmacenamiento;
    }

    /**
     * @param listaAlmacenamiento the listaAlmacenamiento to set
     */
    public void setListaAlmacenamiento(ArrayList <Almacenamiento> listaAlmacenamiento) {
        this.listaAlmacenamiento = listaAlmacenamiento;
    }
}
