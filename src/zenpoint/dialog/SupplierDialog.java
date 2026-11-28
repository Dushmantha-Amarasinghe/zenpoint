package zenpoint.dialog;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.util.SwingUtils;
import java.awt.Label;
import java.util.HashMap;
import javax.swing.SwingUtilities;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import jdk.jfr.StackTrace;
import zenpoint.connection.MYSQL;
import zenpoint.entity.Status;
import zenpoint.fonts.LoadFont;
import zenpoint.panel.ProductManagePanel;
import zenpoint.panel.StockManagePanel;
import zenpoint.validation.Validator;

public class SupplierDialog extends javax.swing.JDialog {

    private final HashMap<String, Integer> categoriesMap;
    private final HashMap<String, Integer> brandMap;
    private final HashMap<String, Integer> statusMap;
    private final StockDialog stockDialog;

    public SupplierDialog(java.awt.Frame parent, StockDialog stockDialog, boolean modal) {
        super(parent, modal);
        initComponents();
        this.categoriesMap = new HashMap<>();
        this.brandMap = new HashMap<>();
        this.statusMap = new HashMap<>();
        this.stockDialog = stockDialog;
        init();
        loadStatus();

    }

    private void init() {
        controlBtn.setFont(LoadFont.loadExo2(14, "plain"));
        controlBtn.putClientProperty(FlatClientProperties.STYLE, "arc: 10");
        jLabel1.setFont(LoadFont.loadExo2(18, "bold"));
        supNameLabel.setFont(LoadFont.loadExo2(14, "plain"));
        supNameTextField.setFont(LoadFont.loadExo2(14, "plain"));
        emailLabel.setFont(LoadFont.loadExo2(14, "plain"));
        emailTextField.setFont(LoadFont.loadExo2(14, "plain"));
        mobileLabel.setFont(LoadFont.loadExo2(14, "plain"));
        mobileTextField.setFont(LoadFont.loadExo2(14, "plain"));
        SelectStatusLabel.setFont(LoadFont.loadExo2(14, "plain"));
        SelectStatusCombo.setFont(LoadFont.loadExo2(14, "plain"));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        controlBtn = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        supNameLabel = new javax.swing.JLabel();
        emailLabel = new javax.swing.JLabel();
        supNameTextField = new javax.swing.JTextField();
        emailTextField = new javax.swing.JTextField();
        mobileLabel = new javax.swing.JLabel();
        SelectStatusLabel = new javax.swing.JLabel();
        mobileTextField = new javax.swing.JTextField();
        SelectStatusCombo = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("New Product");
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(497, 348));

        jLabel1.setFont(new java.awt.Font("Exo 2", 1, 18)); // NOI18N
        jLabel1.setText("Add Supplier");

        controlBtn.setBackground(new java.awt.Color(51, 153, 255));
        controlBtn.setFont(new java.awt.Font("Exo 2", 1, 14)); // NOI18N
        controlBtn.setForeground(new java.awt.Color(255, 255, 255));
        controlBtn.setText("Add Supplier");
        controlBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                controlBtnActionPerformed(evt);
            }
        });

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new java.awt.GridLayout(4, 2, 5, 5));

        supNameLabel.setText("Supplier Name");
        jPanel5.add(supNameLabel);

        emailLabel.setText("Email");
        jPanel5.add(emailLabel);
        jPanel5.add(supNameTextField);
        jPanel5.add(emailTextField);

        mobileLabel.setText("Mobile");
        jPanel5.add(mobileLabel);

        SelectStatusLabel.setText("Status");
        jPanel5.add(SelectStatusLabel);
        jPanel5.add(mobileTextField);

        SelectStatusCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel5.add(SelectStatusCombo);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, 485, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 41, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 372, Short.MAX_VALUE)
                        .addComponent(controlBtn))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jSeparator1))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addComponent(jSeparator2)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(controlBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 324, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void controlBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_controlBtnActionPerformed
        addSupplier();
    }//GEN-LAST:event_controlBtnActionPerformed

    private void loadStatus() {
        Status[] status = Status.values();
        SelectStatusCombo.removeAllItems();
        for (Status s : status) {
            SelectStatusCombo.addItem(String.valueOf(s));
            statusMap.put(String.valueOf(s), s.getId());
        }
    }

    private void addSupplier() {
        String supplierName = supNameTextField.getText();
        String mobileNumber = mobileTextField.getText();
        String email = emailTextField.getText();

        if (!Validator.isInputFieldValid(supplierName)) {
            return;
        } else if (!Validator.isEmailValid(email)) {
            return;
        } else if (!Validator.isMobileValid(mobileNumber)) {
            return;
        }
        String status = String.valueOf(SelectStatusCombo.getSelectedItem());

        int statusId = statusMap.get(status);

        try {
            ResultSet rs = MYSQL.executeSearch("SELECT * FROM `suppliers` WHERE `mobile` = ? OR `email` = ?", mobileNumber, email);

            if (rs.next()) {
                JOptionPane.showMessageDialog(null,
                        "Same email  or mobile number already exsists!",
                        "Supplier Information Dialog",
                        JOptionPane.ERROR_MESSAGE);
            } else {
                MYSQL.executeIUD("INSERT INTO `suppliers` (`s_name`,`mobile`,`email`,`status_status_id`) VALUES (?, ?, ?, ?)", supplierName, mobileNumber, email, statusId);
                JOptionPane.showMessageDialog(null,
                        "New Supplier added successfully",
                        "Supplier information Dialog",
                        JOptionPane.INFORMATION_MESSAGE);
                stockDialog.refreshLoadSuppliers();
                this.dispose();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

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
            java.util.logging.Logger.getLogger(SupplierDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(SupplierDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(SupplierDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(SupplierDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> SelectStatusCombo;
    private javax.swing.JLabel SelectStatusLabel;
    private javax.swing.JButton controlBtn;
    private javax.swing.JLabel emailLabel;
    private javax.swing.JTextField emailTextField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JLabel mobileLabel;
    private javax.swing.JTextField mobileTextField;
    private javax.swing.JLabel supNameLabel;
    private javax.swing.JTextField supNameTextField;
    // End of variables declaration//GEN-END:variables
}
