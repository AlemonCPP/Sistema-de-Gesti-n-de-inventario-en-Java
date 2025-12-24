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
public class RecordGame {
    private Persona objPersona;
    private String nickname;
    private int numPartida;
    private int puntos;
    private String nivel;
    private int puntosA;//puntos totales de la partida
    private static int puntosTotal=0;
    private static String JUEGO="Juego del Ahorcado";

    public RecordGame() {
    }

    public RecordGame(Persona objPersona, String nickname, int numPartida, int puntos, String nivel) {
        this.objPersona = objPersona;
        this.nickname = nickname;
        this.numPartida = numPartida;
        this.puntos = puntos;
        this.nivel = nivel;
       
    }
    
    public String resultados(){
        return  "---------------\n" +
                "nickname: " + getNickname() + "\n" +
                "num de partida : " + getNumPartida() + "\n" +
                "puntos: " + getPuntos() + "\n"+
                "dificultad : " + getNivel() + "\n" +
                "puntos obtuvidos : " + getPuntosA();

                }
    public String jugar(String mensaje){
        return getObjPersona().getNombre() + " "+ getObjPersona().getApellidos() + "\nNickname: "+ getNickname();
    }
    public String jugar(){
        setPuntosTotal(this.getPuntos()+ getPuntosTotal());
        this.setPuntosA(this.getPuntos());
        return "\n partida: "+this.getNumPartida()+"\n" + "puntos: "+ this.getPuntos() + "\n Nivel: " + this.getNivel();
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
     * @return the nickname
     */
    public String getNickname() {
        return nickname;
    }

    /**
     * @param nickname the nickname to set
     */
    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    /**
     * @return the numPartida
     */
    public int getNumPartida() {
        return numPartida;
    }

    /**
     * @param numPartida the numPartida to set
     */
    public void setNumPartida(int numPartida) {
        this.numPartida = numPartida;
    }

    /**
     * @return the puntos
     */
    public int getPuntos() {
        return puntos;
    }

    /**
     * @param puntos the puntos to set
     */
    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }

    /**
     * @return the nivel
     */
    public String getNivel() {
        return nivel;
    }

    /**
     * @param nivel the nivel to set
     */
    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    /**
     * @return the puntosA
     */
    public int getPuntosA() {
        return puntosA;
    }

    /**
     * @param puntosA the puntosA to set
     */
    public void setPuntosA(int puntosA) {
        this.puntosA += puntosA;
    }

    /**
     * @return the puntosTotal
     */
    public static int getPuntosTotal() {
        return puntosTotal;
    }

    /**
     * @param aPuntosTotal the puntosTotal to set
     */
    public static void setPuntosTotal(int aPuntosTotal) {
        puntosTotal += aPuntosTotal;
    }

    /**
     * @return the JUEGO
     */
    public static String getJUEGO() {
        return JUEGO;
    }

    /**
     * @param aJUEGO the JUEGO to set
     */
    public static void setJUEGO(String aJUEGO) {
        JUEGO = aJUEGO;
    }
}
