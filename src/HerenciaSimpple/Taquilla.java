/*
 * Universidad Politécnica de San Luis Potosi
 * Programacion III Java
 * Programacion Orientada a Objetos
 */
package HerenciaSimpple;

/**
 *
 * @author Emiliano Lopez Aleman, 182883@upslp.edu.mx, 182883
 */
public class Taquilla extends Object{//todas las clases heredan de object
    protected final float PRECIO_N=35F;
    protected final float PRECIO_A=55F;
    protected int no_ninios;
    protected int no_adultos;
    protected String peli;
//public todas;
//protected las hijas;
//private la clase;
    protected void recibe(int no_ninios, int no_adultos, String peli) {
        this.no_ninios = no_ninios;
        this.no_adultos = no_adultos;
        this.peli = peli;
    }
    
    protected void recibo_compra(){
        System.out.println("Boletos ninos: "+no_ninios+"\n");
        System.out.println("Boletos adultos: "+no_adultos+"\n");
        System.out.println("Pelicula: "+peli+"\n");
    }

    
}
