/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuario;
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
            int id_usuario = 1;
            String nuevo_nombre = "Andrés";
            String nuevos_apellidos = "Pérez Torres";
            String nuevo_email = "andres.perez@gmail.com";

            String sql = "UPDATE usuarios SET nombre='"+nuevo_nombre+
                         "', apellidos='"+nuevos_apellidos+
                         "', email='"+nuevo_email+
                         "' WHERE id_usuario="+id_usuario;

            int filas = st.executeUpdate(sql);

            if(filas > 0){
                System.out.println("✅ Usuario actualizado correctamente.");
            }else{
                System.out.println("⚠ No se encontró el usuario con ese ID.");
            }

        }catch (SQLException ex){
            Logger.getLogger(editar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
