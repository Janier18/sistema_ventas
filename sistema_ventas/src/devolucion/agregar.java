/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package devolucion;
import conexion.conexion;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class agregar {
    public static void main (String[] args){
        conexion con = new conexion();
        Connection cn;
        Statement st;

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(ClassNotFoundException ex){
            Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, null, ex);    
        }

        try{
            cn = con.getConection();
            st = cn.createStatement();

            // Datos de ejemplo
            int cantidad_devuelta = 11;
            String motivo = "Producro Erroneo";
            String fecha = "2022-06-08"; // Formato YYYY-MM-DD

            String sql = "INSERT INTO devolucion (cantidad_devuelta, motivo, fecha) " +
                         "VALUES ("+cantidad_devuelta+", '"+motivo+"', '"+fecha+"')";

            st.executeUpdate(sql);

            System.out.println("✅ Devolución registrada con éxito.");

        }catch (SQLException ex){
            Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
