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

public class editar {
    public static void main (String[] args){
        conexion con = new conexion();
        Connection cn;
        Statement st;

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(ClassNotFoundException ex){
            Logger.getLogger(editar.class.getName()).log(Level.SEVERE, null, ex);    
        }

        try{
            cn = con.getConection();
            st = cn.createStatement();

            // Registro a editar
            int id_devolucion = 4; 
            int nueva_cantidad = 2;
            String nuevo_motivo = "Producto Erroneo";
            String nueva_fecha = "2022-06-08";

            String sql = "UPDATE devolucion SET cantidad_devuelta="+nueva_cantidad+
                         ", motivo='"+nuevo_motivo+
                         "', fecha='"+nueva_fecha+
                         "' WHERE id_devolucion="+id_devolucion;

            int filas = st.executeUpdate(sql);

            if(filas > 0){
                System.out.println("✅ Registro actualizado correctamente.");
            }else{
                System.out.println("⚠ No se encontró el ID especificado.");
            }

        }catch (SQLException ex){
            Logger.getLogger(editar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
