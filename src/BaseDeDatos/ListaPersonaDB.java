/*
 * Universidad Politécnica de San Luis Potosi
 * Programacion III Java
 * Programacion Orientada a Objetos
 */
package BaseDeDatos;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Iterator;

/**
 *
 * @author Emiliano Lopez Aleman, 182883@upslp.edu.mx, 182883
 */
public class ListaPersonaDB {
    private Connection con;
    private ArrayList <ArrayList<Object>> Lista=new ArrayList<>();

    public ListaPersonaDB(Connection con) {
        this.con = con;
    }

    public final void creaLista(){
        int reg=0;
        try{
            Statement sts = this.con.createStatement();
            sts.execute("Select * from persona");
                ResultSet rs=sts.getResultSet();
                while(rs.next()){
                    getLista().add(new ArrayList<>());
                    getLista().get(reg).add(rs.getString("curp"));
                    getLista().get(reg).add(rs.getString("nombre"));
                    getLista().get(reg).add(rs.getString("apellidos"));
                    getLista().get(reg).add(rs.getString("sexo"));
                    getLista().get(reg).add(rs.getInt("edad"));
                    getLista().get(reg).add(rs.getString("colorOjos"));
                    getLista().get(reg).add(rs.getString("colorPiel"));
                    getLista().get(reg).add(rs.getString("colorCabello"));
                    getLista().get(reg).add(rs.getString("tipoCabello"));
                    getLista().get(reg).add(rs.getString("curp"));
                    getLista().get(reg).add(rs.getFloat("Estatura"));
                    getLista().get(reg).add(rs.getFloat("peso"));
                    getLista().get(reg).add(rs.getString("nacionalidad"));
                    
                
                }
        }catch(SQLException ex){
            System.out.println(ex.getNextException());
        }
    }
    
    public void imprimeIterator(){
        Iterator miIterator=getLista().iterator();
        while(miIterator.hasNext()){
            System.out.println(miIterator.next());
        }
    }
    
    /**
     * @return the con
     */
    public Connection getCon() {
        return con;
    }

    /**
     * @param con the con to set
     */
    public void setCon(Connection con) {
        this.con = con;
    }

    /**
     * @return the Lista
     */
    public ArrayList <ArrayList<Object>> getLista() {
        return Lista;
    }

    /**
     * @param Lista the Lista to set
     */
    public void setLista(ArrayList <ArrayList<Object>> Lista) {
        this.Lista = Lista;
    }
    
    
    
    
}
