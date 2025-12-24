/*
 * Universidad Politécnica de San Luis Potosi
 * Programacion III Java
 * Programacion Orientada a Objetos
 */
package proyecto1;

/**
 *
 * @author Emiliano Lopez Aleman, 182883@upslp.edu.mx, 182883
 */
public class Producto {
    private String nombre;
    private int cantidad;
    private int precio;
    private int idProducto;
    private int subtotal=0;
    private static String TIENDA="Abarrotes don chuy";
    private static int total=0;

    public Producto(){
        
    }
    public Producto(String nombre, int cantidad, int precio, int idProducto) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precio = precio;
        this.idProducto = idProducto;
    }
    
    public String imprimirTicket(){
        return  "---------------\n" +
                "idProducto: " + getIdProducto() + "\n" +
                "Producto: " + getNombre() + "\n" +
                "Cantidad: " + getCantidad() + "\n"+
                "costo: " + getPrecio() + "\n" +
                "subtotal: " + getSubtotal();

                }
    
    public void realizarCompra(){
        this.setSubtotal(this.getCantidad() * this.getPrecio());
        this.setSubtotal(getSubtotal());
        setTotal(this.getSubtotal());
        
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
     * @return the precio
     */
    public int getPrecio() {
        return precio;
    }

    /**
     * @param precio the precio to set
     */
    public void setPrecio(int precio) {
        this.precio = precio;
    }

    /**
     * @return the idProducto
     */
    public int getIdProducto() {
        return idProducto;
    }

    /**
     * @param idProducto the idProducto to set
     */
    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    /**
     * @return the subtotal
     */
    public int getSubtotal() {
        return subtotal;
    }

    /**
     * @param subtotal the subtotal to set
     */
    public void setSubtotal(int subtotal) {
        this.subtotal = subtotal;
    }

    /**
     * @return the TIENDA
     */
    public static String getTIENDA() {
        return TIENDA;
    }

    /**
     * @param aTIENDA the TIENDA to set
     */
    public static void setTIENDA(String aTIENDA) {
        TIENDA = aTIENDA;
    }

    /**
     * @return the total
     */
    public static int getTotal() {
        return total;
    }

    /**
     * @param aTotal the total to set
     */
    public static void setTotal(int aTotal) {
        total += aTotal;
        
    }
}
