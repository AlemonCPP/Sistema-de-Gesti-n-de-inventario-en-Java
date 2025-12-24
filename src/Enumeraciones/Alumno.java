/*
 * Universidad Politécnica de San Luis Potosi
 * Programacion III Java
 * Programacion Orientada a Objetos
 */
package Enumeraciones;

/**
 *
 * @author Emiliano Lopez Aleman, 182883@upslp.edu.mx, 182883
 */
public enum Alumno {
        ALUMNO1("Emiliano","ITI",182883,10,10,9),
        ALUMNO2("Aleman","ISTI",182890,5,5,9),
        ALUMNO3("Fatima","LAG",172388,10,10,10),
        ALUMNO4("Juan Pablo","ITMA",186066,8,7,9),
        ALUMNO5("Maria Fernanda","MERCA",178083,8,10,8);
       
    private String nombre;
    private String carrera;
    private int matricula;
    private int cal1,cal2,cal3;

    private Alumno(String nombre, String carrera, int matricula, int cal1, int cal2, int cal3) {
        this.nombre = nombre;
        this.carrera = carrera;
        this.matricula = matricula;
        this.cal1 = cal1;
        this.cal2 = cal2;
        this.cal3 = cal3;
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
     * @return the matricula
     */
    public int getMatricula() {
        return matricula;
    }

    /**
     * @param matricula the matricula to set
     */
    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    /**
     * @return the cal1
     */
    public int getCal1() {
        return cal1;
    }

    /**
     * @param cal1 the cal1 to set
     */
    public void setCal1(int cal1) {
        this.cal1 = cal1;
    }

    /**
     * @return the cal2
     */
    public int getCal2() {
        return cal2;
    }

    /**
     * @param cal2 the cal2 to set
     */
    public void setCal2(int cal2) {
        this.cal2 = cal2;
    }

    /**
     * @return the cal3
     */
    public int getCal3() {
        return cal3;
    }

    /**
     * @param cal3 the cal3 to set
     */
    public void setCal3(int cal3) {
        this.cal3 = cal3;
    }
    
}
