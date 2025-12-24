/*
 * Universidad Politécnica de San Luis Potosi
 * Programacion III Java
 * Programacion Orientada a Objetos
 */
package proyecto1;

import java.util.Scanner;

/**
 *
 * @author Emiliano Lopez Aleman, 182883@upslp.edu.mx, 182883
 */
public class Mascota {
   
    private String nombre;
    private int edad;
    private String raza;
    private float peso;
    private String alimento; 
    private Scanner entrada = new Scanner (System.in);//para pode rotmar datos del trabajo

    public Mascota() {
    }

    
     public Mascota(String nombre, int edad, String raza, float peso, String alimento){
        this.nombre = nombre;
        this.edad = edad;
        this.raza = raza;
        this.peso=peso;
        this.alimento=alimento;
    }
     
     public String medirse(float peso){
         return "la mascota pesa :"+peso;
         
     }
     public String comida(String alimento){
         return "la mascota come : "+alimento;
     }
     public String rata(String raza){
         return "la raza de la mascota es : "+raza;
     }
       public void incializa(){
        System.out.println("ALIMENTO: ");//next
        this.setAlimento(entrada.nextLine());//entra todo la cadena 
        System.out.println("NOMBRE: ");
        this.setNombre(entrada.nextLine());
        System.out.println("RAZA: ");
        this.setRaza(entrada.nextLine());
        System.out.println("PESO:");
        this.setPeso(entrada.nextFloat());
        System.out.println("EDAD:");
        this.setEdad(entrada.nextInt());
        entrada.nextLine();//esto es como un fflush
        entrada.close();
    }
       public String imprime(){
           return "Nombre: "+this.getNombre()+"\n"+
                   "Raza: "+this.getRaza()+"\n"+
                   "Peso: "+this.getPeso()+"\n"+
                   "Edad: "+this.getEdad()+"\n"+
                   "Alimento: "+this.getAlimento()+"\n";
          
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

    /**
     * @return the raza
     */
    public String getRaza() {
        return raza;
    }

    /**
     * @param raza the raza to set
     */
    public void setRaza(String raza) {
        this.raza = raza;
    }

    /**
     * @return the peso
     */
    public float getPeso() {
        return peso;
    }

    /**
     * @param peso the peso to set
     */
    public void setPeso(float peso) {
        this.peso = peso;
    }

    /**
     * @return the alimento
     */
    public String getAlimento() {
        return alimento;
    }

    /**
     * @param alimento the alimento to set
     */
    public void setAlimento(String alimento) {
        this.alimento = alimento;
    }
      
}
