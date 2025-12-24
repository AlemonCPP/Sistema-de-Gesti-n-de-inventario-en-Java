/*
 * Universidad Politécnica de San Luis Potosi
 * Programacion III Java
 * Programacion Orientada a Objetos
 */
package arreglos;

/**
 *
 * @author Emiliano Lopez Aleman, 182883@upslp.edu.mx, 182883
 */
public class For_Each {
//para java todos los arreglos son objetos
    //private int arreglo[] = new int [10];
    private final int arreglo[];

    public For_Each(int[] arreglo) {
        this.arreglo = arreglo;
    }
    
    public void arreglo(){
        for(int i=0; i<arreglo.length;i++){
            arreglo[i]=2+i;
            System.out.println(arreglo[i]+" ");
        }
    }
    public void con_For_Each(){
        System.out.println("\n** Imprime en el For Each**");
        for(int e: arreglo){//el for each solo es para recorrer
            System.out.println(e+" ");
        }
    }
}
