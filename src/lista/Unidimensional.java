/*
 * Universidad Politécnica de San Luis Potosi
 * Programacion III Java
 * Programacion Orientada a Objetos
 */
package lista;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;
/**
 *
 * @author Emiliano Lopez Aleman, 182883@upslp.edu.mx, 182883
 */
public class Unidimensional {
    private ArrayList arrayl =new ArrayList<>();
    private final Scanner entra= new Scanner(System.in);
    private Object obj;
    private int sigue=1;
    
    public void insertaDato(){
        getArrayl().add("Emiliano Lopez");
        getArrayl().add(182883);
        getArrayl().add(6.7f);
        getArrayl().add(6.7f);
        getArrayl().add('m');
        getArrayl().add(2,9);//Inserta en la posicion dada
    }
    
    public void insertaDato(String mensaje){
        System.out.println(mensaje);
        do{
            System.out.println("objeto: ");
            setObj(entra.nextLine());
            getArrayl().add(getObj());
            System.out.println("1 para insertar otro objeto: ");
            sigue=entra.nextInt();
            entra.nextLine();
        }while(sigue==1);
    }
    
    public void imprimeForEach(){
        getArrayl().forEach((a)->{
            //for(Object a: arrayl)
            System.out.print(a+"\t");
        });
    }
    public void imprimeIterator(){
        Iterator obj1=getArrayl().iterator();
        while(obj1.hasNext()){
            System.out.print(obj1.next()+"\t");
        }
    }
    public void imprimeGet(){
        for(int i=0; i<getArrayl().size();i++){
            System.out.print(getArrayl().get(i)+"\t");
        }
    }

    /**
     * @return the arrayl
     */
    public ArrayList getArrayl() {
        return arrayl;
    }

    /**
     * @param arrayl the arrayl to set
     */
    public void setArrayl(ArrayList arrayl) {
        this.arrayl = arrayl;
    }

    /**
     * @return the obj
     */
    public Object getObj() {
        return obj;
    }

    /**
     * @param obj the obj to set
     */
    public void setObj(Object obj) {
        this.obj = obj;
    }
    
}
