/*
 * Universidad Politécnica de San Luis Potosi
 * Programacion III Java
 * Programacion Orientada a Objetos
 */
package BaseDeDatos;

import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Font;
import com.lowagie.text.PageSize;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfWriter;
import java.awt.Color;
import java.awt.Desktop;
import java.awt.Graphics;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

/**
 *
 * @author Emiliano Lopez Aleman, 182883@upslp.edu.mx, 182883
 */
public class Reporte1 {
    private final ListaPersonaDB obj;
    private int i;

    public Reporte1(ListaPersonaDB obj, int i) {
        this.obj = obj;
        this.i = 0;
    }
    public void pdfPersona(String nombre){
        Document document = new Document();
        File path=new File("src/archivos/",nombre);
        try{
            PdfWriter writer = PdfWriter.getInstance(document,new FileOutputStream(path));
            document.open();
            PdfContentByte cb = writer.getDirectContent();
            Graphics g = cb.createGraphicsShapes(PageSize.LETTER.getWidth(),PageSize.LETTER.getHeight());
            
            ImageIcon logo = new ImageIcon (getClass().getResource("/img/animado.gif"));
            g.drawImage(logo.getImage(),30,0,50,90,null);
            
            Font font6 = new Font("Tahoma", Font.BOLD + Font.ITALIC, 10);
            g.setFont(font6);
            g.setColor(Color.BLACK);
           g.drawString("Universidad Politécnica de San Luis Potosí Programacion III",230,10);
           
           Font font1= new Font("Tahoma",Font.BOLD+ Font.ITALIC,35);
           g.setFont(font1);
           g.setColor(Color.RED);
           g.drawString("Lenguaje Java POO",130,60);
           
           ImageIcon imgl = new ImageIcon(getClass().getResource("/img/pilares.png"));
           g.drawImage(imgl.getImage(), 50,100,500,300,null);
           
           Font fontfinal= new Font("Tahome", Font.BOLD+Font.ITALIC,10);
           g.setFont(fontfinal);
           g.setColor(Color.BLACK);
           g.drawString("Guadalupe Ledesma Ramos guadalupe.ledesma@upslp.edu.mx", 150, 750);
           
           do{
               document.newPage();
               
               ImageIcon logo2= new ImageIcon(getClass().getResource("/img/animado.gif"));
               g.drawImage(logo2.getImage(), 30, 0, 50, 90, null);
               
               Font font7=  new Font("Tahoma",Font.BOLD+Font.ITALIC,10);
               g.setFont(font7);
               g.setColor(Color.BLACK);
               g.drawString("Universidad Politecnica de San Luis Potosí Programacion III",230,10);
               
              Font font8=  new Font("Tahoma",Font.BOLD+Font.ITALIC,35);
              g.setFont(font8);
               g.setColor(Color.RED);
               g.drawString("Lenguaje Java POO",130,60);
               
               Font font4=  new Font("Tahoma",Font.BOLD+Font.ITALIC,20);
               g.setFont(font4);
               g.setColor(Color.GREEN);
               g.drawString("Entidad Persona Consulta Genral", 100, 100);
               
               Font font3=  new Font("Tahoma",Font.BOLD+Font.ITALIC,15);
                  g.setFont(font3);
               g.setColor(Color.black);
               int y=140;
               int x=100;
               int cont=0;
               while(1<obj.getLista().size()&&cont<7){
                   g.drawString("curp: "+obj.getLista().get(i).get(0).toString(),x,y);
                   y +=20;
                   g.drawString("nombre: "+obj.getLista().get(i).get(1).toString(),x,y);
                   y +=20;
                   g.drawString("Apellidos:"+obj.getLista().get(i).get(2).toString(),x,y);
                   y +=50;
                   i++;
                   cont++;
                    
                    
               }
             Font fontfinal2= new Font("Tahoma",Font.BOLD,Font.ITALIC,10);
             g.setFont(fontfinal2);
             g.setColor(Color.BLACK);
             g.drawString("Emiliano Lopez Aleman 182883@upslp.edu.mx", 150, 750);
           }while(1<obj.getLista().size());
           
           
        }catch(DocumentException | FileNotFoundException ex){
            System.err.println(ex.getMessage());
        }
        document.close();
        
        JOptionPane.showMessageDialog(null, "se creo el archivo en el paquete de reportes");
        try{
            Desktop.getDesktop().open(path);
        }catch(IOException ex){
            
        }
    }
    
    
    
    
}
