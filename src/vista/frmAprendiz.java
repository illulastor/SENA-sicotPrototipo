/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import java.sql.SQLException;
import java.time.LocalDate;
import javax.swing.JOptionPane;
import modelo.clsAprendiz;

/**
 *
 * @author spinz
 */
public class frmAprendiz extends javax.swing.JFrame {

    /**
     * Creates new form frmAprendiz
     */
    public frmAprendiz() {
        initComponents();
        this.txtF();
        btnAct.setEnabled(false);
        btnGua.setEnabled(false);
    }
    clsAprendiz objAprendiz = new clsAprendiz();
////////////////////////////////////APRENDIZ////////////////////////////////////

    public void lim() {//limpiar texto
        txtAplApr.setText(null);
        txtCorApr.setText(null);
        txtDocApr.setText(null);
        txtFecApr.setText(null);
        txtNomApr.setText(null);
        txtTelApr.setText(null);
        cboTipDocApr.setSelectedIndex(0);
    }

    public void txtF() {//Texto no editable
        txtAplApr.setEnabled(false);
        txtCorApr.setEnabled(false);
        txtDocApr.setEnabled(false);
        txtFecApr.setEnabled(false);
        txtNomApr.setEnabled(false);
        txtTelApr.setEnabled(false);
        cboTipDocApr.setEnabled(false);
    }

    public void txtT() {//Texto editable
        txtAplApr.setEnabled(true);
        txtCorApr.setEnabled(true);
        txtDocApr.setEnabled(true);
        txtNomApr.setEnabled(true);
        txtTelApr.setEnabled(true);
        cboTipDocApr.setEnabled(true);
    }

    public void nue() {//Nuevo formulario
        this.txtT();
        this.lim();
        txtFecApr.setText(LocalDate.now().toString());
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
        if (txtDocApr.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el documento");
            return false;
        } else if (cboTipDocApr.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(null, "Ingrese el tipo de documento");
            return false;
        } else if (txtNomApr.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el nombre");
            return false;
        } else if (txtAplApr.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el apellido");
            return false;
        } else if (txtTelApr.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el telefono");
            return false;
        } else if (txtCorApr.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el correo");
            return false;
        } else if (txtFecApr.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese la fecha");
            return false;
        } else {
            objAprendiz.setDocApr(txtDocApr.getText());
            objAprendiz.setTipDocApr(cboTipDocApr.getSelectedItem().toString());
            objAprendiz.setNomApr(txtNomApr.getText());
            objAprendiz.setAplApr(txtAplApr.getText());
            objAprendiz.setTelApr(txtTelApr.getText());
            objAprendiz.setCorApr(txtCorApr.getText());
            objAprendiz.setFecApr(LocalDate.parse(txtFecApr.getText()));
            return true;
        }
    }

    public void gua() {//Guardar informacion
        if (this.cap() == true) {
            if (objAprendiz.gua() == true) {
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
            if (objAprendiz.act() == true) {
                txtFecApr.setText(LocalDate.now().toString());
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
            String[] tipDocFI = {"TI", "CC", "CE"};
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
                objAprendiz.setTipDocApr(tipDocF);
                objAprendiz.setDocApr(doc);
                objAprendiz.bus();
                if (objAprendiz.datApe.next() == true) {
                    cboTipDocApr.setSelectedItem(objAprendiz.datApe.getString(1));
                    txtDocApr.setText(objAprendiz.datApe.getString(2));
                    txtNomApr.setText(objAprendiz.datApe.getString(3));
                    txtAplApr.setText(objAprendiz.datApe.getString(4));
                    txtTelApr.setText(objAprendiz.datApe.getString(5));
                    txtCorApr.setText(objAprendiz.datApe.getString(6));
                    txtFecApr.setText(objAprendiz.datApe.getString(7));
                    //JOptionPane.showMessageDialog(null, "buscado");
                    btnAct.setEnabled(true);
                    btnBus.setEnabled(false);
                    this.txtT();
                    txtDocApr.setEnabled(false);
                    cboTipDocApr.setEnabled(false);
                } else {
                    JOptionPane.showMessageDialog(null, "El aprendiz con el documento " + tipDocF + " " + doc + " no existe");
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar el aprendiz" + e);
        }

    }
////////////////////////////////////APRENDIZ////////////////////////////////////

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        cboTipDocApr = new javax.swing.JComboBox<>();
        txtDocApr = new javax.swing.JTextField();
        txtAplApr = new javax.swing.JTextField();
        txtNomApr = new javax.swing.JTextField();
        txtTelApr = new javax.swing.JTextField();
        txtCorApr = new javax.swing.JTextField();
        btnNue = new javax.swing.JButton();
        btnGua = new javax.swing.JButton();
        btnBus = new javax.swing.JButton();
        btnAct = new javax.swing.JButton();
        btnReg = new javax.swing.JButton();
        txtFecApr = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("APRENDIZ");
        setResizable(false);

        jLabel1.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("APRENDIZ");

        cboTipDocApr.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        cboTipDocApr.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar...", "TI", "CC", "CE" }));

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

        txtFecApr.setEnabled(false);

        jLabel2.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel2.setText("Documento:");

        jLabel3.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel3.setText("Nombre:");

        jLabel4.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel4.setText("Apellido:");

        jLabel5.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel5.setText("Telefono:");

        jLabel6.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel6.setText("Correo:");

        jLabel8.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel8.setText("Fecha Creacion:");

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
                            .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                                    .addComponent(txtDocApr, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtNomApr, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtAplApr, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtTelApr, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtCorApr, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cboTipDocApr, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txtFecApr, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                    .addComponent(txtDocApr, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(cboTipDocApr, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNomApr, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtAplApr, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTelApr, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCorApr, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtFecApr, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8))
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
        this.reg();        // TODO add your handling code here:
    }//GEN-LAST:event_btnRegActionPerformed

    private void btnNueActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNueActionPerformed
        this.nue();        // TODO add your handling code here:
    }//GEN-LAST:event_btnNueActionPerformed

    private void btnGuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuaActionPerformed
        this.gua();        // TODO add your handling code here:
    }//GEN-LAST:event_btnGuaActionPerformed

    private void btnActActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActActionPerformed
        this.act();        // TODO add your handling code here:
    }//GEN-LAST:event_btnActActionPerformed

    private void btnBusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBusActionPerformed
        this.bus();        // TODO add your handling code here:
    }//GEN-LAST:event_btnBusActionPerformed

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
            java.util.logging.Logger.getLogger(frmAprendiz.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmAprendiz.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmAprendiz.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmAprendiz.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmAprendiz().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAct;
    private javax.swing.JButton btnBus;
    private javax.swing.JButton btnGua;
    private javax.swing.JButton btnNue;
    private javax.swing.JButton btnReg;
    private javax.swing.JComboBox<String> cboTipDocApr;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JTextField txtAplApr;
    private javax.swing.JTextField txtCorApr;
    private javax.swing.JTextField txtDocApr;
    private javax.swing.JTextField txtFecApr;
    private javax.swing.JTextField txtNomApr;
    private javax.swing.JTextField txtTelApr;
    // End of variables declaration//GEN-END:variables
//#ILLULASTOR
}
