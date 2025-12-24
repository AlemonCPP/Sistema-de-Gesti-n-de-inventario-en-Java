/*
 * Universidad Politécnica de San Luis Potosi
 * Programacion III Java
 * Programacion Orientada a Objetos
 */
package lista;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;
import proyecto1.Persona;
/**
 *
 * @author Emiliano Lopez Aleman, 182883@upslp.edu.mx, 182883
 */
public class Bidimensional {
    private final Scanner entra=new Scanner(System.in);
    private Object dato;
    private String columna="si";
    private String fila="si";
    private int f=0;
    private final ArrayList <ArrayList<Object>> array2 = new ArrayList<>();
            
            public void bidiArrayList(){
                System.out.println("\n\n Introduce datos por lista, 'no' para terminar");
                while(fila.equals("si")){
                    array2.add(new ArrayList<>());
                    System.out.println("Registro Lista"+f);
                    while(columna.equals("si")){
                        System.out.println("Dato: ");
                        dato=entra.next();
                        array2.get(f).add(dato);
                        System.out.println("Agregar nodo: ");
                        columna=entra.next();
                        
                    }
                    System.out.println("Agregar Lista");
                    fila=entra.next();
                    columna="si";
                    f++;
                }
            }
            
            public void bidiArrayList(Persona objP,int valor,String mensaje){
                array2.add(new ArrayList<>());//agrego nueva lista
                array2.get(f).add(objP);//posicion 0
                array2.get(f).add(valor);
                array2.get(f).add(mensaje);
                f++;
                
            }
            
            public void imprimeClase(int fila){
                Persona obj=(Persona)array2.get(fila).get(0);//posicion de fila por donde entra el obj de persona
                //casteo int valor=(int)array2.get(fila).get(1);
                System.out.println(obj.getApellidos()+ " ");
            }
            
            
            public void imprimeGet(){
                for(int i=0;i<array2.size();i++){//el tamaño de toda la lista Filas
                    for(int j=0;j<array2.get(i).size();j++){
                        System.out.println(array2.get(i).get(j)+" ");
                        
                    }
                    System.out.println();
                }
            }
            void imprimeIterator(){
                Iterator miIterator = array2.iterator();
                while(miIterator.hasNext()){
                    System.out.println(miIterator.next());
                }
            }
}
