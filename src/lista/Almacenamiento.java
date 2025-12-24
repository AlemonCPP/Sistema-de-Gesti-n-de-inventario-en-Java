/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lista;

/**
 *
 * @author hp
 */
public class Almacenamiento {
    private String nombre;
    private int costoVenta;
    private int cantidad;
    private int costoCompra;
    private int idProducto;

    public Almacenamiento(String nombre, int cantidad, int costoVenta, int idProducto,int costoCompra) {
        this.nombre = nombre;
        this.costoVenta = costoVenta;
        this.cantidad = cantidad;
        this.costoCompra = costoCompra;
        this.idProducto=idProducto;
    }

    public Almacenamiento() {
    }
    
    public void modificarCantidad(int cant){
        this.setCantidad(this.getCantidad()-cant);
    }
   
    
    public String imprimirInventario(){
        return "Nombre: "+this.getNombre()+"\n"+
                "Costo Venta: "+this.getCostoVenta()+"\n"+
                "Costo Compra:  "+this.getCostoCompra()+"\n"+
                "Cantidad: "+this.getCantidad();
    }

    /**
     * @return the nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return the costoVenta
     */
    public int getCostoVenta() {
        return costoVenta;
    }

    /**
     * @param costoVenta the costoVenta to set
     */
    public void setCostoVenta(int costoVenta) {
        this.costoVenta = costoVenta;
    }

    /**
     * @return the cantidad
     */
    public int getCantidad() {
        return cantidad;
    }

    /**
     * @param cantidad the cantidad to set
     */
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    /**
     * @return the costoCompra
     */
    public int getCostoCompra() {
        return costoCompra;
    }

    /**
     * @param costoCompra the costoCompra to set
     */
    public void setCostoCompra(int costoCompra) {
        this.costoCompra = costoCompra;
    }
}
