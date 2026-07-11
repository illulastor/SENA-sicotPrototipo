/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import java.awt.HeadlessException;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Time;
import javax.swing.JOptionPane;
import modelo.clsPrograma;

/**
 *
 * @author spinz
 */
public class frmPrograma extends javax.swing.JFrame {

    /**
     * Creates new form frmPrograma
     */
    public frmPrograma() {
        initComponents();
        this.txtF();
        btnAct.setEnabled(false);
        btnGua.setEnabled(false);
        this.txtFFic();
        btnActFic.setEnabled(false);
        btnGuaFic.setEnabled(false);
    }
    clsPrograma objPrograma = new clsPrograma();
////////////////////////////////////PROGRAMA////////////////////////////////////

    public void lim() {//limpiar texto
        txtCodPro.setText(null);
        txtDurPro.setText(null);
        txtNomPro.setText(null);
        txtRedPro.setText(null);
        cboNivPro.setSelectedIndex(0);
    }

    public void txtF() {//Texto no editable
        txtCodPro.setEnabled(false);
        txtDurPro.setEnabled(false);
        txtNomPro.setEnabled(false);
        txtRedPro.setEnabled(false);
        cboNivPro.setEnabled(false);
    }

    public void txtT() {//Texto editable
        txtCodPro.setEnabled(true);
        txtDurPro.setEnabled(true);
        txtNomPro.setEnabled(true);
        txtRedPro.setEnabled(true);
        cboNivPro.setEnabled(true);
    }

    public void nue() {//Nuevo formulario
        this.txtT();
        this.lim();
        this.busFicCen();
        btnNue.setEnabled(false);
        btnAct.setEnabled(false);
        btnGua.setEnabled(true);
        btnBus.setEnabled(true);
    }

    public void reg() {//Regresar al formulario index
        frmIndex objIndex = new frmIndex();
        objIndex.setVisible(true);
        this.dispose();
    }

    public void cbo() {//Mostrar boton centro
        if (cboFicRegCen.getSelectedIndex() == 0 || cboFicRegCen.getSelectedIndex() == -1) {
        } else {
            cboFicCen.setEnabled(true);
        }
    }

    public boolean cap() {//Capturar informacion
        if (txtCodPro.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el codigo del programa");
            return false;
        } else if (txtNomPro.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el nombre del programa");
            return false;
        } else if (cboNivPro.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(null, "Ingrese el nivel programa");
            return false;
        } else if (txtDurPro.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese la duracion programa");
            return false;
        } else if (txtRedPro.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el red de conocimiento del programa");
            return false;
        } else {
            objPrograma.setCodPro(txtCodPro.getText());
            objPrograma.setNomPro(txtNomPro.getText());
            objPrograma.setNivPro(cboNivPro.getSelectedItem().toString());
            objPrograma.setDurPro(Integer.parseInt(txtDurPro.getText()));
            objPrograma.setRedPro(txtCodPro.getText());
            return true;
        }
    }

    public void gua() {//Guardar informacion
        if (this.cap() == true) {
            if (objPrograma.gua() == true) {
                this.lim();
                this.txtF();
                btnGua.setEnabled(false);
                btnNue.setEnabled(true);
                btnBus.setEnabled(true);
            }
        }
    }

    public void act() {//Actualizar informacion
        if (this.cap() == true) {
            if (objPrograma.act() == true) {
                this.lim();
                this.txtF();
                btnAct.setEnabled(false);
                btnNue.setEnabled(true);
                btnBus.setEnabled(true);
            }
        }
    }

    public void bus() {//Buscar informacion
        try {
            btnNue.setEnabled(true);
            btnGua.setEnabled(false);
            String codPro = JOptionPane.showInputDialog(
                    null,
                    "Ingrese el codigo del programa:",
                    "N.Programa",
                    JOptionPane.QUESTION_MESSAGE);
            if (codPro == null) {
                JOptionPane.showMessageDialog(null, "Debe ingresar el numero del programa para buscar");
            } else {
                objPrograma.setCodPro(codPro);
                objPrograma.bus();
                if (objPrograma.datPro.next() == true) {
                    txtCodPro.setText(objPrograma.datPro.getString(1));
                    txtNomPro.setText(objPrograma.datPro.getString(2));
                    cboNivPro.setSelectedItem(objPrograma.datPro.getString(3));
                    txtDurPro.setText(objPrograma.datPro.getString(4));
                    txtRedPro.setText(objPrograma.datPro.getString(5));
                    //JOptionPane.showMessageDialog(null, "buscado");
                    btnAct.setEnabled(true);
                    btnBus.setEnabled(false);
                    this.txtT();
                    txtCodPro.setEnabled(false);
                } else {
                    JOptionPane.showMessageDialog(null, "El programa con el numero " + codPro + " no existe");
                }
            }
        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar la regional" + e);
        }
    }
//////////////////////////////////////FICHA//////////////////////////////////////

    public void limFic() { //limpiar texto
        txtCodFic.setText(null);
        txtFicPro.setText(null);
        cboFicCen.setSelectedIndex(0);
        jdaFecIniFic.setDate(null);
        jdaFecFinFic.setDate(null);
        cboEstFic.setSelectedIndex(0);
        cboJorFic.setSelectedIndex(0);
        cboFicRegCen.setSelectedIndex(0);
        cboModFic.setSelectedIndex(0);
        txtHorUniFic.setText(null);
        txtHorFinfic.setText(null);
        txtFs1.setText(null);
    }

    public void txtFFic() { //Texto no editable
        txtCodFic.setEnabled(false);
        txtFicPro.setEnabled(false);
        cboFicCen.setEnabled(false);
        jdaFecIniFic.setEnabled(false);
        jdaFecFinFic.setEnabled(false);
        cboEstFic.setEnabled(false);
        cboJorFic.setEnabled(false);
        cboModFic.setEnabled(false);
        txtHorUniFic.setEnabled(false);
        txtHorFinfic.setEnabled(false);
        cboFicRegCen.setEnabled(false);
        txtFs1.setEnabled(false);
    }

    public void txtTFic() { //Texto editable
        txtCodFic.setEnabled(true);
        txtFicPro.setEnabled(true);
        jdaFecIniFic.setEnabled(true);
        jdaFecFinFic.setEnabled(true);
        cboEstFic.setEnabled(true);
        cboJorFic.setEnabled(true);
        cboModFic.setEnabled(true);
        txtHorUniFic.setEnabled(true);
        txtHorFinfic.setEnabled(true);
        cboFicRegCen.setEnabled(true);
    }

    public void nueFic() {//Nuevo formulario
        this.txtTFic();
        this.limFic();
        this.busCenRegCod();
        txtHorUniFic.setText("00:00:00");
        txtHorFinfic.setText("24:00:00");
        btnNueFic.setEnabled(false);
        btnActFic.setEnabled(false);
        btnGuaFic.setEnabled(true);
        btnBusFic.setEnabled(true);
    }

    public boolean capFic() {//Capturar informacion
        if (txtCodFic.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el codigo de la ficha");
            return false;
        } else if (txtFicPro.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el codigo del programa");
            return false;
        } else if (cboFicRegCen.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(null, "Seleccione la regional");
            return false;
        } else if (cboFicCen.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(null, "Seleccione el centro");
            return false;
        } else if (jdaFecIniFic.getDate() == null) {
            JOptionPane.showMessageDialog(null, "Ingrese la fecha de inicio de la ficha");
            return false;
        } else if (jdaFecFinFic.getDate() == null) {
            JOptionPane.showMessageDialog(null, "Ingrese la fecha de final de la ficha");
            return false;
        } else if (cboEstFic.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(null, "Ingrese el estado de la ficha");
            return false;
        } else if (cboJorFic.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(null, "Ingrese la jornada de la ficha");
            return false;
        } else if (cboModFic.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(null, "Ingrese la modalidad de la ficha");
            return false;
        } else if (txtHorUniFic.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Seleccione el centro");
            return false;
        } else if (txtHorFinfic.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Seleccione el centro");
            return false;
        } else {
            String fecIni = new java.text.SimpleDateFormat("yyyy-MM-dd").format(jdaFecIniFic.getDate());
            String fecFin = new java.text.SimpleDateFormat("yyyy-MM-dd").format(jdaFecFinFic.getDate());
            objPrograma.setCodFic(txtCodFic.getText());
            objPrograma.setFicPro(txtFicPro.getText());
            objPrograma.setFicCen(cboFicCen.getSelectedItem().toString());
            objPrograma.setFecIniFic(Date.valueOf(fecIni));
            objPrograma.setFecFinFic(Date.valueOf(fecFin));
            objPrograma.setEstFic(cboEstFic.getSelectedItem().toString());
            objPrograma.setJorFic(cboJorFic.getSelectedItem().toString());
            objPrograma.setModFic(cboModFic.getSelectedItem().toString());
            objPrograma.setHorUniFic(Time.valueOf(txtHorUniFic.getText()));
            objPrograma.setHorFinFic(Time.valueOf(txtHorFinfic.getText()));
            objPrograma.setFs1(txtFs1.getText());
//            objPrograma.setFicRegCen(cboFicRegCen.getSelectedItem().toString());
            return true;
        }
    }

    public void guaFic() {//Guardar informacion
        if (this.capFic()) {
            if (objPrograma.guaFic()) {
                this.limFic();
                this.txtFFic();
                btnGuaFic.setEnabled(false);
                btnNueFic.setEnabled(true);
            }
        }
    }

    public void actFic() {//Actualizar informacion
        if (this.capFic() == true) {
            if (objPrograma.actFic() == true) {
                this.limFic();
                this.txtFFic();
                btnActFic.setEnabled(false);
                btnNueFic.setEnabled(true);
                btnBusFic.setEnabled(true);
                btnGuaFic.setEnabled(false);
            }
        }
    }

    public void busFic() {//Buscar informacion
        try {
            String cod = JOptionPane.showInputDialog(
                    null,
                    "Codigo de ficha a buscar:", "Ficha",
                    JOptionPane.QUESTION_MESSAGE);
            if (cod == null) {
                JOptionPane.showMessageDialog(null, "Debe ingresar los datos (Tipo/Documento) para buscar");
            } else {
                objPrograma.setCodFic(cod);
                objPrograma.busFic();
                if (objPrograma.datFic.next() == true) {
                    txtCodFic.setText(objPrograma.datFic.getString(1));
                    txtFicPro.setText(objPrograma.datFic.getString(2));
                    txtFs1.setText(objPrograma.datFic.getString(3));
                    jdaFecIniFic.setDate(Date.valueOf(objPrograma.datFic.getString(4)));
                    jdaFecFinFic.setDate(Date.valueOf(objPrograma.datFic.getString(5)));
                    cboEstFic.setSelectedItem(objPrograma.datFic.getString(6));
                    cboJorFic.setSelectedItem(objPrograma.datFic.getString(7));
                    cboModFic.setSelectedItem(objPrograma.datFic.getString(8));
                    txtHorUniFic.setText(objPrograma.datFic.getString(9));
                    txtHorFinfic.setText(objPrograma.datFic.getString(10));
                    this.busCenRegCod();
                    cboFicRegCen.setSelectedItem(objPrograma.datFic.getString(11));
                    this.busFicCen();
                    cboFicCen.setSelectedItem(objPrograma.datFic.getString(12));
                    //JOptionPane.showMessageDialog(null, "Buscado");
                    btnActFic.setEnabled(true);
                    btnGuaFic.setEnabled(false);
                    this.txtTFic();
                    txtCodFic.setEnabled(false);
                    cboFicCen.setEnabled(true);
                } else {
                    JOptionPane.showMessageDialog(null, "La ficha " + cod + " no existe");
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar " + e);
        }
    }

    public void busFicCen() {//Buscar centro en ficha
        try {
            cboFicCen.removeAllItems();
            cboFicCen.addItem("Seleccionar...");
            if (cboFicRegCen.getSelectedIndex() == 0 || cboFicRegCen.getSelectedIndex() == -1) {
            } else {
                objPrograma.setFicRegCen(cboFicRegCen.getSelectedItem().toString());
                objPrograma.busFicCen();
                while (objPrograma.datFicCen.next() == true) {
                    cboFicCen.addItem(objPrograma.datFicCen.getString(1));
                    //JOptionPane.showMessageDialog(null, "Buscado");
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar el centro de la ficha" + e);
        }
    }

    public void busCenRegCod() {//Buscar nombre del centro
        try {
            cboFicRegCen.removeAllItems();
            cboFicRegCen.addItem("Seleccionar...");
            objPrograma.busCenRegCod();
            while (objPrograma.datCenRegCod.next() == true) {
                cboFicRegCen.addItem(objPrograma.datCenRegCod.getString(1));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar el nombre del centro " + e);
        }
    }

    public void busCenCod() {//Buscar codigo del centro
        try {
            if (cboFicCen.getSelectedIndex() == 0 || cboFicCen.getSelectedIndex() == -1) {
            } else {
                objPrograma.setFicCen(cboFicCen.getSelectedItem().toString());
                objPrograma.busCenCod();
                if (objPrograma.datCenCod.next() == true) {
                    txtFs1.setText(objPrograma.datCenCod.getString(1));
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar el codigo del centro " + e);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        btnBus = new javax.swing.JButton();
        btnAct = new javax.swing.JButton();
        btnReg = new javax.swing.JButton();
        btnGua = new javax.swing.JButton();
        btnNue = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        txtCodPro = new javax.swing.JTextField();
        txtNomPro = new javax.swing.JTextField();
        cboNivPro = new javax.swing.JComboBox<>();
        txtDurPro = new javax.swing.JTextField();
        txtRedPro = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        btnBusFic = new javax.swing.JButton();
        btnActFic = new javax.swing.JButton();
        btnRegFic = new javax.swing.JButton();
        btnGuaFic = new javax.swing.JButton();
        btnNueFic = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        txtCodFic = new javax.swing.JTextField();
        txtFicPro = new javax.swing.JTextField();
        txtHorFinfic = new javax.swing.JTextField();
        txtHorUniFic = new javax.swing.JTextField();
        cboEstFic = new javax.swing.JComboBox<>();
        jdaFecIniFic = new com.toedter.calendar.JDateChooser();
        jdaFecFinFic = new com.toedter.calendar.JDateChooser();
        cboJorFic = new javax.swing.JComboBox<>();
        cboModFic = new javax.swing.JComboBox<>();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        cboFicRegCen = new javax.swing.JComboBox<>();
        cboFicCen = new javax.swing.JComboBox<>();
        txtFs1 = new javax.swing.JTextField();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("PROGRAMA");
        setResizable(false);

        btnBus.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnBus.setText("Buscar");
        btnBus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBusActionPerformed(evt);
            }
        });

        btnAct.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnAct.setText("Actualizar");
        btnAct.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActActionPerformed(evt);
            }
        });

        btnReg.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnReg.setText("Regresar");
        btnReg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegActionPerformed(evt);
            }
        });

        btnGua.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnGua.setText("Guardar");
        btnGua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuaActionPerformed(evt);
            }
        });

        btnNue.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnNue.setText("Nuevo");
        btnNue.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNueActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel6.setText("Red de Conocimiento:");

        jLabel5.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel5.setText("Duracion (Meses 1-30...): ");

        jLabel4.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel4.setText("Nivel de formacion:");

        jLabel3.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel3.setText("Nombre:");

        jLabel2.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel2.setText("Codigo:");

        jLabel1.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("PROGRAMA");

        txtNomPro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNomProActionPerformed(evt);
            }
        });

        cboNivPro.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar...", "Tecnólogo", "Técnico", "Auxiliar", "Operario", "Especialización Tecnológica" }));

        txtDurPro.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtDurProKeyPressed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnNue, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnGua, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnBus, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnAct)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnReg, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(99, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addContainerGap()
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGap(37, 37, 37)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel2)
                                .addComponent(jLabel3)
                                .addComponent(jLabel4)
                                .addComponent(jLabel5)
                                .addComponent(jLabel6))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(txtRedPro, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtDurPro, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtCodPro, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(cboNivPro, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtNomPro, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(192, 192, 192))
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addContainerGap()))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(371, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNue)
                    .addComponent(btnGua)
                    .addComponent(btnBus)
                    .addComponent(btnAct)
                    .addComponent(btnReg))
                .addGap(19, 19, 19))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(9, 9, 9)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtCodPro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel2))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtNomPro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel3))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel4)
                        .addComponent(cboNivPro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtDurPro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel5))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtRedPro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel6))
                    .addContainerGap(212, Short.MAX_VALUE)))
        );

        jTabbedPane1.addTab("Programa", jPanel1);

        btnBusFic.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnBusFic.setText("Buscar");
        btnBusFic.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBusFicActionPerformed(evt);
            }
        });

        btnActFic.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnActFic.setText("Actualizar");
        btnActFic.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActFicActionPerformed(evt);
            }
        });

        btnRegFic.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnRegFic.setText("Regresar");
        btnRegFic.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegFicActionPerformed(evt);
            }
        });

        btnGuaFic.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnGuaFic.setText("Guardar");
        btnGuaFic.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuaFicActionPerformed(evt);
            }
        });

        btnNueFic.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnNueFic.setText("Nuevo");
        btnNueFic.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNueFicActionPerformed(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setText("FICHA");

        txtFicPro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtFicProActionPerformed(evt);
            }
        });

        txtHorUniFic.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtHorUniFicKeyPressed(evt);
            }
        });

        cboEstFic.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar...", "Activa", "Finalizada", "Cancelada" }));

        jdaFecIniFic.setDateFormatString("yyyy-MM-dd");

        jdaFecFinFic.setDateFormatString("yyyy-MM-dd");

        cboJorFic.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar...", "Diurna", "Nocturna", "Mixta" }));

        cboModFic.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar...", "Presencial", "Virtual" }));

        jLabel18.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel18.setText("Codigo:");

        jLabel19.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel19.setText("Centro:");

        jLabel20.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel20.setText("Programa de formacion:");

        jLabel21.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel21.setText("Fecha inicio formacion:");

        jLabel22.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel22.setText("Fecha fin formacion:");

        jLabel23.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel23.setText("Estado:");

        jLabel24.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel24.setText("Jornada:");

        jLabel25.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel25.setText("Modalidad:");

        jLabel26.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel26.setText("Horario inicio de formacion:");

        jLabel27.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel27.setText("Horario fin de formacion:");

        cboFicRegCen.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar..." }));
        cboFicRegCen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboFicRegCenActionPerformed(evt);
            }
        });

        cboFicCen.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar..." }));
        cboFicCen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboFicCenActionPerformed(evt);
            }
        });

        txtFs1.setEnabled(false);

        jLabel28.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel28.setText("Regional:");

        jLabel29.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel29.setText("hh:mm:ss");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(153, 153, 153)
                        .addComponent(jLabel19)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cboFicCen, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(cboFicRegCen, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(79, 79, 79)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(cboEstFic, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel22)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jdaFecFinFic, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtFs1))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(63, 63, 63)
                                .addComponent(jLabel21)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jdaFecIniFic, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 558, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(152, 152, 152)
                                .addComponent(jLabel18)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtCodFic, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(54, 54, 54)
                                .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtFicPro, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel28))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(152, 152, 152)
                                .addComponent(jLabel23))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(144, 144, 144)
                                .addComponent(jLabel24)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cboJorFic, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(btnNueFic, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(6, 6, 6)
                                .addComponent(btnGuaFic, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(6, 6, 6)
                                .addComponent(btnBusFic, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(6, 6, 6)
                                .addComponent(btnActFic)
                                .addGap(6, 6, 6)
                                .addComponent(btnRegFic, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGap(54, 54, 54)
                                        .addComponent(jLabel27)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtHorFinfic, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addGroup(jPanel2Layout.createSequentialGroup()
                                            .addGap(133, 133, 133)
                                            .addComponent(jLabel25)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(cboModFic, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addGroup(jPanel2Layout.createSequentialGroup()
                                            .addGap(38, 38, 38)
                                            .addComponent(jLabel26)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(txtHorUniFic, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGap(18, 18, 18)
                                .addComponent(jLabel29)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCodFic, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel18))
                .addGap(8, 8, 8)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtFicPro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel20)
                    .addComponent(jLabel28))
                .addGap(8, 8, 8)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(cboFicCen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel19))
                    .addComponent(cboFicRegCen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jdaFecIniFic, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jdaFecFinFic, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFs1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboEstFic, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel23))
                .addGap(8, 8, 8)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboJorFic, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel24))
                .addGap(8, 8, 8)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboModFic, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel25))
                .addGap(8, 8, 8)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtHorUniFic, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel26))
                        .addGap(8, 8, 8)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtHorFinfic, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel27)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(4, 4, 4)
                        .addComponent(jLabel29, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnNueFic)
                    .addComponent(btnGuaFic)
                    .addComponent(btnBusFic)
                    .addComponent(btnActFic)
                    .addComponent(btnRegFic)))
        );

        jTabbedPane1.addTab("Ficha", jPanel2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnNueActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNueActionPerformed
        this.nue();        // TODO add your handling code here:
    }//GEN-LAST:event_btnNueActionPerformed

    private void btnBusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBusActionPerformed
        this.bus();        // TODO add your handling code here:
    }//GEN-LAST:event_btnBusActionPerformed

    private void btnGuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuaActionPerformed
        this.gua();        // TODO add your handling code here:
    }//GEN-LAST:event_btnGuaActionPerformed

    private void btnActActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActActionPerformed
        this.act();        // TODO add your handling code here:
    }//GEN-LAST:event_btnActActionPerformed

    private void btnRegActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegActionPerformed
        this.reg();        // TODO add your handling code here:
    }//GEN-LAST:event_btnRegActionPerformed

    private void txtNomProActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNomProActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNomProActionPerformed

    private void txtDurProKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtDurProKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDurProKeyPressed

    private void txtHorUniFicKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtHorUniFicKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtHorUniFicKeyPressed

    private void txtFicProActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFicProActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtFicProActionPerformed

    private void btnNueFicActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNueFicActionPerformed
        this.nueFic();        // TODO add your handling code here:
    }//GEN-LAST:event_btnNueFicActionPerformed

    private void btnGuaFicActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuaFicActionPerformed
        this.guaFic();         // TODO add your handling code here:
    }//GEN-LAST:event_btnGuaFicActionPerformed

    private void btnRegFicActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegFicActionPerformed
        this.reg();         // TODO add your handling code here:
    }//GEN-LAST:event_btnRegFicActionPerformed

    private void btnActFicActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActFicActionPerformed
        this.actFic();         // TODO add your handling code here:
    }//GEN-LAST:event_btnActFicActionPerformed

    private void btnBusFicActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBusFicActionPerformed
        this.busFic();         // TODO add your handling code here:
    }//GEN-LAST:event_btnBusFicActionPerformed

    private void cboFicRegCenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboFicRegCenActionPerformed
        this.busFicCen();
        this.cbo();
        // TODO add your handling code here:
    }//GEN-LAST:event_cboFicRegCenActionPerformed

    private void cboFicCenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboFicCenActionPerformed
        this.busCenCod();        // TODO add your handling code here:
    }//GEN-LAST:event_cboFicCenActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(frmPrograma.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmPrograma.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmPrograma.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmPrograma.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmPrograma().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAct;
    private javax.swing.JButton btnActFic;
    private javax.swing.JButton btnBus;
    private javax.swing.JButton btnBusFic;
    private javax.swing.JButton btnGua;
    private javax.swing.JButton btnGuaFic;
    private javax.swing.JButton btnNue;
    private javax.swing.JButton btnNueFic;
    private javax.swing.JButton btnReg;
    private javax.swing.JButton btnRegFic;
    private javax.swing.JComboBox<String> cboEstFic;
    private javax.swing.JComboBox<String> cboFicCen;
    private javax.swing.JComboBox<String> cboFicRegCen;
    private javax.swing.JComboBox<String> cboJorFic;
    private javax.swing.JComboBox<String> cboModFic;
    private javax.swing.JComboBox<String> cboNivPro;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private com.toedter.calendar.JDateChooser jdaFecFinFic;
    private com.toedter.calendar.JDateChooser jdaFecIniFic;
    private javax.swing.JTextField txtCodFic;
    private javax.swing.JTextField txtCodPro;
    private javax.swing.JTextField txtDurPro;
    private javax.swing.JTextField txtFicPro;
    private javax.swing.JTextField txtFs1;
    private javax.swing.JTextField txtHorFinfic;
    private javax.swing.JTextField txtHorUniFic;
    private javax.swing.JTextField txtNomPro;
    private javax.swing.JTextField txtRedPro;
    // End of variables declaration//GEN-END:variables
//#ILLULASTOR
}
