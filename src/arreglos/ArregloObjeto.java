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
public class ArregloObjeto {
      //private Object[][] objetos=new Object[2][5];
          private Object[][];
    public ArregloObjeto(Object [][] objetos){
        this.objetos=objetos;
    }
    public void modificaObjetos(){
        Integer i=(Integer)objetos[0][1];
        int b =5;
        int n=(int)objetos[1][1];
        
        objetos[0][1]=1+b;
        objetos[1][1]=n+9;
        
    }
    
    public void imprimeObjetos(){
        for(Object []n: objetos){
          //  for(Object x:)
        }
    }
}
