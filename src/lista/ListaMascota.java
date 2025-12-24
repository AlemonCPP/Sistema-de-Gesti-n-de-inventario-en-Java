/*
 * Universidad Politécnica de San Luis Potosi
 * Programacion III Java
 * Programacion Orientada a Objetos
 */
package lista;

import java.util.ArrayList;
import proyecto1.Mascota;

/**
 *
 * @author Emiliano Lopez Aleman, 182883@upslp.edu.mx, 182883
 */
public class ListaMascota {
    private ArrayList <Mascota> listaMascota=new ArrayList<>();

    public ListaMascota() {
    }
           
     public void creaLista(Mascota perro){
        this.getListaMascota().add(perro);//agrego nodos a mi lista
    }

       public void imprimeLista(){
        for(int i=0;i<this.getListaMascota().size();i++){
            System.out.println(this.getListaMascota().get(i).imprime()+" ");//imprime el ticket de cada nodo
        }
        
    }
       
       
    public void eliminaLista(){
        this.getListaMascota().clear();//se hecha toda la lista
        
    }
  
  
    /**
     * @return the listaMascota
     */
    public ArrayList <Mascota> getListaMascota() {
        return listaMascota;
    }

    /**
     * @param listaMascota the listaMascota to set
     */
    public void setListaMascota(ArrayList <Mascota> listaMascota) {
        this.listaMascota = listaMascota;
    }
}
