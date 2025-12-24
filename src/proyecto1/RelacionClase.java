/*
 * Universidad Politécnica de San Luis Potosi
 * Programacion III Java
 * Programacion Orientada a Objetos
 */
package proyecto1;

/**
 *
 * @author Emiliano Lopez Aleman, 182883@upslp.edu.mx, 182883
 */
public class RelacionClase {
    private Mascota objMascota;
    private Persona objPersona;
    private Producto objProducto;
    private RecordGame objRecordGame;
    
    
    
public RelacionClase(){

}

    public RelacionClase(Mascota objMascota, Persona objPersona, Producto objProducto, RecordGame objRecordGame) {
        this.objMascota = objMascota;
        this.objPersona = objPersona;
        this.objProducto = objProducto;
        this.objRecordGame = objRecordGame;
    }
public String comprar(){
   
    
    return objProducto.imprimirTicket();
}
public String tenerMascota(){
    
    return objPersona.getNombre() + " le gusta jugar con " + objMascota.getNombre();
}
public String jugar(){
    
    return objRecordGame.resultados();
}

    /**
     * @return the objMascota
     */
    public Mascota getObjMascota() {
        return objMascota;
    }

    /**
     * @param objMascota the objMascota to set
     */
    public void setObjMascota(Mascota objMascota) {
        this.objMascota = objMascota;
    }

    /**
     * @return the objPersona
     */
    public Persona getObjPersona() {
        return objPersona;
    }

    /**
     * @param objPersona the objPersona to set
     */
    public void setObjPersona(Persona objPersona) {
        this.objPersona = objPersona;
    }

    /**
     * @return the objProducto
     */
    public Producto getObjProducto() {
        return objProducto;
    }

    /**
     * @param objProducto the objProducto to set
     */
    public void setObjProducto(Producto objProducto) {
        this.objProducto = objProducto;
    }

    /**
     * @return the objRecordGame
     */
    public RecordGame getObjRecordGame() {
        return objRecordGame;
    }

    /**
     * @param objRecordGame the objRecordGame to set
     */
    public void setObjRecordGame(RecordGame objRecordGame) {
        this.objRecordGame = objRecordGame;
    }

}
