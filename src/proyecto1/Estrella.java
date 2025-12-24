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
public class Estrella {
    private String tonalidad;
    private String luminosidad;
    private String tamaño;
    private String color;
    private int edad;
    public static int cantidad=0;

    public Estrella(String tonalidad, String luminosidad, String tamaño, String color, int edad) {
        this.tonalidad = tonalidad;
        this.luminosidad = luminosidad;
        this.tamaño = tamaño;
        this.color = color;
        this.edad = edad;
        cantidad++;// no se pone el this porque no es del objeto, es de la clase
    }
    public Estrella(){
        cantidad++;
    }
    public String imprimir(){
        return "Tonalidad: "+ this.tonalidad + "\n"+
                "luminosidad: "+ this.luminosidad + "\n"+
                "tamaño: "+ this.tamaño + "\n"+
                "color: "+ this.color + "\n"+
                "edad: "+ this.edad + "\n";
    }
        
    /**
     * @return the tonalidad
     */
    public String getTonalidad() {
        return tonalidad;
    }

    /**
     * @param tonalidad the tonalidad to set
     */
    public void setTonalidad(String tonalidad) {
        this.tonalidad = tonalidad;
    }

    /**
     * @return the luminosidad
     */
    public String getLuminosidad() {
        return luminosidad;
    }

    /**
     * @param luminosidad the luminosidad to set
     */
    public void setLuminosidad(String luminosidad) {
        this.luminosidad = luminosidad;
    }

    /**
     * @return the tamaño
     */
    public String getTamaño() {
        return tamaño;
    }

    /**
     * @param tamaño the tamaño to set
     */
    public void setTamaño(String tamaño) {
        this.tamaño = tamaño;
    }

    /**
     * @return the color
     */
    public String getColor() {
        return color;
    }

    /**
     * @param color the color to set
     */
    public void setColor(String color) {
        this.color = color;
    }

    /**
     * @return the edad
     */
    public int getEdad() {
        return edad;
    }

    /**
     * @param edad the edad to set
     */
    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    
}
