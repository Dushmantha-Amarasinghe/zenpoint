package zenpoint.panel;

import com.formdev.flatlaf.FlatClientProperties;
import com.mysql.cj.protocol.Resultset;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import zenpoint.connection.MYSQL;
import zenpoint.fonts.LoadFont;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Vector;
import java.util.logging.Level;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRTableModelDataSource;
import net.sf.jasperreports.view.JasperViewer;
import zenpoint.logger.Loggers;

public class BillingPanel extends javax.swing.JPanel {

    private final DashboardPanel dashboard;
    private int selectedQty;
    private int selectedStockId;
    private int selectedBillStockId;
    private int payAmount;
    private float totalPrice;
    private HashMap<Integer, Integer> billMap;

    public BillingPanel(DashboardPanel dashboard) {
        initComponents();
        updateDesign();
        billMap = new HashMap<>();
        this.dashboard = dashboard;
        barcodeListener();
        selectProductRowListener();
        searchProductTableLoad("");
        selectBillRowListener();
        setNumberOnlyFields();
        BalanceCal();
        qtyaddRowListener();

    }

    public void updateDesign() {
        jLabel1.setFont(LoadFont.loadExo2(20, "plain"));
        jLabel2.setFont(LoadFont.loadExo2(14, "plain"));
        jLabel3.setFont(LoadFont.loadExo2(14, "plain"));
        jLabel4.setFont(LoadFont.loadExo2(14, "plain"));
        jLabel5.setFont(LoadFont.loadExo2(14, "plain"));
        jLabel6.setFont(LoadFont.loadExo2(24, "plain"));
        totalPriceLabel.setFont(LoadFont.loadExo2(24, "plain"));
        jLabel8.setFont(LoadFont.loadExo2(14, "plain"));
        jLabel9.setFont(LoadFont.loadExo2(24, "plain"));
        balancePriceLabel.setFont(LoadFont.loadExo2(24, "plain"));
        jLabel11.setFont(LoadFont.loadExo2(24, "plain"));
        jLabel10.setFont(LoadFont.loadExo2(24, "plain"));
        jLabel14.setFont(LoadFont.loadExo2(24, "plain"));

        barcodeTextField.setFont(LoadFont.loadExo2(14, "plain"));
        ProductNameTextField.setFont(LoadFont.loadExo2(14, "plain"));
        BrandNameTextField.setFont(LoadFont.loadExo2(14, "plain"));
        CategoryNameTextField.setFont(LoadFont.loadExo2(14, "plain"));
        QtyTextField.setFont(LoadFont.loadExo2(14, "plain"));
        payAmountTextField.setFont(LoadFont.loadExo2(24, "plain"));
        AddProductBtn.setFont(LoadFont.loadExo2(14, "plain"));
        BillingTable.setFont(LoadFont.loadExo2(14, "plain"));
        ProductSearchTable.setFont(LoadFont.loadExo2(14, "plain"));

        ProductSearchTable.putClientProperty(FlatClientProperties.STYLE, ""
                + "showHorizontalLines:true;"
                + "showVerticalLines:true;"
                + "selectionBackground:$Table.selectionBackground;"
                + "selectionForeground:$Table.selectionForeground;"
                + "rowHeight:30;");

        BillingTable.putClientProperty(FlatClientProperties.STYLE, ""
                + "showHorizontalLines:true;"
                + "showVerticalLines:true;"
                + "selectionBackground:$Table.selectionBackground;"
                + "selectionForeground:$Table.selectionForeground;"
                + "rowHeight:30;");
        JTableHeader Pheader = ProductSearchTable.getTableHeader();
        Pheader.setFont(LoadFont.loadExo2(14, "bold"));
        JTableHeader Bheader = BillingTable.getTableHeader();
        Bheader.setFont(LoadFont.loadExo2(14, "bold"));

        DefaultTableCellRenderer cellRender = new DefaultTableCellRenderer();
        cellRender.setHorizontalAlignment(JLabel.CENTER);
        ProductSearchTable.setDefaultRenderer(Object.class, cellRender);
        BillingTable.setDefaultRenderer(Object.class, cellRender);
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
        QtyTextField.addKeyListener(numberKeyAdapter);
        payAmountTextField.addKeyListener(numberKeyAdapter);
    }

    private void barcodeListener() {
        barcodeTextField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                searchProductTableLoad(barcodeTextField.getText());
            }

        });
    }

    private void searchProductTableLoad(String typedText) {
        try {
            ResultSet rs = MYSQL.executeSearch("SELECT * FROM `stock` INNER JOIN `product` ON `stock`.product_product_id = `product`.product_id "
                    + "INNER JOIN `suppliers` ON `stock`.suppliers_supplier_id = `suppliers`.supplier_id "
                    + "INNER JOIN `status` ON `stock`.status_status_id = `status`.status_id WHERE `stock`.`status_status_id` = '1' AND `barcode` LIKE ?", typedText + "%");

            DefaultTableModel dtm = (DefaultTableModel) ProductSearchTable.getModel();
            dtm.setRowCount(0);

            while (rs.next()) {
                Vector<String> v = new Vector();

                String stock_id = rs.getString("stock_id");
                String p_name = rs.getString("p_name");
                String barcode = rs.getString("barcode");
                String s_price = rs.getString("sell_price");
                String qty = rs.getString("qty");
                v.add(stock_id);
                v.add(p_name);
                v.add(barcode);
                v.add(s_price);
                v.add(qty);
                dtm.addRow(v);
            }
        } catch (SQLException e) {
            Loggers.logger.log(Level.SEVERE, e.toString());
        }
    }

    private void selectProductRowListener() {
        ProductSearchTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                selectProductRow();
            }
        });
    }

    private void selectProductRow() {
        int rowIndex = ProductSearchTable.getSelectedRow();
        if (rowIndex != -1) {
            String stockId = ProductSearchTable.getValueAt(rowIndex, 0).toString();
            try {
                ResultSet rs = MYSQL.executeSearch("SELECT * FROM `stock` INNER JOIN `product` ON `stock`.product_product_id = `product`.product_id "
                        + "            INNER JOIN `suppliers` ON `stock`.suppliers_supplier_id = `suppliers`.supplier_id "
                        + "            INNER JOIN `status` ON `stock`.status_status_id = `status`.status_id "
                        + "INNER JOIN `brand` ON `product`.brand_brand_id = `brand`.brand_id "
                        + "INNER JOIN `category` ON `category`.cat_id = `product`.category_cat_id "
                        + "WHERE `stock`.`status_status_id` = '1' AND `stock_id` = ?", stockId);

                if (rs.next()) {

                    String p_name = rs.getString("p_name");
                    String barcode = rs.getString("barcode");
                    String brand = rs.getString("brand_name");
                    String category = rs.getString("cat_name");
                    selectedQty = rs.getInt("qty");
                    selectedStockId = rs.getInt("stock_id");

                    ProductNameTextField.setText(p_name);
                    barcodeTextField.setText(barcode);
                    BrandNameTextField.setText(brand);
                    CategoryNameTextField.setText(category);

                }
                QtyTextField.requestFocusInWindow();
                AddProductBtn.setEnabled(true);
            } catch (SQLException e) {
                Loggers.logger.log(Level.SEVERE, e.toString());
            }
        } else {
            AddProductBtn.setEnabled(false);
        }
    }

    private void selectBillRowListener() {
        BillingTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                selectBillRow();
            }
        });
    }

    private void selectBillRow() {
        int rowIndex = BillingTable.getSelectedRow();
        if (rowIndex != -1) {
            String stockId = BillingTable.getValueAt(rowIndex, 0).toString();
            RemoveProductBtn.setEnabled(true);

            try {
                selectedBillStockId = Integer.parseInt(stockId.trim());
            } catch (NumberFormatException e) {
                Loggers.logger.log(Level.SEVERE, e.toString());
            }
        } else {
            RemoveProductBtn.setEnabled(false);
        }
    }

    private void BalanceCal() {
        payAmountTextField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (payAmountTextField.getText().trim().isBlank()) {
                    JOptionPane.showMessageDialog(null,
                            "Enter Pay Amount!",
                            "Balance information Dialog",
                            JOptionPane.ERROR_MESSAGE);
                } else {
                    try {
                        payAmount = Integer.parseInt(payAmountTextField.getText().trim());

                        if (payAmount != 0) {
                            if (payAmount >= totalPrice) {
                                float balance = payAmount - totalPrice;
                                balancePriceLabel.setText(balance + "/=");
                                Paybtn.setEnabled(true);
                            } else {
                                JOptionPane.showMessageDialog(null,
                                        "Pay Amount is not enough!",
                                        "Balance information Dialog",
                                        JOptionPane.ERROR_MESSAGE);
                            }
                        } else {
                            JOptionPane.showMessageDialog(null,
                                    "Enter Pay Amount!",
                                    "Balance information Dialog",
                                    JOptionPane.ERROR_MESSAGE);
                        }
                    } catch (NumberFormatException ex) {
                        Loggers.logger.log(Level.SEVERE, ex.toString());
                    }
                }

            }
        });
    }

    private void addRowToBill() {
        if (selectedStockId != 0) {
            try {
                if (QtyTextField.getText().trim().isBlank()) {
                    JOptionPane.showMessageDialog(null,
                            "Enter Quantity!",
                            "Product Add information Dialog",
                            JOptionPane.ERROR_MESSAGE);
                } else {
                    int qty = Integer.parseInt(QtyTextField.getText().trim());
                    if (selectedQty >= qty && qty != 0) {
                        DefaultTableModel dtm = (DefaultTableModel) BillingTable.getModel();
                        try {
                            Vector<String> row = new Vector();
                            ResultSet rs = MYSQL.executeSearch("SELECT * FROM `stock` INNER JOIN `product` ON `stock`.product_product_id = `product`.product_id "
                                    + "            INNER JOIN `suppliers` ON `stock`.suppliers_supplier_id = `suppliers`.supplier_id "
                                    + "            INNER JOIN `status` ON `stock`.status_status_id = `status`.status_id "
                                    + "INNER JOIN `brand` ON `product`.brand_brand_id = `brand`.brand_id "
                                    + "INNER JOIN `category` ON `category`.cat_id = `product`.category_cat_id "
                                    + "WHERE `stock`.`status_status_id` = '1' AND `stock_id` = ?", selectedStockId);

                            if (rs.next()) {

                                String p_name = rs.getString("p_name");
                                String barcode = rs.getString("barcode");
                                String sellingPrice = rs.getString("sell_price");
                                int stockId = rs.getInt("stock_id");
                                Float total = qty * Float.parseFloat(sellingPrice.trim());

                                row.add(String.valueOf(stockId));
                                row.add(p_name);
                                row.add(sellingPrice);
                                row.add(barcode);
                                row.add(String.valueOf(qty));
                                row.add(String.valueOf(total));
                                dtm.addRow(row);
                                totalPrice = totalPrice + total;
                                totalPriceLabel.setText(totalPrice + "/=");
                                billMap.put(stockId, qty);
                                Paybtn.setEnabled(false);
                                balancePriceLabel.setText("0/=");
                                payAmountTextField.setText("");

                            }
                            AddProductBtn.setEnabled(false);
                            selectedQty = 0;
                            selectedStockId = 0;
                            barcodeTextField.setText("");
                            ProductNameTextField.setText("");
                            BrandNameTextField.setText("");
                            CategoryNameTextField.setText("");
                            QtyTextField.setText("");
                            ProductSearchTable.clearSelection();
                            payAmountTextField.requestFocusInWindow();
                        } catch (SQLException e) {
                            Loggers.logger.log(Level.SEVERE, e.toString());
                        }
                    } else {
                        JOptionPane.showMessageDialog(null,
                                "Quantity not in range!",
                                "Product Add information Dialog",
                                JOptionPane.ERROR_MESSAGE);
                    }
                }

            } catch (NumberFormatException e) {
                Loggers.logger.log(Level.SEVERE, e.toString());
            }

        } else {
            JOptionPane.showMessageDialog(null,
                    "No selected row found!",
                    "Product Add information Dialog",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void qtyaddRowListener() {
        QtyTextField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (AddProductBtn.isEnabled()) {
                    addRowToBill();
                }
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        BillingTable = new javax.swing.JTable();
        jLabel14 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        ProductSearchTable = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        barcodeTextField = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        ProductNameTextField = new javax.swing.JTextField();
        BrandNameTextField = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        CategoryNameTextField = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        AddProductBtn = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        RemoveProductBtn = new javax.swing.JButton();
        QtyTextField = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        totalPriceLabel = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        balancePriceLabel = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        payAmountTextField = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        Paybtn = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(908, 631));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel10.setText("Billing");

        BillingTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Stock ID", "Product Name", "Price", "SKU No", "Quantity", "Total"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(BillingTable);

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel14.setText("Manual Product Search");

        ProductSearchTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Stock ID", "Product Name", "Barcode", "Price", "Quantity"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(ProductSearchTable);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 663, Short.MAX_VALUE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel10)
                            .addComponent(jLabel14))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane2))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel14)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 256, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setText("Manual Product Add");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("Barcode Number");

        barcodeTextField.setToolTipText("");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("Product Name");

        BrandNameTextField.setEnabled(false);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("Brand Name");

        CategoryNameTextField.setEnabled(false);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setText("Category Name");

        AddProductBtn.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        AddProductBtn.setText("Add Product");
        AddProductBtn.setEnabled(false);
        AddProductBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddProductBtnActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel8.setText("Quantity");

        RemoveProductBtn.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        RemoveProductBtn.setText("Remove Product");
        RemoveProductBtn.setEnabled(false);
        RemoveProductBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RemoveProductBtnActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(72, 202, 228));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Total :");

        totalPriceLabel.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        totalPriceLabel.setForeground(new java.awt.Color(255, 255, 255));
        totalPriceLabel.setText("0/=");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Balance :");

        balancePriceLabel.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        balancePriceLabel.setForeground(new java.awt.Color(255, 255, 255));
        balancePriceLabel.setText("0/=");

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        payAmountTextField.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        payAmountTextField.setForeground(new java.awt.Color(51, 51, 51));
        payAmountTextField.setHorizontalAlignment(javax.swing.JTextField.RIGHT);

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel9.setText("Pay Amount");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(payAmountTextField))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(payAmountTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(totalPriceLabel))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(balancePriceLabel)))
                .addContainerGap())
            .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(totalPriceLabel))
                .addGap(18, 18, 18)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(balancePriceLabel))
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(ProductNameTextField)
                            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(BrandNameTextField, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(CategoryNameTextField, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(barcodeTextField, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(QtyTextField, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(AddProductBtn, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(RemoveProductBtn, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 234, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(barcodeTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ProductNameTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BrandNameTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(CategoryNameTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(QtyTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(AddProductBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(RemoveProductBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 24, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        Paybtn.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        Paybtn.setText("PAY");
        Paybtn.setEnabled(false);
        Paybtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PaybtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(Paybtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Paybtn, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void AddProductBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddProductBtnActionPerformed
        addRowToBill();
    }//GEN-LAST:event_AddProductBtnActionPerformed

    private void RemoveProductBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RemoveProductBtnActionPerformed
        if (selectedBillStockId != 0) {
            DefaultTableModel dtm = (DefaultTableModel) BillingTable.getModel();

            // Loop through the table to find the row with matching stock_id
            for (int i = 0; i < dtm.getRowCount(); i++) {
                int stockIdInRow = Integer.parseInt(dtm.getValueAt(i, 0).toString()); // assuming column 0 is stock_id
                if (stockIdInRow == selectedBillStockId) {
                    // Subtract the total of that row from the totalPrice
                    float rowTotal = Float.parseFloat(dtm.getValueAt(i, 5).toString()); // assuming column 5 is total
                    totalPrice -= rowTotal;
                    totalPriceLabel.setText(totalPrice + "/=");
                    Paybtn.setEnabled(false);
                    balancePriceLabel.setText("0/=");
                    payAmountTextField.setText("");

                    // Remove the row from table and from map
                    dtm.removeRow(i);
                    billMap.remove(selectedBillStockId);
                    selectedBillStockId = 0;

                    // Optionally deselect all
                    BillingTable.clearSelection();

                    break;
                }
            }
            RemoveProductBtn.setEnabled(false);
        } else {
            JOptionPane.showMessageDialog(null,
                    "No selected product to remove!",
                    "Remove Product Dialog",
                    JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_RemoveProductBtnActionPerformed

    private void generateBill(String invoiceId) {
        try {

            String invoID = invoiceId;
            String date = null;
            String uName = null;
            double payAmount = 0;
            double subTotal = 0;
            double balance = 0;

            ResultSet rs1 = MYSQL.executeSearch("SELECT * FROM `bill_receipts` INNER JOIN `user` ON `bill_receipts`.user_user_id = `user`.user_id WHERE `bill_receipts`.invoice_id = ?", invoiceId);
            ResultSet rs2 = MYSQL.executeSearch("SELECT * FROM `bill_receipts` INNER JOIN `bill_items` ON `bill_receipts`.invoice_id = `bill_items`.bill_receipts_invoice_id "
                    + "INNER JOIN `stock` ON `bill_items`.stock_stock_id = `stock`.stock_id INNER JOIN `product` ON `stock`.product_product_id = `product`.product_id WHERE `bill_receipts`.invoice_id = ?", invoiceId);

            
            Vector<Vector> data = new Vector();
            Vector<String> headers = new Vector();
            headers.add("Product Name");
            headers.add("Quantity");
            headers.add("Price");
            headers.add("Total");
            JTable tempBillTable = new JTable();
            

            if (rs1.next()) {
                date = rs1.getString("bill_created_date");
                uName = rs1.getString("u_name");
                payAmount = rs1.getDouble("pay_amount");
                
                while (rs2.next()) {
                    Vector<String> row = new Vector();

                    int qty = rs2.getInt("bill_items.qty");
                    double price = rs2.getDouble("sell_price");
                    double total = qty * price;
                    subTotal = subTotal + total;
                    String productName = rs2.getString("p_name");
                    row.add(productName);
                    row.add(String.valueOf(qty));
                    row.add(String.valueOf(price));
                    row.add(String.valueOf(total));
                    data.add(row);

                }
            }
            balance = payAmount - subTotal;
            DefaultTableModel dtm = new DefaultTableModel(data, headers);
            tempBillTable.setModel(dtm);
            
            try {
            InputStream filePath = getClass().getClassLoader().getResourceAsStream("zenpoint/report/invoice.jasper");
            
            HashMap<String, Object> parameters = new HashMap();
            parameters.put("CASHIER", uName);
            parameters.put("INVNO", invoID);
            parameters.put("DATE", date);
            parameters.put("SUBTOTAL", String.valueOf(subTotal));
            parameters.put("PAYAMOUNT", String.valueOf(payAmount));
            parameters.put("BALANCE", String.valueOf(balance));

            JRTableModelDataSource jrTableModelDataSource = new JRTableModelDataSource(tempBillTable.getModel());
            JasperPrint fillReport = JasperFillManager.fillReport(filePath, parameters, jrTableModelDataSource);
            JasperViewer.viewReport(fillReport, false);
        } catch (JRException e) {
            Loggers.logger.log(Level.SEVERE, e.toString());
        }
        } catch (SQLException e) {
            Loggers.logger.log(Level.SEVERE, e.toString());
        }
    }
    private void PaybtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PaybtnActionPerformed
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        String timestamp = sdf.format(new Date());

        String invoiceId = "INV" + timestamp;

        MYSQL.executeIUD("INSERT INTO`bill_receipts` (`invoice_id`,`bill_created_date`,`user_user_id`,`pay_amount`) VALUES (?, ?, ?, ?)", invoiceId, new java.sql.Timestamp(new Date().getTime()), zenpoint.loguser.User.getUserId(), payAmount);
        for (Map.Entry<Integer, Integer> entry : billMap.entrySet()) {
            int stockId = entry.getKey();
            int qty = entry.getValue();
            try {
                ResultSet rs = MYSQL.executeSearch("SELECT `qty` FROM `stock` WHERE `stock_id` = ?", stockId);
                if (rs.next()) {
                    MYSQL.executeIUD("INSERT INTO `bill_items` (`qty`,`stock_stock_id`,`bill_receipts_invoice_id`) VALUES (?, ?, ?)", qty, stockId, invoiceId);
                    int oldQty = rs.getInt("qty");
                    int newQty = oldQty - qty;

                    MYSQL.executeIUD("UPDATE `stock` SET `qty` = ? WHERE `stock_id` = ?", newQty, stockId);

                    generateBill(invoiceId);
                }
            } catch (SQLException e) {
                Loggers.logger.log(Level.SEVERE, e.toString());
            }

        }
        dashboard.calculateStatics();
        dashboard.updatePanel();
        dashboard.refreshLowStockTable();
        AddProductBtn.setEnabled(false);
        RemoveProductBtn.setEnabled(false);
        Paybtn.setEnabled(false);
        DefaultTableModel dtm = (DefaultTableModel) BillingTable.getModel();
        dtm.setRowCount(0);
        searchProductTableLoad("");
        selectedQty = 0;
        selectedStockId = 0;
        totalPrice = 0;
        barcodeTextField.setText("");
        ProductNameTextField.setText("");
        BrandNameTextField.setText("");
        CategoryNameTextField.setText("");
        QtyTextField.setText("");
        payAmountTextField.setText("");
        totalPriceLabel.setText(totalPrice + "/=");
        balancePriceLabel.setText("0/=");


    }//GEN-LAST:event_PaybtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddProductBtn;
    private javax.swing.JTable BillingTable;
    private javax.swing.JTextField BrandNameTextField;
    private javax.swing.JTextField CategoryNameTextField;
    private javax.swing.JButton Paybtn;
    private javax.swing.JTextField ProductNameTextField;
    private javax.swing.JTable ProductSearchTable;
    private javax.swing.JTextField QtyTextField;
    private javax.swing.JButton RemoveProductBtn;
    private javax.swing.JLabel balancePriceLabel;
    private javax.swing.JTextField barcodeTextField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField payAmountTextField;
    private javax.swing.JLabel totalPriceLabel;
    // End of variables declaration//GEN-END:variables
}
