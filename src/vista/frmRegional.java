/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import java.awt.HeadlessException;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import modelo.clsRegional;

/**
 *
 * @author spinz
 */
public class frmRegional extends javax.swing.JFrame {

    /**
     * Creates new form frmRegional
     */
    public frmRegional() {
        initComponents();
        this.txtF();
        btnAct.setEnabled(false);
        btnGua.setEnabled(false);
        this.txtFCen();
        btnActCen.setEnabled(false);
        btnGuaCen.setEnabled(false);
        txtCodRegCen.setVisible(false);
    }
    clsRegional objRegional = new clsRegional();
////////////////////////////////////REGIONAL////////////////////////////////////

    public void lim() {//limpiar texto
        txtCodReg.setText(null);
        txtNomReg.setText(null);
    }

    public void txtF() {//Texto no editable
        txtCodReg.setEnabled(false);
        txtNomReg.setEnabled(false);
    }

    public void txtT() {//Texto editable
        txtCodReg.setEnabled(true);
        txtNomReg.setEnabled(true);
    }

    public void nue() {//Nuevo formulario
        this.txtT();
        this.lim();
        this.busCenReg();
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

    public boolean cap() {//Capturar informacion
        if (txtCodReg.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el numero de la regional");
            return false;
        } else if (txtNomReg.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el nombre de la regional");
            return false;
        } else {
            objRegional.setCodReg(txtCodReg.getText());
            objRegional.setNomReg(txtNomReg.getText());
            return true;
        }
    }

    public void gua() {//Guardar informacion
        if (this.cap() == true) {
            if (objRegional.gua() == true) {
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
            if (objRegional.act() == true) {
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
            String codReg = JOptionPane.showInputDialog(
                    null,
                    "Ingrese el numero de la regional:",
                    "N.Regional",
                    JOptionPane.QUESTION_MESSAGE);
            if (codReg == null) {
                JOptionPane.showMessageDialog(null, "Debe ingresar el numero de la regional para buscar");
            } else {
                objRegional.setCodReg(codReg);
                objRegional.bus();
                if (objRegional.datReg.next() == true) {
                    txtCodReg.setText(objRegional.datReg.getString(1));
                    txtNomReg.setText(objRegional.datReg.getString(2));
                    //JOptionPane.showMessageDialog(null, "buscado");
                    btnAct.setEnabled(true);
                    btnBus.setEnabled(false);
                    this.txtT();
                    txtCodReg.setEnabled(false);
                } else {
                    JOptionPane.showMessageDialog(null, "La regional con el numero " + codReg + " no existe");
                }
            }
        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar la regional" + e);
        }
    }
/////////////////////////////////////CENTRO/////////////////////////////////////

    public void limCen() { // Limpiar texto
        txtCodCen.setText(null);
        cboCenReg.setSelectedIndex(0);
        txtNomCen.setText(null);
        txtDirCen.setText(null);
    }

    public void txtFCen() { // Texto no editable
        txtCodCen.setEnabled(false);
        cboCenReg.setEnabled(false);
        txtNomCen.setEnabled(false);
        txtDirCen.setEnabled(false);
    }

    public void txtTCen() { // Texto editable
        txtCodCen.setEnabled(true);
        cboCenReg.setEnabled(true);
        txtNomCen.setEnabled(true);
        txtDirCen.setEnabled(true);
    }

    public void nueCen() { // Nuevo formulario
        this.txtTCen();
        this.limCen();
        this.busCenReg();
        btnNueCen.setEnabled(false);
        btnActCen.setEnabled(false);
        btnGuaCen.setEnabled(true);
        btnBusCen.setEnabled(true);
    }

    public boolean capCen() { // Capturar información
        if (txtCodCen.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el codigo del centro");
            return false;
        } else if (cboCenReg.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(null, "Seleccione la regional");
            return false;
        } else if (txtNomCen.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el nombre del centro");
            return false;
        } else if (txtDirCen.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese la dirección del centro");
            return false;
        } else {
            objRegional.setCodCen(txtCodCen.getText());
            objRegional.setCenReg(cboCenReg.getSelectedItem().toString());
            this.busCenRegCod();
            objRegional.setCenRegCod(txtCodRegCen.getText());
            objRegional.setNomCen(txtNomCen.getText());
            objRegional.setDirCen(txtDirCen.getText());
            return true;
        }
    }

    public void guaCen() { // Guardar información
        if (this.capCen() == true) {
            if (objRegional.guaCen() == true) {
                this.limCen();
                this.txtFCen();
                btnGuaCen.setEnabled(false);
                btnNueCen.setEnabled(true);
                btnBusCen.setEnabled(true);
            }
        }
    }

    public void actCen() { // Actualizar información
        if (this.capCen() == true) {
            if (objRegional.actCen() == true) {
                this.limCen();
                this.txtFCen();
                btnActCen.setEnabled(false);
                btnNueCen.setEnabled(true);
                btnBusCen.setEnabled(true);
            }
        }
    }

    public void busCen() { // Buscar información
        try {
            btnNueCen.setEnabled(true);
            btnGuaCen.setEnabled(false);
            this.busCenReg();
            String codCen = JOptionPane.showInputDialog(
                    null,
                    "Ingrese el codigo del centro:",
                    "Buscar Centro",
                    JOptionPane.QUESTION_MESSAGE);

            if (codCen == null || codCen.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Debe ingresar el codigo del centro para buscar");
            } else {
                objRegional.setCodCen(codCen);
                objRegional.busCen();
                if (objRegional.datCen.next() == true) {
                    txtCodCen.setText(objRegional.datCen.getString(1));
                    cboCenReg.setSelectedItem(objRegional.datCen.getString(2));
                    txtNomCen.setText(objRegional.datCen.getString(3));
                    txtDirCen.setText(objRegional.datCen.getString(4));
                    btnActCen.setEnabled(true);
                    btnBusCen.setEnabled(false);
                    this.txtTCen();
                    txtCodCen.setEnabled(false);
                } else {
                    JOptionPane.showMessageDialog(null, "El centro con el codigo " + codCen + " no existe");
                }
            }
        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar el centro: " + e);
        }
    }

    public void busCenReg() {// Buscar nombre de regional
        try {
            cboCenReg.removeAllItems();
            cboCenReg.addItem("Seleccione..");
            objRegional.busCenReg();
            while (objRegional.datCenReg.next() == true) {
                cboCenReg.addItem(objRegional.datCenReg.getString(1));
                //JOptionPane.showMessageDialog(null, "Encontrado");
            }
        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar el nombre de las regionales: " + e);
        }
    }

    public void busCenRegCod() {// Buscar codigo del nombre del regional
        try {
            objRegional.busCenRegCod();
            if (objRegional.datCenRegCod.next() == true) {
                txtCodRegCen.setText(objRegional.datCenRegCod.getString(1));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar el codigo de las regionales: " + e);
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
        btnAct = new javax.swing.JButton();
        btnReg = new javax.swing.JButton();
        btnBus = new javax.swing.JButton();
        btnNue = new javax.swing.JButton();
        btnGua = new javax.swing.JButton();
        txtNomReg = new javax.swing.JTextField();
        txtCodReg = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtCodCen = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtNomCen = new javax.swing.JTextField();
        btnNueCen = new javax.swing.JButton();
        btnBusCen = new javax.swing.JButton();
        btnGuaCen = new javax.swing.JButton();
        btnActCen = new javax.swing.JButton();
        btnRegCen = new javax.swing.JButton();
        cboCenReg = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtDirCen = new javax.swing.JTextField();
        txtCodRegCen = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("REGIONAL");
        setResizable(false);

        jTabbedPane1.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N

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

        btnBus.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnBus.setText("Buscar");
        btnBus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBusActionPerformed(evt);
            }
        });

        btnNue.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnNue.setText("Nuevo");
        btnNue.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNueActionPerformed(evt);
            }
        });

        btnGua.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnGua.setText("Guardar");
        btnGua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuaActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel2.setText("N.Regional:");

        jLabel3.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel3.setText("Regional:");

        jLabel1.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("REGIONAL");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(btnNue, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnBus, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnGua, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(15, 15, 15)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                    .addComponent(txtCodReg, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtNomReg, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(45, 45, 45)
                                .addComponent(btnAct)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnReg, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 75, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCodReg, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNomReg, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNue)
                    .addComponent(btnBus)
                    .addComponent(btnGua))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAct)
                    .addComponent(btnReg))
                .addGap(38, 38, 38))
        );

        jTabbedPane1.addTab("Regional", jPanel1);

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("CENTRO");
        jLabel4.setPreferredSize(null);
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 270, 50));

        jLabel5.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel5.setText("N.Centro:");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(21, 72, -1, -1));
        jPanel2.add(txtCodCen, new org.netbeans.lib.awtextra.AbsoluteConstraints(79, 68, 155, -1));

        jLabel6.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel6.setText("Centro:");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(32, 128, -1, -1));
        jPanel2.add(txtNomCen, new org.netbeans.lib.awtextra.AbsoluteConstraints(79, 124, 155, -1));

        btnNueCen.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnNueCen.setText("Nuevo");
        btnNueCen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNueCenActionPerformed(evt);
            }
        });
        jPanel2.add(btnNueCen, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 195, 87, -1));

        btnBusCen.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnBusCen.setText("Buscar");
        btnBusCen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBusCenActionPerformed(evt);
            }
        });
        jPanel2.add(btnBusCen, new org.netbeans.lib.awtextra.AbsoluteConstraints(99, 195, 87, -1));

        btnGuaCen.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnGuaCen.setText("Guardar");
        btnGuaCen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuaCenActionPerformed(evt);
            }
        });
        jPanel2.add(btnGuaCen, new org.netbeans.lib.awtextra.AbsoluteConstraints(192, 195, 87, -1));

        btnActCen.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnActCen.setText("Actualizar");
        btnActCen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActCenActionPerformed(evt);
            }
        });
        jPanel2.add(btnActCen, new org.netbeans.lib.awtextra.AbsoluteConstraints(51, 222, -1, -1));

        btnRegCen.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnRegCen.setText("Regresar");
        btnRegCen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegCenActionPerformed(evt);
            }
        });
        jPanel2.add(btnRegCen, new org.netbeans.lib.awtextra.AbsoluteConstraints(144, 222, 87, -1));

        cboCenReg.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar..." }));
        cboCenReg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboCenRegActionPerformed(evt);
            }
        });
        jPanel2.add(cboCenReg, new org.netbeans.lib.awtextra.AbsoluteConstraints(79, 96, 155, -1));

        jLabel7.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel7.setText("Regional:");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(21, 100, -1, -1));

        jLabel8.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel8.setText("Direccion:");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 156, -1, -1));
        jPanel2.add(txtDirCen, new org.netbeans.lib.awtextra.AbsoluteConstraints(79, 152, 155, -1));

        txtCodRegCen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCodRegCenActionPerformed(evt);
            }
        });
        jPanel2.add(txtCodRegCen, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 150, 40, -1));

        jTabbedPane1.addTab("Centro", jPanel2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 290, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 286, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuaActionPerformed
        this.gua();        // TODO add your handling code here:
    }//GEN-LAST:event_btnGuaActionPerformed

    private void btnBusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBusActionPerformed
        this.bus();        // TODO add your handling code here:
    }//GEN-LAST:event_btnBusActionPerformed

    private void btnNueActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNueActionPerformed
        this.nue();        // TODO add your handling code here:
    }//GEN-LAST:event_btnNueActionPerformed

    private void btnActActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActActionPerformed
        this.act();        // TODO add your handling code here:
    }//GEN-LAST:event_btnActActionPerformed

    private void btnRegActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegActionPerformed
        this.reg();        // TODO add your handling code here:
    }//GEN-LAST:event_btnRegActionPerformed

    private void btnRegCenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegCenActionPerformed
        this.reg();        // TODO add your handling code here:
    }//GEN-LAST:event_btnRegCenActionPerformed

    private void btnActCenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActCenActionPerformed
        this.actCen();         // TODO add your handling code here:
    }//GEN-LAST:event_btnActCenActionPerformed

    private void btnGuaCenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuaCenActionPerformed
        this.guaCen();         // TODO add your handling code here:
    }//GEN-LAST:event_btnGuaCenActionPerformed

    private void btnBusCenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBusCenActionPerformed
        this.busCen();        // TODO add your handling code here:
    }//GEN-LAST:event_btnBusCenActionPerformed

    private void btnNueCenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNueCenActionPerformed
        this.nueCen();        // TODO add your handling code here:
    }//GEN-LAST:event_btnNueCenActionPerformed

    private void cboCenRegActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboCenRegActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboCenRegActionPerformed

    private void txtCodRegCenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCodRegCenActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCodRegCenActionPerformed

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
            java.util.logging.Logger.getLogger(frmRegional.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmRegional.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmRegional.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmRegional.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmRegional().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAct;
    private javax.swing.JButton btnActCen;
    private javax.swing.JButton btnBus;
    private javax.swing.JButton btnBusCen;
    private javax.swing.JButton btnGua;
    private javax.swing.JButton btnGuaCen;
    private javax.swing.JButton btnNue;
    private javax.swing.JButton btnNueCen;
    private javax.swing.JButton btnReg;
    private javax.swing.JButton btnRegCen;
    private javax.swing.JComboBox<String> cboCenReg;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTextField txtCodCen;
    private javax.swing.JTextField txtCodReg;
    private javax.swing.JTextField txtCodRegCen;
    private javax.swing.JTextField txtDirCen;
    private javax.swing.JTextField txtNomCen;
    private javax.swing.JTextField txtNomReg;
    // End of variables declaration//GEN-END:variables
//#ILLULASTOR
}
