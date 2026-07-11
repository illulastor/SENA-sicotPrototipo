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
public class clsInstructor {

    private String docIns;
    private String tipDocIns;
    private String nomIns;
    private String aplIns;
    private String telIns;
    private String corIns;
    private String tipIns;
    private String espIns;
    private LocalDate fecIns;
    public ResultSet datIns;

    clsConexion objConexion = new clsConexion();

    public String getDocIns() {
        return docIns;
    }

    public void setDocIns(String docIns) {
        this.docIns = docIns;
    }

    public String getTipDocIns() {
        return tipDocIns;
    }

    public void setTipDocIns(String tipDocIns) {
        this.tipDocIns = tipDocIns;
    }

    public String getNomIns() {
        return nomIns;
    }

    public void setNomIns(String nomIns) {
        this.nomIns = nomIns;
    }

    public String getAplIns() {
        return aplIns;
    }

    public void setAplIns(String aplIns) {
        this.aplIns = aplIns;
    }

    public String getTelIns() {
        return telIns;
    }

    public void setTelIns(String telIns) {
        this.telIns = telIns;
    }

    public String getCorIns() {
        return corIns;
    }

    public void setCorIns(String corIns) {
        this.corIns = corIns;
    }

    public String getTipIns() {
        return tipIns;
    }

    public void setTipIns(String tipIns) {
        this.tipIns = tipIns;
    }

    public String getEspIns() {
        return espIns;
    }

    public void setEspIns(String espIns) {
        this.espIns = espIns;
    }

    public LocalDate getFecIns() {
        return fecIns;
    }

    public void setFecIns(LocalDate fecIns) {
        this.fecIns = fecIns;
    }

    public clsConexion getObjConexion() {
        return objConexion;
    }

    public void setObjConexion(clsConexion objConexion) {
        this.objConexion = objConexion;
    }

    public boolean gua() {//Guardar informacion
        try {
            objConexion.conexion();
            objConexion.sql = objConexion.con.prepareStatement("insert into instructor values(?,?,?,?,?,?,?,?,?)");
            objConexion.sql.setString(1, getTipDocIns());
            objConexion.sql.setString(2, getDocIns());
            objConexion.sql.setString(3, getTipIns());
            objConexion.sql.setString(4, getEspIns());
            objConexion.sql.setString(5, getNomIns());
            objConexion.sql.setString(6, getAplIns());
            objConexion.sql.setString(7, getTelIns());
            objConexion.sql.setString(8, getCorIns());
            objConexion.sql.setDate(9, java.sql.Date.valueOf(getFecIns()));
            objConexion.sql.executeUpdate();
            JOptionPane.showMessageDialog(null, "Informacion del instructor guardada con exito");
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar " + e);
            return false;
        }
    }

    public boolean act() {//Actualizar informacion
        try {
            objConexion.conexion();
            objConexion.sql = objConexion.con.prepareStatement("update instructor set tipIns=?,espIns=?,nomIns=?,aplIns=?,telIns=?,corIns=?,fecIns=? where tipDocIns=? and docIns=?");
            objConexion.sql.setString(1, getTipIns());
            objConexion.sql.setString(2, getEspIns());
            objConexion.sql.setString(3, getNomIns());
            objConexion.sql.setString(4, getAplIns());
            objConexion.sql.setString(5, getTelIns());
            objConexion.sql.setString(6, getCorIns());
            objConexion.sql.setDate(7, java.sql.Date.valueOf(getFecIns()));
            objConexion.sql.setString(8, getTipDocIns());
            objConexion.sql.setString(9, getDocIns());
            objConexion.sql.executeUpdate();
            JOptionPane.showMessageDialog(null, "Informacion del instructor actualizada con exito");
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar " + e);
            return false;
        }
    }

    public void bus() {//Buscar informacion
        try {
            objConexion.conexion();
            objConexion.sql = objConexion.con.prepareStatement("select * from instructor where tipDocIns=? and docIns=?");
            objConexion.sql.setString(1, getTipDocIns());
            objConexion.sql.setString(2, getDocIns());
            objConexion.sql.executeQuery();
            datIns = objConexion.sql.getResultSet();
            //JOptionPane.showMessageDialog(null, "Buscado");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al Buscar " + e);
        }

    }
//#ILLULASTOR
}
