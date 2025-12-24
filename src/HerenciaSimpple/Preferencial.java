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
public class Preferencial extends Taquilla{
    protected void recibo_compra(){
        super.recibo_compra();
        float total=((no_ninios* PRECIO_N)+(no_adultos * PRECIO_A))*.75f;
        System.out.println("Total a pagar: "+total);
    }

}
