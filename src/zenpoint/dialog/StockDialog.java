package zenpoint.dialog;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.util.SwingUtils;
import java.awt.Label;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashMap;
import javax.swing.SwingUtilities;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JFormattedTextField;
import javax.swing.JOptionPane;
import jdk.jfr.StackTrace;
import zenpoint.connection.MYSQL;
import zenpoint.entity.Status;
import zenpoint.fonts.LoadFont;
import zenpoint.panel.ProductManagePanel;
import zenpoint.panel.StockManagePanel;
import zenpoint.validation.Validator;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import java.awt.image.BufferedImage;
import javax.swing.ImageIcon;
import java.text.SimpleDateFormat;
import java.util.Date;

public class StockDialog extends javax.swing.JDialog {

    private final HashMap<String, Integer> productMap;
    private final HashMap<String, Integer> supplierMap;
    private final HashMap<String, Integer> statusMap;
    private final StockManagePanel stockManagePanel;

    public StockDialog(java.awt.Frame parent, StockManagePanel stockManagePanel, boolean modal) {
        super(parent, modal);
        initComponents();
        this.productMap = new HashMap<>();
        this.supplierMap = new HashMap<>();
        this.statusMap = stockManagePanel.getStatusMap();
        this.stockManagePanel = stockManagePanel;
        init();
        loadStatus();
        loadProducts();
        loadSuppliers();
        setNumberOnlyFields();

    }

    private void init() {
        controlBtn.setFont(LoadFont.loadExo2(14, "plain"));
        controlBtn.putClientProperty(FlatClientProperties.STYLE, "arc: 10");
        jLabel1.setFont(LoadFont.loadExo2(18, "bold"));
        barcodeLabel.setFont(LoadFont.loadExo2(14, "plain"));
        barcodeTextField.setFont(LoadFont.loadExo2(14, "plain"));
        buyPriceLabel.setFont(LoadFont.loadExo2(14, "plain"));
        buyPriceTextField.setFont(LoadFont.loadExo2(14, "plain"));
        sellPriceLabel.setFont(LoadFont.loadExo2(14, "plain"));
        sellPriceTextField.setFont(LoadFont.loadExo2(14, "plain"));
        qtyLabel.setFont(LoadFont.loadExo2(14, "plain"));
        qtyTextField.setFont(LoadFont.loadExo2(14, "plain"));
        SelectProductLabel.setFont(LoadFont.loadExo2(14, "plain"));
        SelectProductCombo.setFont(LoadFont.loadExo2(14, "plain"));
        SelectStatusLabel.setFont(LoadFont.loadExo2(14, "plain"));
        SelectStatusCombo.setFont(LoadFont.loadExo2(14, "plain"));
        SelectSupLabel.setFont(LoadFont.loadExo2(14, "plain"));
        SelectSupCombo.setFont(LoadFont.loadExo2(14, "plain"));
        AddNewSupBtn.setFont(LoadFont.loadExo2(14, "plain"));
        generateBarcode();

    }

    private void setNumberOnlyFields() {
        KeyAdapter numberKeyAdapter = new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!(Character.isDigit(c) || c == KeyEvent.VK_BACK_SPACE || c == KeyEvent.VK_DELETE)) {
                    e.consume();
                }
            }
        };

        barcodeTextField.addKeyListener(numberKeyAdapter);
        buyPriceTextField.addKeyListener(numberKeyAdapter);
        sellPriceTextField.addKeyListener(numberKeyAdapter);
    }
    
    
    private void generateBarcode() {
    String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
    String barcodeText = timestamp;


    barcodeTextField.setText(barcodeText);
    barcodeTextField.setEnabled(false);

    try {
        BitMatrix bitMatrix = new MultiFormatWriter().encode(
            barcodeText,
            BarcodeFormat.CODE_128,
            250, 80
        );
        BufferedImage barcodeImage = MatrixToImageWriter.toBufferedImage(bitMatrix);
        barcodeImageLabel.setIcon(new ImageIcon(barcodeImage));
    } catch (WriterException e) {
        JOptionPane.showMessageDialog(null, "Barcode generation failed.");
    }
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
        barcodeLabel = new javax.swing.JLabel();
        buyPriceLabel = new javax.swing.JLabel();
        barcodeTextField = new javax.swing.JTextField();
        buyPriceTextField = new javax.swing.JTextField();
        sellPriceLabel = new javax.swing.JLabel();
        qtyLabel = new javax.swing.JLabel();
        sellPriceTextField = new javax.swing.JTextField();
        qtyTextField = new javax.swing.JTextField();
        SelectProductLabel = new javax.swing.JLabel();
        SelectStatusLabel = new javax.swing.JLabel();
        SelectProductCombo = new javax.swing.JComboBox<>();
        SelectStatusCombo = new javax.swing.JComboBox<>();
        jPanel2 = new javax.swing.JPanel();
        SelectSupLabel = new javax.swing.JLabel();
        SelectSupCombo = new javax.swing.JComboBox<>();
        AddNewSupBtn = new javax.swing.JButton();
        barcodeImageLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("New Product");
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Exo 2", 1, 18)); // NOI18N
        jLabel1.setText("Add Stock");

        controlBtn.setBackground(new java.awt.Color(51, 153, 255));
        controlBtn.setFont(new java.awt.Font("Exo 2", 1, 14)); // NOI18N
        controlBtn.setForeground(new java.awt.Color(255, 255, 255));
        controlBtn.setText("Add Stock");
        controlBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                controlBtnActionPerformed(evt);
            }
        });

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new java.awt.GridLayout(6, 2, 5, 5));

        barcodeLabel.setText("Barcode");
        jPanel5.add(barcodeLabel);

        buyPriceLabel.setText("Buy Price");
        jPanel5.add(buyPriceLabel);
        jPanel5.add(barcodeTextField);
        jPanel5.add(buyPriceTextField);

        sellPriceLabel.setText("Sell Price");
        jPanel5.add(sellPriceLabel);

        qtyLabel.setText("Quantity");
        jPanel5.add(qtyLabel);
        jPanel5.add(sellPriceTextField);
        jPanel5.add(qtyTextField);

        SelectProductLabel.setText("Product");
        jPanel5.add(SelectProductLabel);

        SelectStatusLabel.setText("Status");
        jPanel5.add(SelectStatusLabel);

        SelectProductCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel5.add(SelectProductCombo);

        SelectStatusCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel5.add(SelectStatusCombo);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        SelectSupLabel.setText("Supplier");

        SelectSupCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        AddNewSupBtn.setText("Add New Supplier");
        AddNewSupBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddNewSupBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(SelectSupLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(SelectSupCombo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(AddNewSupBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(SelectSupLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(SelectSupCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(AddNewSupBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 43, Short.MAX_VALUE)
                .addContainerGap())
        );

        barcodeImageLabel.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 485, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(barcodeImageLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 262, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addComponent(barcodeImageLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 390, Short.MAX_VALUE)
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
                .addGap(18, 18, 18)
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

    private void AddNewSupBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddNewSupBtnActionPerformed
        SupplierDialog supplierDialog = new SupplierDialog(
                (java.awt.Frame) SwingUtilities.getWindowAncestor(this),
                StockDialog.this,
                true
        );
        supplierDialog.setLocationRelativeTo(this);
        supplierDialog.setVisible(true);
    }//GEN-LAST:event_AddNewSupBtnActionPerformed

    private void loadStatus() {
        Status[] status = Status.values();
        SelectStatusCombo.removeAllItems();
        for (Status s : status) {
            SelectStatusCombo.addItem(String.valueOf(s));
            statusMap.put(String.valueOf(s), s.getId());
        }
    }

    public void refreshLoadSuppliers() {
        loadSuppliers();
    }

    private void loadSuppliers() {
        try {
            ResultSet rs = MYSQL.executeSearch("SELECT * FROM `suppliers`");

            Vector<String> suppliers = new Vector();
            suppliers.add("Select Supplier");
            supplierMap.put("Select Supplier", 0);
            while (rs.next()) {
                String supplierName = rs.getString("s_name");
                supplierMap.put(supplierName, rs.getInt("supplier_id"));
                suppliers.add(supplierName);
            }
            DefaultComboBoxModel dcm = new DefaultComboBoxModel(suppliers);
            SelectSupCombo.setModel(dcm);

        } catch (SQLException ex) {
            Logger.getLogger(StockDialog.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void loadProducts() {
        try {
            ResultSet rs = MYSQL.executeSearch("SELECT * FROM `product`");

            Vector<String> products = new Vector();
            products.add("Select Product");
            productMap.put("Select Product", 0);
            while (rs.next()) {
                String productName = rs.getString("p_name");
                productMap.put(productName, rs.getInt("product_id"));
                products.add(productName);
            }
            DefaultComboBoxModel dcm = new DefaultComboBoxModel(products);
            SelectProductCombo.setModel(dcm);

        } catch (SQLException ex) {
            Logger.getLogger(StockDialog.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void addProduct() {
        String barcode = barcodeTextField.getText();
        String buyPrice = buyPriceTextField.getText();
        String SellPrice = sellPriceTextField.getText();
        String qty = qtyTextField.getText();

        int productSelectedIndex = SelectProductCombo.getSelectedIndex();
        int supplierSelectedIndex = SelectSupCombo.getSelectedIndex();

        if (!Validator.isBarcodeValid(barcode)) {
            return;
        } else if (!Validator.isPriceValid(buyPrice)) {
            return;
        } else if (!Validator.isPriceValid(SellPrice)) {
            return;
        } else if (!Validator.isQuantityValid(qty)) {
            return;
        }

        String product = SelectProductCombo.getItemAt(productSelectedIndex);
        String supplier = SelectSupCombo.getItemAt(supplierSelectedIndex);
        String status = String.valueOf(SelectStatusCombo.getSelectedItem());

        int supplierId = supplierMap.get(supplier);
        int productId = productMap.get(product);
        int statusId = statusMap.get(status);

        try {

            MYSQL.executeIUD("INSERT INTO `stock` (`barcode`,`buy_price`,`sell_price`,`qty`,`product_product_id`,`suppliers_supplier_id`,`status_status_id`) VALUES (?, ?, ?, ?, ?, ?, ?)", barcode, buyPrice, SellPrice, qty, productId, supplierId, statusId);
            JOptionPane.showMessageDialog(null,
                    "New stock added successfully",
                    "Stock information Dialog",
                    JOptionPane.INFORMATION_MESSAGE);
            stockManagePanel.RefreshStockTableData();
            stockManagePanel.RefreshUserCards();
            this.dispose();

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
            java.util.logging.Logger.getLogger(StockDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(StockDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(StockDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(StockDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
    private javax.swing.JButton AddNewSupBtn;
    private javax.swing.JComboBox<String> SelectProductCombo;
    private javax.swing.JLabel SelectProductLabel;
    private javax.swing.JComboBox<String> SelectStatusCombo;
    private javax.swing.JLabel SelectStatusLabel;
    private javax.swing.JComboBox<String> SelectSupCombo;
    private javax.swing.JLabel SelectSupLabel;
    private javax.swing.JLabel barcodeImageLabel;
    private javax.swing.JLabel barcodeLabel;
    private javax.swing.JTextField barcodeTextField;
    private javax.swing.JLabel buyPriceLabel;
    private javax.swing.JTextField buyPriceTextField;
    private javax.swing.JButton controlBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JLabel qtyLabel;
    private javax.swing.JTextField qtyTextField;
    private javax.swing.JLabel sellPriceLabel;
    private javax.swing.JTextField sellPriceTextField;
    // End of variables declaration//GEN-END:variables
}
