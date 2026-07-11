/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import java.sql.SQLException;
import java.time.LocalDate;
import javax.swing.JOptionPane;
import modelo.clsInstructor;

/**
 *
 * @author spinz
 */
public class frmInstructor extends javax.swing.JFrame {

    /**
     * Creates new form frmInstructor
     */
    public frmInstructor() {
        initComponents();
        this.txtF();
        btnAct.setEnabled(false);
        btnGua.setEnabled(false);
    }
    clsInstructor objInstructor = new clsInstructor();
///////////////////////////////////INSTRUCTOR///////////////////////////////////

    public void lim() {//limpiar texto
        txtAplIns.setText(null);
        txtCorIns.setText(null);
        txtDocIns.setText(null);
        txtEspIns.setText(null);
        txtFecIns.setText(null);
        txtNomIns.setText(null);
        txtTelIns.setText(null);
        cboTipDocIns.setSelectedIndex(0);
        cboTipIns.setSelectedIndex(0);
    }

    public void txtF() {//Texto no editable
        txtAplIns.setEnabled(false);
        txtCorIns.setEnabled(false);
        txtDocIns.setEnabled(false);
        txtFecIns.setEnabled(false);
        txtEspIns.setEnabled(false);
        txtNomIns.setEnabled(false);
        txtTelIns.setEnabled(false);
        cboTipDocIns.setEnabled(false);
        cboTipIns.setEnabled(false);
    }

    public void txtT() {//Texto editable
        txtAplIns.setEnabled(true);
        txtCorIns.setEnabled(true);
        txtDocIns.setEnabled(true);
        txtEspIns.setEnabled(true);
        txtNomIns.setEnabled(true);
        txtTelIns.setEnabled(true);
        cboTipDocIns.setEnabled(true);
        cboTipIns.setEnabled(true);
    }

    public void nue() {//Nuevo formulario
        this.txtT();
        this.lim();
        txtFecIns.setText(LocalDate.now().toString());
        btnNue.setEnabled(false);
        btnAct.setEnabled(false);
        btnGua.setEnabled(true);
        btnBus.setEnabled(true);
    }

    public void reg() {
        frmIndex objIndex = new frmIndex();
        objIndex.setVisible(true);
        this.dispose();
    }

    public boolean cap() {//Capturar informacion
        if (txtDocIns.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el documento");
            return false;
        } else if (cboTipDocIns.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(null, "Ingrese el tipo de documento");
            return false;
        } else if (txtNomIns.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el nombre");
            return false;
        } else if (txtAplIns.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el apellido");
            return false;
        } else if (txtTelIns.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el telefono");
            return false;
        } else if (txtCorIns.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese el correo");
            return false;
        } else if (cboTipIns.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(null, "Ingrese el tipo de instructor");
            return false;
        } else if (txtEspIns.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese la especialidad");
            return false;
        } else if (txtFecIns.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese la fecha");
            return false;
        } else {
            objInstructor.setDocIns(txtDocIns.getText());
            objInstructor.setTipDocIns(cboTipDocIns.getSelectedItem().toString());
            objInstructor.setNomIns(txtNomIns.getText());
            objInstructor.setAplIns(txtAplIns.getText());
            objInstructor.setTelIns(txtTelIns.getText());
            objInstructor.setCorIns(txtCorIns.getText());
            objInstructor.setTipIns(cboTipIns.getSelectedItem().toString());
            objInstructor.setEspIns(txtEspIns.getText());
            objInstructor.setFecIns(LocalDate.parse(txtFecIns.getText()));
            return true;
        }
    }

    public void gua() {//Guardar informacion
        if (this.cap() == true) {
            if (objInstructor.gua() == true) {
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
            if (objInstructor.act() == true) {
                txtFecIns.setText(LocalDate.now().toString());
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
                objInstructor.setTipDocIns(tipDocF);
                objInstructor.setDocIns(doc);
                objInstructor.bus();
                if (objInstructor.datIns.next() == true) {
                    cboTipDocIns.setSelectedItem(objInstructor.datIns.getString(1));
                    txtDocIns.setText(objInstructor.datIns.getString(2));
                    cboTipIns.setSelectedItem(objInstructor.datIns.getString(3));
                    txtEspIns.setText(objInstructor.datIns.getString(4));
                    txtNomIns.setText(objInstructor.datIns.getString(5));
                    txtAplIns.setText(objInstructor.datIns.getString(6));
                    txtTelIns.setText(objInstructor.datIns.getString(7));
                    txtCorIns.setText(objInstructor.datIns.getString(8));
                    txtFecIns.setText(objInstructor.datIns.getString(9));
                    //JOptionPane.showMessageDialog(null, "buscado");
                    btnAct.setEnabled(true);
                    btnBus.setEnabled(false);
                    this.txtT();
                    txtDocIns.setEnabled(false);
                    cboTipDocIns.setEnabled(false);
                } else {
                    JOptionPane.showMessageDialog(null, "El instructor con el documento " + tipDocF + " " + doc + " no existe");
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar el instructor" + e);
        }

    }
///////////////////////////////////INSTRUCTOR///////////////////////////////////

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
        txtDocIns = new javax.swing.JTextField();
        cboTipDocIns = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        txtNomIns = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtAplIns = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtTelIns = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtCorIns = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        cboTipIns = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        txtEspIns = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        txtFecIns = new javax.swing.JTextField();
        btnNue = new javax.swing.JButton();
        btnGua = new javax.swing.JButton();
        btnBus = new javax.swing.JButton();
        btnAct = new javax.swing.JButton();
        btnReg = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("INSTRUCTOR");
        setResizable(false);

        jLabel1.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("INSTRUCTOR");

        jLabel2.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel2.setText("Documento:");

        cboTipDocIns.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar...", "CC", "CE" }));

        jLabel3.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel3.setText("Nombre:");

        jLabel4.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel4.setText("Apellido:");

        jLabel5.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel5.setText("Telefono:");

        jLabel6.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel6.setText("Correo:");

        jLabel7.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel7.setText("Tipo:");

        cboTipIns.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar...", "Planta", "Tecnico" }));

        jLabel8.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel8.setText("Especialidad:");

        jLabel9.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel9.setText("Fecha creacion:");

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
                            .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                            .addComponent(txtDocIns, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNomIns, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtAplIns, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTelIns, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtCorIns, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cboTipIns, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtEspIns, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtFecIns, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cboTipDocIns, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                    .addComponent(txtDocIns, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(cboTipDocIns, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNomIns, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtAplIns, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTelIns, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCorIns, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboTipIns, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8)
                    .addComponent(txtEspIns, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtFecIns, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, 21, Short.MAX_VALUE)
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
            java.util.logging.Logger.getLogger(frmInstructor.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmInstructor.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmInstructor.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmInstructor.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmInstructor().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAct;
    private javax.swing.JButton btnBus;
    private javax.swing.JButton btnGua;
    private javax.swing.JButton btnNue;
    private javax.swing.JButton btnReg;
    private javax.swing.JComboBox<String> cboTipDocIns;
    private javax.swing.JComboBox<String> cboTipIns;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JTextField txtAplIns;
    private javax.swing.JTextField txtCorIns;
    private javax.swing.JTextField txtDocIns;
    private javax.swing.JTextField txtEspIns;
    private javax.swing.JTextField txtFecIns;
    private javax.swing.JTextField txtNomIns;
    private javax.swing.JTextField txtTelIns;
    // End of variables declaration//GEN-END:variables
//#ILLULASTOR
}
