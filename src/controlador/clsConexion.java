/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.HeadlessException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author spinz
 */
public class clsConexion {

    public PreparedStatement sql;
    public Connection con;

    public void conexion() {
        String db = "jdbc:mysql://localhost:3306/sicot";
        String Usuario = "root";
        String password = "1234";
        try {
            String controlador = "com.mysql.cj.jdbc.Driver";
            Class.forName(controlador);
            con = DriverManager.getConnection(db, Usuario, password);
            JOptionPane.showMessageDialog(null, "Exito al conectar la db");
        } catch (HeadlessException | ClassNotFoundException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al conectar la db");
        }
    }
}
