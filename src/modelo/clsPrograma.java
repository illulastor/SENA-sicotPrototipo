/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import controlador.clsConexion;
import java.awt.HeadlessException;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import javax.swing.JOptionPane;

/**
 *
 * @author spinz
 */
public class clsPrograma {
////////////////////////////////////PROGRAMA////////////////////////////////////

    private String codPro;
    private String nomPro;
    private String nivPro;
    private Integer durPro;
    private String redPro;
    public ResultSet datPro;

    clsConexion objConexion = new clsConexion();

    public String getFicRegCen() {
        return ficRegCen;
    }

    public void setFicRegCen(String ficRegCen) {
        this.ficRegCen = ficRegCen;
    }

    public String getFs1() {
        return fs1;
    }

    public void setFs1(String fs1) {
        this.fs1 = fs1;
    }

    public String getCodPro() {
        return codPro;
    }

    public void setCodPro(String codPro) {
        this.codPro = codPro;
    }

    public String getNomPro() {
        return nomPro;
    }

    public void setNomPro(String nomPro) {
        this.nomPro = nomPro;
    }

    public String getNivPro() {
        return nivPro;
    }

    public void setNivPro(String nivPro) {
        this.nivPro = nivPro;
    }

    public Integer getDurPro() {
        return durPro;
    }

    public void setDurPro(Integer durPro) {
        this.durPro = durPro;
    }

    public String getRedPro() {
        return redPro;
    }

    public void setRedPro(String redPro) {
        this.redPro = redPro;
    }

    public boolean gua() {//Guardar informacion
        try {
            objConexion.conexion();
            objConexion.sql = objConexion.con.prepareStatement("insert into programa values(?,?,?,?,?)");
            objConexion.sql.setString(1, getCodPro());
            objConexion.sql.setString(2, getNomPro());
            objConexion.sql.setString(3, getNivPro());
            objConexion.sql.setInt(4, getDurPro());
            objConexion.sql.setString(5, getRedPro());
            objConexion.sql.executeUpdate();
            JOptionPane.showMessageDialog(null, "Informacion del programa guardada con exito");
            return true;
        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar " + e);
            return false;
        }
    }

    public boolean act() {//Actualizar informacion
        try {
            objConexion.conexion();
            objConexion.sql = objConexion.con.prepareStatement("update programa set nomReg=? where codPro=?");
            objConexion.sql.setString(1, getNomPro());
            objConexion.sql.setString(2, getNivPro());
            objConexion.sql.setInt(3, getDurPro());
            objConexion.sql.setString(4, getRedPro());
            objConexion.sql.setString(5, getCodPro());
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
            objConexion.sql = objConexion.con.prepareStatement("select * from programa where codPro=?");
            objConexion.sql.setString(1, getCodPro());
            objConexion.sql.executeQuery();
            datPro = objConexion.sql.getResultSet();
            //JOptionPane.showMessageDialog(null, "Buscado");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al Buscar " + e);
        }
    }
//////////////////////////////////////FICHA//////////////////////////////////////

    private String codFic;
    private String ficPro;
    private String ficCen;
    private Date fecIniFic;
    private Date fecFinFic;
    private String estFic;
    private String jorFic;
    private String modFic;
    private Time horUniFic;
    private Time horFinFic;
    private String ficRegCen;
    private String fs1;
    public ResultSet datFic;
    public ResultSet datFicCen;
    public ResultSet datCenRegCod;
    public ResultSet datCenCod;

    public String getCodFic() {
        return codFic;
    }

    public void setCodFic(String codFic) {
        this.codFic = codFic;
    }

    public String getFicPro() {
        return ficPro;
    }

    public void setFicPro(String ficPro) {
        this.ficPro = ficPro;
    }

    public String getFicCen() {
        return ficCen;
    }

    public void setFicCen(String ficCen) {
        this.ficCen = ficCen;
    }

    public String getEstFic() {
        return estFic;
    }

    public void setEstFic(String estFic) {
        this.estFic = estFic;
    }

    public String getJorFic() {
        return jorFic;
    }

    public void setJorFic(String jorFic) {
        this.jorFic = jorFic;
    }

    public String getModFic() {
        return modFic;
    }

    public void setModFic(String modFic) {
        this.modFic = modFic;
    }

    public Date getFecIniFic() {
        return fecIniFic;
    }

    public void setFecIniFic(Date fecIniFic) {
        this.fecIniFic = fecIniFic;
    }

    public Date getFecFinFic() {
        return fecFinFic;
    }

    public void setFecFinFic(Date fecFinFic) {
        this.fecFinFic = fecFinFic;
    }

    public Time getHorUniFic() {
        return horUniFic;
    }

    public void setHorUniFic(Time horUniFic) {
        this.horUniFic = horUniFic;
    }

    public Time getHorFinFic() {
        return horFinFic;
    }

    public void setHorFinFic(Time horFinFic) {
        this.horFinFic = horFinFic;
    }

    public boolean guaFic() {//Guardar informacion
        try {
            objConexion.conexion();
            objConexion.sql = objConexion.con.prepareStatement("insert into ficha values(?,?,?,?,?,?,?,?,?,?)");
            objConexion.sql.setString(1, getCodFic());
            objConexion.sql.setString(2, getFicPro());
            objConexion.sql.setString(3, getFs1());
            objConexion.sql.setDate(4, getFecIniFic());
            objConexion.sql.setDate(5, getFecFinFic());
            objConexion.sql.setString(6, getEstFic());
            objConexion.sql.setString(7, getJorFic());
            objConexion.sql.setString(8, getModFic());
            objConexion.sql.setTime(9, getHorUniFic());
            objConexion.sql.setTime(10, getHorFinFic());
            objConexion.sql.executeUpdate();
            JOptionPane.showMessageDialog(null, "Ficha guardada con exito");
            return true;
        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar ficha " + e);
            return false;
        }
    }

    public boolean actFic() {//Actualizar informacion
        try {
            objConexion.conexion();
            objConexion.sql = objConexion.con.prepareStatement("update ficha set ficPro=?, ficCen=?, fecIniFic=?, fecFinFic=?, estFic=?, jorFic=?, modFic=?, horUniFic=?, horFinfic=? where codFic=?");
            objConexion.sql.setString(1, getFicPro());
            objConexion.sql.setString(2, getFs1());
            objConexion.sql.setDate(3, getFecIniFic());
            objConexion.sql.setDate(4, getFecFinFic());
            objConexion.sql.setString(5, getEstFic());
            objConexion.sql.setString(6, getJorFic());
            objConexion.sql.setString(7, getModFic());
            objConexion.sql.setTime(8, getHorUniFic());
            objConexion.sql.setTime(9, getHorFinFic());
            objConexion.sql.setString(10, getCodFic());
            objConexion.sql.executeUpdate();
            JOptionPane.showMessageDialog(null, "Ficha actualizada con exito");
            return true;
        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar ficha " + e);
            return false;
        }
    }

    public void busFic() {//Buscar informacion
        try {
            objConexion.conexion();
            objConexion.sql = objConexion.con.prepareStatement("select ficha.codFic ,ficha.ficPro ,ficha.ficCen, ficha.fecIniFic ,ficha.fecFinFic ,ficha.estFic ,ficha.jorFic ,ficha.modFic ,ficha.horUniFic ,ficha.horFinfic ,regional.nomReg,centro.nomCen  from ficha,centro,regional where ficha.codFic=? and ficha.ficCen=centro.codCen and centro.cenReg = regional.codReg;");
            objConexion.sql.setString(1, getCodFic());
            datFic = objConexion.sql.executeQuery();
            JOptionPane.showMessageDialog(null, "Buscado");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar ficha " + e);
        }
    }

    public void busFicCen() {//Buscar nombre del centro
        try {
            objConexion.conexion();
            objConexion.sql = objConexion.con.prepareStatement("select centro.nomCen from centro,regional where regional.nomReg=? and regional.codReg = centro.cenReg");
            objConexion.sql.setString(1, getFicRegCen());
            objConexion.sql.executeQuery();
            datFicCen = objConexion.sql.getResultSet();
            //JOptionPane.showMessageDialog(null, "Buscado");
        } catch (SQLException e) {
            System.out.println("Error al cargar centros" + e);
        }
    }

    public void busCenRegCod() {//Buscar nombre de la regional
        try {
            objConexion.conexion();
            objConexion.sql = objConexion.con.prepareStatement("select nomReg from regional");
            objConexion.sql.executeQuery();
            datCenRegCod = objConexion.sql.getResultSet();
            //JOptionPane.showMessageDialog(null, "Buscado");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar el nombre de la regional " + e);
        }
    }

    public void busCenCod() {//Buscar codigo del nombre del centro
        try {
            objConexion.conexion();
            objConexion.sql = objConexion.con.prepareStatement("select codCen from centro where nomCen=?");
            objConexion.sql.setString(1, getFicCen());
            objConexion.sql.executeQuery();
            datCenCod = objConexion.sql.getResultSet();
            //JOptionPane.showMessageDialog(null, "Buscado");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar los codigos del centro " + e);
        }
    }
//#ILLULASTOR
}
