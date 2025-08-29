/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package compras;
import conexion.conexion;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class editar {
    public static void main (String[] args){
        conexion con = new conexion();
        Connection cn;
        Statement st;

        try{
            // Driver de MySQL actualizado
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(ClassNotFoundException ex){
            Logger.getLogger(editar.class.getName()).log(Level.SEVERE, null, ex);    
        }

        try{
            cn = con.getConection();
            st = cn.createStatement();

            // Variables de ejemplo
            int id_compra = 1;  // ID del registro que quieres modificar
            String nueva_fecha = "2020-12-28";  // nueva fecha en formato YYYY-MM-DD

            // Sentencia SQL para actualizar
            String sql = "UPDATE compras SET fecha_compra = '"+nueva_fecha+"' WHERE id_compras = "+id_compra;

            int filas = st.executeUpdate(sql);

            if (filas > 0) {
                System.out.println("✅ Registro actualizado correctamente.");
            } else {
                System.out.println("⚠ No se encontró un registro con ese ID.");
            }

        }catch (SQLException ex){
            Logger.getLogger(editar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }   
}
