/*
 * Universidad Politécnica de San Luis Potosi
 * Programacion III Java
 * Programacion Orientada a Objetos
 */
package lista;

import java.util.ArrayList;
import proyecto1.Producto;

/**
 *
 * @author Emiliano Lopez Aleman, 182883@upslp.edu.mx, 182883
 */
public class ListaProducto {
    private ArrayList <Producto> listaProductos=new ArrayList <>();

    public ListaProducto() {
    }
    
    public void creaLista(Producto producto){
        this.getListaProductos().add(producto);//agrego nodos a mi lista
    }
    public void realizaCompra(){
        for(int i=0;i<this.getListaProductos().size();i++){
            this.getListaProductos().get(i).realizarCompra();//compra desde el nodo que esta en esa posicion
            this.getListaProductos().get(i).setCantidad(this.getListaProductos().get(i).getCantidad()-1);
        }
    }
    public void imprimeCompra(){
        for(int i=0;i<this.getListaProductos().size();i++){
            System.out.println(this.getListaProductos().get(i).imprimirTicket()+" ");//imprime el ticket de cada nodo
        }
        System.out.println(Producto.getTotal());
    }
    
    public void modificaCompra(int id,int costo){
      
          Producto.setTotal(Producto.getTotal()- this.getListaProductos().get(id).getSubtotal());
          
          this.listaProductos.get(id).setSubtotal(this.listaProductos.get(id).getCantidad()*costo);
          this.listaProductos.get(id).setPrecio(costo);
          Producto.setTotal(Producto.getTotal()+this.getListaProductos().get(id).getSubtotal());
        
        
    }
    public void eliminaDetalle(int id){
        Producto.setTotal(Producto.getTotal()- this.getListaProductos().get(id).getSubtotal());
        this.getListaProductos().remove(id);
    }
    public void elminaCompra(){
        this.getListaProductos().clear();//se hecha toda la lista
        
    }
    public void agregarSustitucion (Producto obj, int id){
        this.getListaProductos().add(id,obj);
        this.getListaProductos().get(id).realizarCompra();
    }
    public void sutituirPosicion (Producto obj,int id){
        Producto.setTotal(Producto.getTotal()-this.listaProductos.get(id).getSubtotal());
        this.getListaProductos().set(id, obj);
        this.getListaProductos().get(id).realizarCompra();
    }
    
    /**
     * @return the listaProductos
     */
    public ArrayList <Producto> getListaProductos() {
        return listaProductos;
    }

    /**
     * @param listaProductos the listaProductos to set
     */
    public void setListaProductos(ArrayList <Producto> listaProductos) {
        this.listaProductos = listaProductos;
    }
}
