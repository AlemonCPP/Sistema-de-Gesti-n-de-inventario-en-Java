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
public class CastObjeto {
    //private Object [][] objetos =new Object [2][5]; 
    private Object [][] objetos;
    public CastObjeto(Object [][]objetos) {
        this.objetos=objetos;
    }
    public void modificarObjetos(){
        String s= (String)objetos[0][0];//castea
     objetos[0][0]=s.toUpperCase();
     Integer i =(Integer)objetos[0][1];//castea
     objetos[0][1]=i+5;
     Float f =(Float)objetos[0][2];//castea
     objetos[0][2]=f+10.6f;
     Double d=(Double)objetos[0][3];//castea
     objetos[0][3]=d+3.0;
     Character c=(Character)objetos[0][4];//castea
     objetos[0][4]='O';
     
             
    }

    public void modificaPrimitivos(){
         String s= (String)objetos[1][0];//castea
     objetos[0][0]=s.toUpperCase();
     Integer i =(Integer)objetos[1][1];//castea
     objetos[0][1]=i+9;
     Float f =(Float)objetos[1][2];//castea
     objetos[0][2]=f+10.6f;
     Double d=(Double)objetos[1][3];//castea
     objetos[0][3]=d+3.0;
     Character c=(Character)objetos[1][4];//castea
     objetos[1][4]='M';
                }
    public void imprimeObjetos(){
        for(Object []n:objetos){
            for(Object x: n){
                System.out.println(x+" ");
            }
            System.out.println();
        }
    }
            
}
