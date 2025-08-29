/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package compras;
import conexion.conexion;
import java.sql.Connection; 
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class agregar {
    public static void main (String[] args){
        conexion con = new conexion();
        Connection cn;
        Statement st;
        ResultSet rs;
        
        // Dato que sí existe en la tabla
        String fecha_compra = "2023-05-11"; // formato YYYY-MM-DD

        // Sentencia SQL para compras
        String sql = "INSERT INTO compras (fecha_compra) VALUES ('"+fecha_compra+"')";

        try{
            Class.forName("com.mysql.cj.jdbc.Driver"); // usa el driver nuevo
        }catch(ClassNotFoundException ex){
            Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, null, ex);    
        }
        
        try{
            cn = con.getConection();
            st = cn.createStatement();

            // Insertar datos
            st.executeUpdate(sql);

            // Consultar para ver lo que hay en compras
            rs = st.executeQuery("SELECT * FROM compras");
            
            while (rs.next()){
                System.out.println(rs.getInt("id_compras")+" : "+rs.getDate("fecha_compra"));
            }

        }catch (SQLException ex){
            Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }   
}
