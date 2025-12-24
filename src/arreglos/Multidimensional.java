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
public class Multidimensional {
    private final String [][] nombres;

    public Multidimensional(String[][] nombres) {
        this.nombres = nombres;
    }
    public void imprimeMulti(){
        for(String []n: nombres){
            for(String x:n){
                System.out.println(x+" ");
            }
            System.out.println();
        }
    }
}
