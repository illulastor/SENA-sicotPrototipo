/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import controlador.clsConexion;
import java.awt.HeadlessException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import javax.swing.JOptionPane;

/**
 *
 * @author spinz
 */
public class clsEmpleador {

    private String tipDocEmp;
    private String docEmp;
    private String nomEmp;
    private String aplEmp;
    private String nitEmp;
    private String nomEmpEmp;
    private String ciuEmp;
    private String dirEmp;
    private String telEmp;
    private String corEmp;
    private LocalDate fecApr;
    public ResultSet datEmp;

    clsConexion objConexion = new clsConexion();

    public String getTipDocEmp() {
        return tipDocEmp;
    }

    public void setTipDocEmp(String tipDocEmp) {
        this.tipDocEmp = tipDocEmp;
    }

    public String getDocEmp() {
        return docEmp;
    }

    public void setDocEmp(String docEmp) {
        this.docEmp = docEmp;
    }

    public String getNomEmp() {
        return nomEmp;
    }

    public void setNomEmp(String nomEmp) {
        this.nomEmp = nomEmp;
    }

    public String getAplEmp() {
        return aplEmp;
    }

    public void setAplEmp(String aplEmp) {
        this.aplEmp = aplEmp;
    }

    public String getNitEmp() {
        return nitEmp;
    }

    public void setNitEmp(String nitEmp) {
        this.nitEmp = nitEmp;
    }

    public String getNomEmpEmp() {
        return nomEmpEmp;
    }

    public void setNomEmpEmp(String nomEmpEmp) {
        this.nomEmpEmp = nomEmpEmp;
    }

    public String getCiuEmp() {
        return ciuEmp;
    }

    public void setCiuEmp(String ciuEmp) {
        this.ciuEmp = ciuEmp;
    }

    public String getDirEmp() {
        return dirEmp;
    }

    public void setDirEmp(String dirEmp) {
        this.dirEmp = dirEmp;
    }

    public String getTelEmp() {
        return telEmp;
    }

    public void setTelEmp(String telEmp) {
        this.telEmp = telEmp;
    }

    public String getCorEmp() {
        return corEmp;
    }

    public void setCorEmp(String corEmp) {
        this.corEmp = corEmp;
    }

    public LocalDate getFecApr() {
        return fecApr;
    }

    public void setFecApr(LocalDate fecApr) {
        this.fecApr = fecApr;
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
            objConexion.sql = objConexion.con.prepareStatement("insert into empleador values(?,?,?,?,?,?,?,?,?,?,?)");
            objConexion.sql.setString(1, getTipDocEmp());
            objConexion.sql.setString(2, getDocEmp());
            objConexion.sql.setString(3, getNomEmp());
            objConexion.sql.setString(4, getAplEmp());
            objConexion.sql.setString(5, getNitEmp());
            objConexion.sql.setString(6, getNomEmpEmp());
            objConexion.sql.setString(7, getCiuEmp());
            objConexion.sql.setString(8, getDirEmp());
            objConexion.sql.setString(9, getTelEmp());
            objConexion.sql.setString(10, getCorEmp());
            objConexion.sql.setDate(11, java.sql.Date.valueOf(getFecApr()));
            objConexion.sql.executeUpdate();
            JOptionPane.showMessageDialog(null, "Informacion del empleador guardada con exito");
            return true;
        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar " + e);
            return false;
        }

    }

    public boolean act() {//Actualizar informacion
        try {
            objConexion.conexion();
            objConexion.sql = objConexion.con.prepareStatement("update empleador set nomEmp=?,aplEmp=?,nitEmp=?,nomEmpEmp=?,ciuEmp=?,dirEmp=?,telEmp=?,corEmp=?,fecApr=? where tipDocEmp=? and docEmp=?");
            objConexion.sql.setString(1, getNomEmp());
            objConexion.sql.setString(2, getAplEmp());
            objConexion.sql.setString(3, getNitEmp());
            objConexion.sql.setString(4, getNomEmpEmp());
            objConexion.sql.setString(5, getCiuEmp());
            objConexion.sql.setString(6, getDirEmp());
            objConexion.sql.setString(7, getTelEmp());
            objConexion.sql.setString(8, getCorEmp());
            objConexion.sql.setDate(9, java.sql.Date.valueOf(getFecApr()));
            objConexion.sql.setString(10, getTipDocEmp());
            objConexion.sql.setString(11, getDocEmp());
            objConexion.sql.executeUpdate();
            JOptionPane.showMessageDialog(null, "Informacion del empleador actualizada con exito");
            return true;
        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar " + e);
            return false;
        }

    }

    public void bus() {//Buscar informacion
        try {
            objConexion.conexion();
            objConexion.sql = objConexion.con.prepareStatement("select * from empleador where tipDocEmp=? and docEmp=?");
            objConexion.sql.setString(1, getTipDocEmp());
            objConexion.sql.setString(2, getDocEmp());
            objConexion.sql.executeQuery();
            datEmp = objConexion.sql.getResultSet();
            //JOptionPane.showMessageDialog(null, "Buscado");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al Buscar " + e);
        }
    }
//#ILLULASTOR
}
