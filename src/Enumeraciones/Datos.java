/*
 * Universidad Politécnica de San Luis Potosi
 * Programacion III Java
 * Programacion Orientada a Objetos
 */
package Enumeraciones;
import java.util.EnumSet;
/**
 *
 * @author Emiliano Lopez Aleman, 182883@upslp.edu.mx, 182883
 */
public class Datos {

    public Datos() {
    }
    
    public void imprimirTodos(){
        System.out.println("Imprime Todos");
         float prepromedio;
         for(Alumno alu: Alumno.values()){
             prepromedio=(alu.getCal1()+alu.getCal2()+alu.getCal3())/3;
             System.out.println(alu.getNombre()+"\t"+alu.getCarrera()+"\t"+alu.getMatricula()+"\t"+alu.getCal1()+"\t"+alu.getCal2()+"\t"+alu.getCal3()+"\t"+prepromedio+"\n");
         }
    }
    public void imprimirRegistro(Alumno alu){
        System.out.println("Imprime por constante");
        float prepromedio;
       prepromedio=(alu.getCal1()+alu.getCal2()+alu.getCal3())/3;
        System.out.println(alu.getNombre()+"\t"+alu.getCarrera()+"\t"+alu.getMatricula()+"\t"+alu.getCal1()+"\t"+alu.getCal2()+"\t"+alu.getCal3()+"\t"+prepromedio+"\n");

        
    }
    public void imprimirRegistro(float promedio){
        System.out.println("busqueda por promedio");
        float prepromedio;
        for(Alumno alu: Alumno.values()){
           prepromedio=(alu.getCal1()+alu.getCal2()+alu.getCal3())/3;
            if(prepromedio==promedio){
              System.out.println(alu.getNombre()+"\t"+alu.getCarrera()+"\t"+alu.getMatricula()+"\t"+alu.getCal1()+"\t"+alu.getCal2()+"\t"+alu.getCal3()+"\t"+prepromedio+"\n");
            }
        }
    }
      public void imprimirRegistro(int matricula){
        System.out.println("busqueda por Matricula");
       float prepromedio;
        for(Alumno alu: Alumno.values()){
          
            if(alu.getMatricula()==matricula){
                prepromedio=(alu.getCal1()+alu.getCal2()+alu.getCal3())/3;
              System.out.println(alu.getNombre()+"\t"+alu.getCarrera()+"\t"+alu.getMatricula()+"\t"+alu.getCal1()+"\t"+alu.getCal2()+"\t"+alu.getCal3()+"\t"+prepromedio+"\n");
            }
        }
    }
      public void buscarNombre(String nombre){
          System.out.println("buscar por nombre");
           for(Registro reg: Registro.values()){
             if(reg.getNombre().equals(nombre)){
                 System.out.println(reg.getNombre()+"\t"+reg.getUbicacion()+"\t"+reg.getNumH()+"\t"+reg.getNumR()+"\t"+reg.getCosto()+"\n");
             }
            
         }
      }
      
      public void imprimirHoteles(){
           System.out.println("Imprimir Todos");
           for(Registro reg: Registro.values()){
            
                 System.out.println(reg.getNombre()+"\t"+reg.getUbicacion()+"\t"+reg.getNumH()+"\t"+reg.getNumR()+"\t"+reg.getCosto()+"\n");
         }
      }
      
      public void modificarCosto(Registro reg,int costo){
          reg.setCosto(costo);
           System.out.println(reg.getNombre()+"\t"+reg.getUbicacion()+"\t"+reg.getNumH()+"\t"+reg.getNumR()+"\t"+reg.getCosto()+"\n");
      }
}
