/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import controlador.clsConexion;
import java.awt.HeadlessException;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author spinz
 */
public class clsRegional {
////////////////////////////////////REGIONAL////////////////////////////////////

    private String codReg;
    private String nomReg;
    public ResultSet datReg;

    clsConexion objConexion = new clsConexion();

    public String getCodReg() {
        return codReg;
    }

    public void setCodReg(String codReg) {
        this.codReg = codReg;
    }

    public String getNomReg() {
        return nomReg;
    }

    public void setNomReg(String nomReg) {
        this.nomReg = nomReg;
    }

    public boolean gua() {//Guardar informacion
        try {
            objConexion.conexion();
            objConexion.sql = objConexion.con.prepareStatement("insert into regional values (?,?)");
            objConexion.sql.setString(1, getCodReg());
            objConexion.sql.setString(2, getNomReg());
            objConexion.sql.executeUpdate();
            JOptionPane.showMessageDialog(null, "Informacion de la regional guardada con exito");
            return true;
        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar " + e);
            return false;
        }
    }

    public boolean act() {//Actualizar informacion
        try {
            objConexion.conexion();
            objConexion.sql = objConexion.con.prepareStatement("update regional set nomReg=? where codReg=?");
            objConexion.sql.setString(1, getNomReg());
            objConexion.sql.setString(2, getCodReg());
            objConexion.sql.executeUpdate();
            JOptionPane.showMessageDialog(null, "Informacion de la regional actualizada con exito");
            return true;
        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar " + e);
            return false;
        }
    }

    public void bus() {//Buscar informacion
        try {
            objConexion.conexion();
            objConexion.sql = objConexion.con.prepareStatement("select * from regional where codReg=?");
            objConexion.sql.setString(1, getCodReg());
            objConexion.sql.executeQuery();
            datReg = objConexion.sql.getResultSet();
            //JOptionPane.showMessageDialog(null, "Buscado");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al Buscar " + e);
        }
    }
/////////////////////////////////////CENTRO/////////////////////////////////////

    private String codCen;
    private String cenReg;
    private String nomCen;
    private String dirCen;
    private String cenRegCod;
    public ResultSet datCen;
    public ResultSet datCenReg;
     public ResultSet datCenRegCod;

    public String getCenRegCod() {
        return cenRegCod;
    }

    public void setCenRegCod(String cenRegCod) {
        this.cenRegCod = cenRegCod;
    }

    public String getCodCen() {
        return codCen;
    }

    public void setCodCen(String codCen) {
        this.codCen = codCen;
    }

    public String getCenReg() {
        return cenReg;
    }

    public void setCenReg(String cenReg) {
        this.cenReg = cenReg;
    }

    public String getNomCen() {
        return nomCen;
    }

    public void setNomCen(String nomCen) {
        this.nomCen = nomCen;
    }

    public String getDirCen() {
        return dirCen;
    }

    public void setDirCen(String dirCen) {
        this.dirCen = dirCen;
    }

    public boolean guaCen() {//Guardar informacion
        try {
            objConexion.conexion();
            objConexion.sql = objConexion.con.prepareStatement("insert into centro values(?,?,?,?)");
            objConexion.sql.setString(1, getCodCen());
            objConexion.sql.setString(2, getCenRegCod());
            objConexion.sql.setString(3, getNomCen());
            objConexion.sql.setString(4, getDirCen());
            objConexion.sql.executeUpdate();
            JOptionPane.showMessageDialog(null, "Informacion del centro guardada con exito");
            return true;
        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar " + e);
            return false;
        }
    }

    public boolean actCen() {//Actualizar informacion
        try {
            objConexion.conexion();
            objConexion.sql = objConexion.con.prepareStatement("update centro set cenReg=?,nomCen=?,dirCen=? where codCen=?");
            objConexion.sql.setString(1, getCenRegCod());
            objConexion.sql.setString(2, getNomCen());
            objConexion.sql.setString(3, getDirCen());
            objConexion.sql.setString(4, getCodCen());
            objConexion.sql.executeUpdate();
            JOptionPane.showMessageDialog(null, "Informacion del centro actualizada con exito");
            return true;
        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar " + e);
            return false;
        }
    }

    public void busCen() {//Buscar informacion
        try {
            objConexion.conexion();
            objConexion.sql = objConexion.con.prepareStatement("select centro.codCen,regional.nomReg,centro.nomCen,centro.dirCen from centro,regional where codCen=? and cenReg=codReg");
            objConexion.sql.setString(1, getCodCen());
            objConexion.sql.executeQuery();
            datCen = objConexion.sql.getResultSet();
            //JOptionPane.showMessageDialog(null, "Buscado");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar el centro " + e);
        }
    }

    public void busCenReg() {//Buscar nombres de la regional
        try {
            objConexion.conexion();
            objConexion.sql = objConexion.con.prepareStatement("select nomReg from regional");
            objConexion.sql.executeQuery();
            datCenReg = objConexion.sql.getResultSet();
            //JOptionPane.showMessageDialog(null, "Buscado");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar los nombres de la regional " + e);
        }
    }
    
       public void busCenRegCod() {//Buscar codigo del nombre de la regional
        try {
            objConexion.conexion();
            objConexion.sql = objConexion.con.prepareStatement("select codReg from regional where nomReg=?");
            objConexion.sql.setString(1, getCenReg());
            objConexion.sql.executeQuery();
            datCenRegCod = objConexion.sql.getResultSet();
            //JOptionPane.showMessageDialog(null, "Buscado");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar los codigos de la regional " + e);
        }
    }
//#ILLULASTOR
}


