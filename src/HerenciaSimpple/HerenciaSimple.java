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
public class HerenciaSimple {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Preferencial obj1=new Preferencial();
        obj1.recibe(3,3,"Los pitufos");
        obj1.recibo_compra();
        
        Normal obj2 = new Normal();
        obj2.recibe(3,3, "Los pitufos");
        obj2.recibo_compra();
        
        TarjetaPrepago obj3 = new TarjetaPrepago();
        obj3.recibe(3, 3, "los pitufos");
        obj3.recibo_compra();
        
    }
    
}
