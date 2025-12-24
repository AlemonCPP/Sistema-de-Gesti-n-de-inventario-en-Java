/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lista;
import java.util.ArrayList;
import proyecto1.Producto;
/**
 *
 * @author hp
 */
public class ListadeListas {
    private ArrayList <ArrayList<Producto>> ListadeListas =  new ArrayList<>();
    private float subTotalLista=0;

    public ListadeListas() {
    }
   public void creaLista(ArrayList <Producto> listita){
       this.getListadeListas().add(listita);
   } 
   public void imprimeLista(){
       for(int i=0;i<this.getListadeListas().size();i++){
           for(int j=0;j<this.getListadeListas().size();j++){
               System.out.println(this.getListadeListas().get(i).get(j).imprimirTicket()+" ");
               subTotalLista+=this.getListadeListas().get(i).get(j).getSubtotal();
           }
           System.out.println("\n Total Lista ->"+subTotalLista+"\n");
           subTotalLista=0;
       }
       System.out.println(Producto.getTotal());
   }
   

    /**
     * @return the ListadeListas
     */
    public ArrayList <ArrayList<Producto>> getListadeListas() {
        return ListadeListas;
    }

    /**
     * @param ListadeListas the ListadeListas to set
     */
    public void setListadeListas(ArrayList <ArrayList<Producto>> ListadeListas) {
        this.ListadeListas = ListadeListas;
    }

    /**
     * @return the subTotalLista
     */
    public float getSubTotalLista() {
        return subTotalLista;
    }

    /**
     * @param subTotalLista the subTotalLista to set
     */
    public void setSubTotalLista(float subTotalLista) {
        this.subTotalLista = subTotalLista;
    }
}
