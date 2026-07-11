/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import java.sql.SQLException;
import java.time.LocalDate;
import javax.swing.JOptionPane;
import modelo.clsEmpleador;

/**
 *
 * @author spinz
 */
public class frmEmpleador extends javax.swing.JFrame {

    /**
     * Creates new form frmEmpleador
     */
    public frmEmpleador() {
        initComponents();
        this.txtF();
        btnAct.setEnabled(false);
        btnGua.setEnabled(false);
    }
    clsEmpleador objEmpleador = new clsEmpleador();
////////////////////////////////////EMPLEADOR////////////////////////////////////

    public void lim() {//limpiar texto
        txtAplEmp.setText(null);
        txtCiuEmp.setText(null);
        txtCorEmp.setText(null);
        txtDirEmp.setText(null);
        txtDocEmp.setText(null);
        txtFecEmp.setText(null);
        txtNitEmp.setText(null);
        txtNomEmp.setText(null);
        txtNomEmpEmp.setText(null);
        txtTelEmp.setText(null);
        cboTipDocEmp.setSelectedIndex(0);
    }

    public void txtF() {//Texto no editable
        txtAplEmp.setEnabled(false);
        txtCiuEmp.setEnabled(false);
        txtCorEmp.setEnabled(false);
        txtDirEmp.setEnabled(false);
        txtDocEmp.setEnabled(false);
        txtFecEmp.setEnabled(false);
        txtNitEmp.setEnabled(false);
        txtNomEmp.setEnabled(false);
        txtNomEmpEmp.setEnabled(false);
        txtTelEmp.setEnabled(false);
        cboTipDocEmp.setEnabled(false);
    }

    public void txtT() {//Texto editable
        txtAplEmp.setEnabled(true);
        txtCiuEmp.setEnabled(true);
        txtCorEmp.setEnabled(true);
        txtDirEmp.setEnabled(true);
        txtDocEmp.setEnabled(true);
        txtNitEmp.setEnabled(true);
        txtNomEmp.setEnabled(true);
        txtNomEmpEmp.setEnabled(true);
        txtTelEmp.setEnabled(true);
        cboTipDocEmp.setEnabled(true);
    }

    public void nue() {//Nuevo formulario
        this.txtT();
        this.lim();
        txtFecEmp.setText(LocalDate.now().toString());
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
        if (txtDocEmp.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el documento");
            return false;
        } else if (cboTipDocEmp.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(null, "Ingrese el tipo de documento");
            return false;
        } else if (txtNomEmp.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el nombre");
            return false;
        } else if (txtAplEmp.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el apellido");
            return false;
        } else if (txtTelEmp.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el telefono");
            return false;
        } else if (txtCorEmp.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el correo");
            return false;
        } else if (txtNitEmp.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el nit de la empresa");
            return false;
        } else if (txtNomEmpEmp.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el nombre de la empresa");
            return false;
        } else if (txtCiuEmp.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese la ciudad");
            return false;
        } else if (txtDirEmp.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese la direccion");
            return false;
        } else if (txtFecEmp.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese la fecha");
            return false;
        } else {
            objEmpleador.setDocEmp(txtDocEmp.getText());
            objEmpleador.setTipDocEmp(cboTipDocEmp.getSelectedItem().toString());
            objEmpleador.setNomEmp(txtNomEmp.getText());
            objEmpleador.setAplEmp(txtAplEmp.getText());
            objEmpleador.setTelEmp(txtTelEmp.getText());
            objEmpleador.setCorEmp(txtCorEmp.getText());
            objEmpleador.setNitEmp(txtNitEmp.getText());
            objEmpleador.setNomEmpEmp(txtNomEmpEmp.getText());
            objEmpleador.setCiuEmp(txtCiuEmp.getText());
            objEmpleador.setDirEmp(txtDirEmp.getText());
            objEmpleador.setFecApr(LocalDate.parse(txtFecEmp.getText()));
            return true;
        }
    }

    public void gua() {//Guardar informacion
        if (this.cap() == true) {
            if (objEmpleador.gua() == true) {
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
            if (objEmpleador.act() == true) {
                txtFecEmp.setText(LocalDate.now().toString());
                this.lim();
                this.txtF();
                btnAct.setEnabled(false);
                btnNue.setEnabled(true);
                btnBus.setEnabled(true);
            }
        }
    }

    public void bus() {//Buscar informacion
        btnNue.setEnabled(true);
        btnGua.setEnabled(false);
        try {
            String[] tipDocFI = {"CC", "CE"};
            String tipDocF = (String) JOptionPane.showInputDialog(
                    null,
                    "Seleccione tipo:",
                    "Tipo Doc",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    tipDocFI,
                    tipDocFI[0]
            );
            String doc = JOptionPane.showInputDialog(
                    null,
                    "Ingrese el tipo de documento:",
                    "Documento",
                    JOptionPane.QUESTION_MESSAGE);
            if (tipDocF == null || doc == null) {
                JOptionPane.showMessageDialog(null, "Debe ingresar los datos (Tipo/Documento) para buscar");
            } else {
                objEmpleador.setTipDocEmp(tipDocF);
                objEmpleador.setDocEmp(doc);
                objEmpleador.bus();
                if (objEmpleador.datEmp.next() == true) {
                    cboTipDocEmp.setSelectedItem(objEmpleador.datEmp.getString(1));
                    txtDocEmp.setText(objEmpleador.datEmp.getString(2));
                    txtNomEmp.setText(objEmpleador.datEmp.getString(3));
                    txtAplEmp.setText(objEmpleador.datEmp.getString(4));
                    txtNitEmp.setText(objEmpleador.datEmp.getString(5));
                    txtNomEmpEmp.setText(objEmpleador.datEmp.getString(6));
                    txtCiuEmp.setText(objEmpleador.datEmp.getString(7));
                    txtDirEmp.setText(objEmpleador.datEmp.getString(8));
                    txtTelEmp.setText(objEmpleador.datEmp.getString(9));
                    txtCorEmp.setText(objEmpleador.datEmp.getString(10));
                    txtFecEmp.setText(objEmpleador.datEmp.getString(11));
                    //JOptionPane.showMessageDialog(null, "buscado");
                    btnAct.setEnabled(true);
                    btnBus.setEnabled(false);
                    this.txtT();
                    txtDocEmp.setEnabled(false);
                    cboTipDocEmp.setEnabled(false);
                } else {
                    JOptionPane.showMessageDialog(null, "El aprendiz con el documento" + " " + tipDocF + " " + doc + " " + "no existe");
                }

            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar el aprendiz" + e);
        }
    }
////////////////////////////////////EMPLEADOR////////////////////////////////////

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtDocEmp = new javax.swing.JTextField();
        cboTipDocEmp = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        txtNomEmp = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtAplEmp = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtTelEmp = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtCorEmp = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtNomEmpEmp = new javax.swing.JTextField();
        txtCiuEmp = new javax.swing.JTextField();
        btnNue = new javax.swing.JButton();
        btnGua = new javax.swing.JButton();
        btnBus = new javax.swing.JButton();
        btnAct = new javax.swing.JButton();
        btnReg = new javax.swing.JButton();
        txtNitEmp = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        txtDirEmp = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txtFecEmp = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("EMPLEADOR");
        setResizable(false);

        jLabel1.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("EMPLEADOR");

        jLabel2.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel2.setText("Documento:");

        cboTipDocEmp.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        cboTipDocEmp.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar...", "CC", "CE" }));

        jLabel3.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel3.setText("Nombre:");

        jLabel4.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel4.setText("Apellido:");

        jLabel5.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel5.setText("Telefono:");

        jLabel6.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel6.setText("Correo:");

        jLabel7.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel7.setText("Nit:");

        jLabel8.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel8.setText("Empresa:");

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

        jLabel10.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel10.setText("Direccion:");

        jLabel11.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel11.setText("Fecha creacion:");

        jLabel12.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel12.setText("Ciudad:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnNue, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnGua, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnBus, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnAct)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnReg, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(22, 22, 22)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING)))
                                    .addComponent(jLabel12, javax.swing.GroupLayout.Alignment.TRAILING))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                    .addComponent(txtDocEmp, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtNomEmp, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtAplEmp, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtTelEmp, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtCorEmp, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtNomEmpEmp, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtCiuEmp, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtNitEmp, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cboTipDocEmp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(jLabel11)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(txtFecEmp, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(jLabel10)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(txtDirEmp, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(42, 42, 42)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtDocEmp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(cboTipDocEmp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNomEmp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtAplEmp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTelEmp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCorEmp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNitEmp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNomEmpEmp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCiuEmp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtDirEmp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtFecEmp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11))
                .addGap(18, 21, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnReg)
                    .addComponent(btnNue)
                    .addComponent(btnGua)
                    .addComponent(btnBus)
                    .addComponent(btnAct))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegActionPerformed
        this.reg();
        this.reg();        // TODO add your handling code here:
    }//GEN-LAST:event_btnRegActionPerformed

    private void btnNueActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNueActionPerformed
        this.nue();        // TODO add your handling code here:
    }//GEN-LAST:event_btnNueActionPerformed

    private void btnGuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuaActionPerformed
        this.gua();        // TODO add your handling code here:
    }//GEN-LAST:event_btnGuaActionPerformed

    private void btnBusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBusActionPerformed
        this.bus();        // TODO add your handling code here:
    }//GEN-LAST:event_btnBusActionPerformed

    private void btnActActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActActionPerformed
        this.act();        // TODO add your handling code here:
    }//GEN-LAST:event_btnActActionPerformed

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
            java.util.logging.Logger.getLogger(frmEmpleador.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmEmpleador.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmEmpleador.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmEmpleador.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmEmpleador().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAct;
    private javax.swing.JButton btnBus;
    private javax.swing.JButton btnGua;
    private javax.swing.JButton btnNue;
    private javax.swing.JButton btnReg;
    private javax.swing.JComboBox<String> cboTipDocEmp;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JTextField txtAplEmp;
    private javax.swing.JTextField txtCiuEmp;
    private javax.swing.JTextField txtCorEmp;
    private javax.swing.JTextField txtDirEmp;
    private javax.swing.JTextField txtDocEmp;
    private javax.swing.JTextField txtFecEmp;
    private javax.swing.JTextField txtNitEmp;
    private javax.swing.JTextField txtNomEmp;
    private javax.swing.JTextField txtNomEmpEmp;
    private javax.swing.JTextField txtTelEmp;
    // End of variables declaration//GEN-END:variables
//#ILLULASTOR
}
