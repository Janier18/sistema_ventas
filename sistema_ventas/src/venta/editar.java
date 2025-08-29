/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package venta;
import conexion.conexion;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class editar {
    public static void main(String[] args) {
        conexion con = new conexion();
        Connection cn;
        Statement st;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(editar.class.getName()).log(Level.SEVERE, null, ex);
        }

        try {
            cn = con.getConection();
            st = cn.createStatement();

            int id_venta = 2; // 👈 ID de la venta a editar
            int nuevaCantidad = 2;
            double nuevoValor = 8.000;

            String sql = "UPDATE venta SET cantidad = " + nuevaCantidad + 
                         ", valor_total = " + nuevoValor + 
                         " WHERE id_venta = " + id_venta;

            int filas = st.executeUpdate(sql);

            if (filas > 0) {
                System.out.println("✅ Venta actualizada correctamente.");
            } else {
                System.out.println("⚠ No se encontró la venta con ese ID.");
            }

        } catch (SQLException ex) {
            Logger.getLogger(editar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
