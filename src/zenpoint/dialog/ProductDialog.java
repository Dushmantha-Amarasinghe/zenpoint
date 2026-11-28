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
import zenpoint.validation.Validator;

public class ProductDialog extends javax.swing.JDialog {

    private final HashMap<String, Integer> categoriesMap;
    private final HashMap<String, Integer> brandMap;
    private final HashMap<String, Integer> statusMap;
    private final ProductManagePanel productManagePanel;

    public ProductDialog(java.awt.Frame parent,ProductManagePanel productManagePanel, boolean modal) {
        super(parent, modal);
        initComponents();
        this.categoriesMap = new HashMap<>();
        this.brandMap = new HashMap<>();
        this.statusMap = new HashMap<>();
        this.productManagePanel = productManagePanel;
        init();
        loadBrands();
        loadCategories();
        loadStatus();

    }

    private void init() {
        controlBtn.setFont(LoadFont.loadExo2(14, "plain"));
        controlBtn.putClientProperty(FlatClientProperties.STYLE, "arc: 10");
        jLabel1.setFont(LoadFont.loadExo2(18, "bold"));
        productNameLabel.setFont(LoadFont.loadExo2(14, "plain"));
        productNameTextfield.setFont(LoadFont.loadExo2(14, "plain"));
        productCategoryLabel.setFont(LoadFont.loadExo2(14, "plain"));
        CategoryCombo.setFont(LoadFont.loadExo2(14, "plain"));
        productBrand.setFont(LoadFont.loadExo2(14, "plain"));
        brandCombo.setFont(LoadFont.loadExo2(14, "plain"));
        productStatusLabel.setFont(LoadFont.loadExo2(14, "plain"));
        statusCombo.setFont(LoadFont.loadExo2(14, "plain"));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        controlBtn = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        productNameLabel = new javax.swing.JLabel();
        productCategoryLabel = new javax.swing.JLabel();
        productNameTextfield = new javax.swing.JTextField();
        CategoryCombo = new javax.swing.JComboBox<>();
        productBrand = new javax.swing.JLabel();
        productStatusLabel = new javax.swing.JLabel();
        brandCombo = new javax.swing.JComboBox<>();
        statusCombo = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("New Product");
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Exo 2", 1, 18)); // NOI18N
        jLabel1.setText("Add Product");

        controlBtn.setBackground(new java.awt.Color(51, 153, 255));
        controlBtn.setFont(new java.awt.Font("Exo 2", 1, 14)); // NOI18N
        controlBtn.setForeground(new java.awt.Color(255, 255, 255));
        controlBtn.setText("Add Product");
        controlBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                controlBtnActionPerformed(evt);
            }
        });

        jScrollPane2.setBorder(null);
        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new java.awt.GridLayout(4, 2, 5, 5));

        productNameLabel.setText("Product Name");
        jPanel3.add(productNameLabel);

        productCategoryLabel.setText("Product Category");
        jPanel3.add(productCategoryLabel);
        jPanel3.add(productNameTextfield);

        CategoryCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel3.add(CategoryCombo);

        productBrand.setText("Product Brand");
        jPanel3.add(productBrand);

        productStatusLabel.setText("Product Status");
        jPanel3.add(productStatusLabel);

        brandCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel3.add(brandCombo);

        statusCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel3.add(statusCombo);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, 485, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 69, Short.MAX_VALUE))
        );

        jScrollPane2.setViewportView(jPanel2);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(controlBtn))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jSeparator1))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addComponent(jSeparator2)
            .addComponent(jScrollPane2)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jScrollPane2)
                .addGap(0, 0, 0)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(controlBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void controlBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_controlBtnActionPerformed
        addProduct();
    }//GEN-LAST:event_controlBtnActionPerformed

    private void loadCategories() {
        try {
            ResultSet rs = MYSQL.executeSearch("SELECT * FROM `category`");

            Vector<String> categories = new Vector();
            categories.add("Select Categories");
            categoriesMap.put("Select category", 0);
            while (rs.next()) {
                String categoryName = rs.getString("cat_name");
                categoriesMap.put(categoryName, rs.getInt("cat_id"));
                categories.add(categoryName);
            }
            DefaultComboBoxModel dcm = new DefaultComboBoxModel(categories);
            CategoryCombo.setModel(dcm);
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    private void loadBrands() {
        try {
            ResultSet rs = MYSQL.executeSearch("SELECT * FROM `brand`");

            Vector<String> brands = new Vector();
            brands.add("Select Brand");
            brandMap.put("Select brand", 0);
            while (rs.next()) {
                String brandName = rs.getString("brand_name");
                brandMap.put(brandName, rs.getInt("brand_id"));
                brands.add(brandName);
            }
            DefaultComboBoxModel dcm = new DefaultComboBoxModel(brands);
            brandCombo.setModel(dcm);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadStatus() {
        Status[] status = Status.values();
        statusCombo.removeAllItems();
        for (Status s : status) {
            statusCombo.addItem(String.valueOf(s));
            statusMap.put(String.valueOf(s), s.getId());
        }
    }

    private void addProduct() {
        String productName = productNameTextfield.getText();
        int brandSelectedIndex = brandCombo.getSelectedIndex();
        int categorySelectedIndex = CategoryCombo.getSelectedIndex();

        if (!Validator.isInputFieldValid(productName)) {
            return;
        } else if (!Validator.isSelectedItemValid(brandSelectedIndex)) {
            return;
        } else if (!Validator.isSelectedItemValid(categorySelectedIndex)) {
            return;
        }

        String category = CategoryCombo.getItemAt(categorySelectedIndex);
        String brand = brandCombo.getItemAt(brandSelectedIndex);
        String status = String.valueOf(statusCombo.getSelectedItem());

        int categoryId = categoriesMap.get(category);
        int brandId = brandMap.get(brand);
        int statusId = statusMap.get(status);

        try {
            ResultSet rs = MYSQL.executeSearch("SELECT * FROM `product` WHERE `p_name` = ? AND `category_cat_id` = ? AND `brand_brand_id` = ? AND `status_status_id` = ?", productName, categoryId, brandId, statusId);

            if (rs.next()) {
                JOptionPane.showMessageDialog(null,
                        "This product is already exists!",
                        "Product Information Dialog",
                        JOptionPane.ERROR_MESSAGE);
            } else {
                MYSQL.executeIUD("INSERT INTO `product` (`p_name`,`brand_brand_id`,`category_cat_id`,`status_status_id`) VALUES (?, ?, ?, ?)", productName, brandId, categoryId, statusId);
                JOptionPane.showMessageDialog(null,
                        "New product added successfully",
                        "Product information Dialog",
                        JOptionPane.INFORMATION_MESSAGE);
                productManagePanel.RefreshProductTableData();
                productManagePanel.RefreshUserCards();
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
            java.util.logging.Logger.getLogger(ProductDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ProductDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ProductDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ProductDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
//        java.awt.EventQueue.invokeLater(new Runnable() {
//            public void run() {
//                ProductDialog dialog = new ProductDialog(new javax.swing.JFrame(), true);
//                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
//                    @Override
//                    public void windowClosing(java.awt.event.WindowEvent e) {
//                        System.exit(0);
//                    }
//                });
//                dialog.setVisible(true);
//            }
//        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> CategoryCombo;
    private javax.swing.JComboBox<String> brandCombo;
    private javax.swing.JButton controlBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JLabel productBrand;
    private javax.swing.JLabel productCategoryLabel;
    private javax.swing.JLabel productNameLabel;
    private javax.swing.JTextField productNameTextfield;
    private javax.swing.JLabel productStatusLabel;
    private javax.swing.JComboBox<String> statusCombo;
    // End of variables declaration//GEN-END:variables
}
