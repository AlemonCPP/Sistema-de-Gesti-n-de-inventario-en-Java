
package proyecto1;

/*
 * Universidad Politécnica de San Luis Potosi
 * Programacion III Java
 * Programacion Orientada a Objetos
 */
import java.util.Scanner;//la libreria
/**
 *
 * @author Emiliano Lopez Aleman, 182883@upslp.edu.mx, 182883
 */
public class Persona {//public es un modificador de acceso "cualquiera puede pasar" 
        //datos, atributos,variables de instancia, variable global de una clase caracterisiticas de una clase
    private String nombre;
    private int edad;
    private String apellidos;
    private float peso;
    private String direccion;
    private String carrera;
    private String lugar;
    private int horas;
    private String alimento;
    private String curp;
    private String sexo;
    private String colorOjos;
    private String colorPiel;
    private String colorCabello;
    private String tipoCabello;
    private float estatura;
    private String nacionalidad;
    private static String CLASE="CLASE PERSONA"; //una constante.las constantes pertenecen a la clase y no al objeto
    private static int cantidad=0;//no puedes construir con algo que es estatico
    private Scanner entrada = new Scanner (System.in);//para pode rotmar datos del trabajo
    //datos primitivos son los int,float,char[]
    //datos de objetos son POR EJEMPLO tu clase "persona", String tambien es una clase
    
    //tiene que haber la menos un constructor en el programa
    public Persona(){//constructor NULO
    }
//SOBRECARGA DE CONSTRUCTORES ESTA CLASE TIENE OTRAS 3 FORMAS DE CONSTRUIR OBJETOS
    public Persona(String nombre, int edad, String direccion) {
        this.nombre = nombre;
        this.edad = edad;
        this.direccion = direccion;
    }

    public Persona(String nombre, int edad, String apellidos, float peso, String direccion, String carrera, String lugar, int horas, String alimento, String curp, String sexo, String colorOjos, String colorPiel, String colorCabello, String tipoCabello, float estatura, String nacionalidad) {
        this.nombre = nombre;
        this.edad = edad;
        this.apellidos = apellidos;
        this.peso = peso;
        this.direccion = direccion;
        this.carrera = carrera;
        this.lugar = lugar;
        this.horas = horas;
        this.alimento = alimento;
        this.curp = curp;
        this.sexo = sexo;
        this.colorOjos = colorOjos;
        this.colorPiel = colorPiel;
        this.colorCabello = colorCabello;
        this.tipoCabello = tipoCabello;
        this.estatura = estatura;
        this.nacionalidad = nacionalidad;
    }
   
    public Persona(int edad, float peso) {
        this.edad = edad;
        this.peso = peso;
    }

    public Persona(String nombre,String apellidos) {
        this.nombre = nombre;
        this.apellidos=apellidos;
    }
     
    
    public String imprimeRegistro(){//metodo concreto (funcion)
        return "Nombre: "+ this.getNombre() + "\n" + 
               "Apellidos: " + this.getApellidos() + "\n" +
                "Edad: " + this.getEdad() + "\n" +
                "Direccion: " + this.getDireccion() + "\n" +
                "Peso: " + this.getPeso(); 
                
    }
    
    public String ejercitarse(int horas){
        return "se ejercita " + horas;
        
    }
    public String consumirAlimento(String alimento){
        return "disfruta comer " + alimento;
    
    }
    
    public String estudiar(String carrera){
        return "estudia la carrera de " + carrera;
        
    }
    public String trabajar(String lugar){
        return "Traabaja en " +lugar;
    }
     
    public void incializa(){
        System.out.println("CURP: ");//next
        this.setCurp(getEntrada().nextLine());//entra todo la cadena 
        System.out.println("NOMBRE: ");
        this.setNombre(getEntrada().nextLine());
        System.out.println("APELLIDOS: ");
        this.setApellidos(getEntrada().nextLine());
        getEntrada().nextLine();//esto es como un fflush
        getEntrada().close();
    }
        
    /**
     * @return the nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return the edad
     */
    public int getEdad() {
        return edad;
    }

    /**
     * @param edad the edad to set
     */
    public void setEdad(int edad) {
        this.edad = edad;
    }

    /**
     * @return the apellidos
     */
    public String getApellidos() {
        return apellidos;
    }

    /**
     * @param apellidos the apellidos to set
     */
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    /**
     * @return the peso
     */
    public float getPeso() {
        return peso;
    }

    /**
     * @param peso the peso to set
     */
    public void setPeso(float peso) {
        this.peso = peso;
    }

    /**
     * @return the direccion
     */
    public String getDireccion() {
        return direccion;
    }

    /**
     * @param direccion the direccion to set
     */
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    /**
     * @return the carrera
     */
    public String getCarrera() {
        return carrera;
    }

    /**
     * @param carrera the carrera to set
     */
    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    /**
     * @return the lugar
     */
    public String getLugar() {
        return lugar;
    }

    /**
     * @param lugar the lugar to set
     */
    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    /**
     * @return the horas
     */
    public int getHoras() {
        return horas;
    }

    /**
     * @param horas the horas to set
     */
    public void setHoras(int horas) {
        this.horas = horas;
    }

    /**
     * @return the alimento
     */
    public String getAlimento() {
        return alimento;
    }

    /**
     * @param alimento the alimento to set
     */
    public void setAlimento(String alimento) {
        this.alimento = alimento;
    }

    /**
     * @return the curp
     */
    public String getCurp() {
        return curp;
    }

    /**
     * @param curp the curp to set
     */
    public void setCurp(String curp) {
        this.curp = curp;
    }

    /**
     * @return the CLASE
     */
    public static String getCLASE() {
        return CLASE;
    }

    /**
     * @param aCLASE the CLASE to set
     */
    public static void setCLASE(String aCLASE) {
        CLASE = aCLASE;
    }

    /**
     * @return the cantidad
     */
    public static int getCantidad() {
        return cantidad;
    }

    /**
     * @param aCantidad the cantidad to set
     */
    public static void setCantidad(int aCantidad) {
        cantidad = aCantidad;
    }

    /**
     * @return the sexo
     */
    public String getSexo() {
        return sexo;
    }

    /**
     * @param sexo the sexo to set
     */
    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    /**
     * @return the colorOjos
     */
    public String getColorOjos() {
        return colorOjos;
    }

    /**
     * @param colorOjos the colorOjos to set
     */
    public void setColorOjos(String colorOjos) {
        this.colorOjos = colorOjos;
    }

    /**
     * @return the colorPiel
     */
    public String getColorPiel() {
        return colorPiel;
    }

    /**
     * @param colorPiel the colorPiel to set
     */
    public void setColorPiel(String colorPiel) {
        this.colorPiel = colorPiel;
    }

    /**
     * @return the colorCabello
     */
    public String getColorCabello() {
        return colorCabello;
    }

    /**
     * @param colorCabello the colorCabello to set
     */
    public void setColorCabello(String colorCabello) {
        this.colorCabello = colorCabello;
    }

    /**
     * @return the tipoCabello
     */
    public String getTipoCabello() {
        return tipoCabello;
    }

    /**
     * @param tipoCabello the tipoCabello to set
     */
    public void setTipoCabello(String tipoCabello) {
        this.tipoCabello = tipoCabello;
    }

    /**
     * @return the estatura
     */
    public float getEstatura() {
        return estatura;
    }

    /**
     * @param estatura the estatura to set
     */
    public void setEstatura(float estatura) {
        this.estatura = estatura;
    }

    /**
     * @return the nacionalidad
     */
    public String getNacionalidad() {
        return nacionalidad;
    }

    /**
     * @param nacionalidad the nacionalidad to set
     */
    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    /**
     * @return the entrada
     */
    public Scanner getEntrada() {
        return entrada;
    }

    /**
     * @param entrada the entrada to set
     */
    public void setEntrada(Scanner entrada) {
        this.entrada = entrada;
    }
    
}
//el metodo constructor carece de tipo, no como el metodo concreto EJEMPLO int metodo()
//el metodo constructor crea los objetos 
