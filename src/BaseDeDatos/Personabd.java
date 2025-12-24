/*
 * Universidad Politécnica de San Luis Potosi
 * Programacion III Java
 * Programacion Orientada a Objetos
 */
package BaseDeDatos;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import proyecto1.Persona;

public final class Personabd {
    private final Connection con;
    private final Persona objPersona;

    public Personabd(Connection con, Persona objPersona) {
        this.con = con;
        this.objPersona = objPersona;
    }
    public void insertarSQL() throws SQLException {
    try{
        Statement sts = con.createStatement();
        String nuevoRegistro = "INSERT INTO persona "
            + "(curp, nombre, apellidos, sexo, edad, "
            + "colorOjos, colorPiel, colorCabello, "
            + "tipoCabello, estatura, peso, nacionalidad)"
            + " VALUES ('" + objPersona.getCurp() + "','"
            + objPersona.getNombre() + "','"
            + objPersona.getApellidos() + "','"
            + objPersona.getSexo() + "','"
            + objPersona.getEdad() + "','"
            + objPersona.getColorOjos() + "','"
            + objPersona.getColorPiel()
            + "','" + objPersona.getColorCabello() + "','"
            + objPersona.getTipoCabello() + "', '"
            + objPersona.getEstatura()
            + "','" + objPersona.getPeso() + "', '"
            + objPersona.getNacionalidad()
            + "')";
        sts.executeUpdate(nuevoRegistro);
    }catch(SQLException e){
        System.out.println("Error"+e);
    }
}

}