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
public enum Registro {
    
    REGISTRO1("Hotel Los Alpes","Rep Colombia",01,222,3000),
    REGISTRO2("el buen descanso","Rep Canada",02,201,3500),
    REGISTRO3("Hotel madrid","Rep Peru",03,333,6000),
    REGISTRO4("Hotel Vaquero","Rep Argentina",04,250,8000),
    REGISTRO5("hotel Fleming","Trinidad y Tobago",05,105,10000);
    
    private String nombre;
    private String ubicacion;
    private int numR;
    private int numH;
    private int costo;

    private Registro(String nombre, String ubicacion, int numR, int numH, int costo) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.numR = numR;
        this.numH = numH;
        this.costo = costo;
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
     * @return the ubicacion
     */
    public String getUbicacion() {
        return ubicacion;
    }

    /**
     * @param ubicacion the ubicacion to set
     */
    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    /**
     * @return the numR
     */
    public int getNumR() {
        return numR;
    }

    /**
     * @param numR the numR to set
     */
    public void setNumR(int numR) {
        this.numR = numR;
    }

    /**
     * @return the numH
     */
    public int getNumH() {
        return numH;
    }

    /**
     * @param numH the numH to set
     */
    public void setNumH(int numH) {
        this.numH = numH;
    }

    /**
     * @return the costo
     */
    public int getCosto() {
        return costo;
    }

    /**
     * @param costo the costo to set
     */
    public void setCosto(int costo) {
        this.costo = costo;
    }
    
}
