/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import controlador.clsConexion;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import javax.swing.JOptionPane;

/**
 *
 * @author spinz
 */
public class clsAprendiz {

    private String DocApr;
    private String TipDocApr;
    private String NomApr;
    private String AplApr;
    private String TelApr;
    private String CorApr;
    private LocalDate FecApr;
    public ResultSet datApe;

    clsConexion objConexion = new clsConexion();

    public String getDocApr() {
        return DocApr;
    }

    public void setDocApr(String DocApr) {
        this.DocApr = DocApr;
    }

    public String getTipDocApr() {
        return TipDocApr;
    }

    public void setTipDocApr(String TipDocApr) {
        this.TipDocApr = TipDocApr;
    }

    public String getNomApr() {
        return NomApr;
    }

    public void setNomApr(String NomApr) {
        this.NomApr = NomApr;
    }

    public String getAplApr() {
        return AplApr;
    }

    public void setAplApr(String AplApr) {
        this.AplApr = AplApr;
    }

    public String getTelApr() {
        return TelApr;
    }

    public void setTelApr(String TelApr) {
        this.TelApr = TelApr;
    }

    public String getCorApr() {
        return CorApr;
    }

    public void setCorApr(String CorApr) {
        this.CorApr = CorApr;
    }

    public LocalDate getFecApr() {
        return FecApr;
    }

    public void setFecApr(LocalDate FecApr) {
        this.FecApr = FecApr;
    }

    public boolean gua() {//Guardar informacion
        try {
            objConexion.conexion();
            objConexion.sql = objConexion.con.prepareStatement("insert into aprendiz values(?,?,?,?,?,?,?)");
            objConexion.sql.setString(1, getTipDocApr());
            objConexion.sql.setString(2, getDocApr());
            objConexion.sql.setString(3, getNomApr());
            objConexion.sql.setString(4, getAplApr());
            objConexion.sql.setString(5, getTelApr());
            objConexion.sql.setString(6, getCorApr());
            objConexion.sql.setDate(7, java.sql.Date.valueOf(getFecApr()));
            objConexion.sql.executeUpdate();
            JOptionPane.showMessageDialog(null, "Informacion del aprendiz guardada con exito");
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar " + e);
            return false;
        }
    }

    public boolean act() {//Actualizar informacion
        try {
            objConexion.conexion();
            objConexion.sql = objConexion.con.prepareStatement("update aprendiz set nomApr=?,aplApr=?,telApr=?,corApr=?,fecApr=? where tipDocApr=? and docApr=?");
            objConexion.sql.setString(1, getNomApr());
            objConexion.sql.setString(2, getAplApr());
            objConexion.sql.setString(3, getTelApr());
            objConexion.sql.setString(4, getCorApr());
            objConexion.sql.setDate(5, java.sql.Date.valueOf(getFecApr()));
            objConexion.sql.setString(6, getTipDocApr());
            objConexion.sql.setString(7, getDocApr());
            objConexion.sql.executeUpdate();
            JOptionPane.showMessageDialog(null, "Informacion del aprendiz actualizada con exito");
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar " + e);
            return false;
        }
    }

    public void bus() {//Buscar informacion
        try {
            objConexion.conexion();
            objConexion.sql = objConexion.con.prepareStatement("select * from aprendiz where tipDocApr=? and docApr=?");
            objConexion.sql.setString(1, getTipDocApr());
            objConexion.sql.setString(2, getDocApr());
            objConexion.sql.executeQuery();
            datApe = objConexion.sql.getResultSet();
            //JOptionPane.showMessageDialog(null, "Buscado");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al Buscar " + e);
        }

    }
//#ILLULASTOR
}

