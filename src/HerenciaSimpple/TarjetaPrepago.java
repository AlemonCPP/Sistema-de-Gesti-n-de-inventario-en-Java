/*
 * Universidad Politécnica de San Luis Potosi
 * Programacion III Java
 * Programacion Orientada a Objetos
 */
package HerenciaSimpple;

import java.util.Scanner;

/**
 *
 * @author Emiliano Lopez Aleman, 182883@upslp.edu.mx, 182883
 */
public class TarjetaPrepago extends Taquilla{
    private final Scanner entra = new Scanner(System.in);
    
    protected void recibo_compra(){
        super.recibo_compra();;
        int entradas;
        System.out.println("No. de Entradas: ");
        entradas=entra.nextInt();
        System.out.println("Entradas restantes: "+(entradas-(no_ninios+no_adultos)));
    }
    
}
