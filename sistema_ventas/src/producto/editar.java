/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package producto;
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
            int codigo_producto = 3;
            String nuevo_nombre = "los cuates";
            String nueva_categoria = "bebida alcoholica";
            double nuevo_precio = 12.000;

            String sql = "UPDATE producto SET nombre='"+nuevo_nombre+
                         "', categoria='"+nueva_categoria+
                         "', precio="+nuevo_precio+
                         " WHERE codigo_producto="+codigo_producto;

            int filas = st.executeUpdate(sql);

            if(filas > 0){
                System.out.println("✅ Producto actualizado correctamente.");
            }else{
                System.out.println("⚠ No se encontró el producto con ese ID.");
            }

        }catch (SQLException ex){
            Logger.getLogger(editar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
