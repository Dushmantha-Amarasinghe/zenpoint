package zenpoint.panel;

import com.formdev.flatlaf.FlatClientProperties;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.InputStream;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Vector;
import java.util.logging.Level;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRTableModelDataSource;
import net.sf.jasperreports.view.JasperViewer;
import java.io.File;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import zenpoint.connection.MYSQL;
import zenpoint.entity.Role;
import zenpoint.entity.Status;
import zenpoint.fonts.LoadFont;
import zenpoint.logger.Loggers;

public class ReportPanel extends javax.swing.JPanel {

    private final HashMap<String, Integer> productStatusMap;
    private final HashMap<String, Integer> stockStatusMap;
    private final HashMap<String, Integer> userStatusMap;
    private final HashMap<String, Integer> sortByMap;
    private final HashMap<String, Integer> sortByRoleMap;
    private final HashMap<String, Integer> salesDateMap;
    private final HashMap<String, Integer> salesSortMap;
    private StringBuilder productQuery = new StringBuilder();
    private final java.util.List<Object> productParams = new java.util.ArrayList<>();
    private StringBuilder stockQuery = new StringBuilder();
    private final java.util.List<Object> stockParams = new java.util.ArrayList<>();
    private StringBuilder userQuery = new StringBuilder();
    private final java.util.List<Object> userParams = new java.util.ArrayList<>();
    private StringBuilder salesQuery = new StringBuilder();

    private final String basePQuery = "SELECT * FROM `product` "
            + "INNER JOIN `category` ON `product`.category_cat_id = `category`.cat_id "
            + "INNER JOIN `brand` ON `product`.brand_brand_id = `brand`.brand_id "
            + "INNER JOIN `status` ON `product`.status_status_id = `status`.status_id";
    private final String baseSQuery = "SELECT * FROM `stock` INNER JOIN `product` ON `stock`.product_product_id = `product`.product_id "
            + "INNER JOIN `suppliers` ON `stock`.suppliers_supplier_id = `suppliers`.supplier_id "
            + "INNER JOIN `status` ON `stock`.status_status_id = `status`.status_id";
    private final String baseUQuery = "SELECT * FROM `user` INNER JOIN `status` ON `user`.status_status_id = `status`.status_id "
            + "INNER JOIN `role` ON `user`.role_role_id = `role`.role_id";
    private final String baseSalesQuery = "SELECT `bill_receipts`.`invoice_id`, `bill_receipts`.`bill_created_date`, `user`.`u_name`,"
            + " SUM(`bill_items`.`qty` * `stock`.`sell_price`) AS subtotal,"
            + " `bill_receipts`.`pay_amount`,"
            + " (`bill_receipts`.`pay_amount` - SUM(`bill_items`.`qty` * `stock`.`sell_price`)) AS balance"
            + " FROM `bill_receipts`"
            + " INNER JOIN `user` ON `bill_receipts`.`user_user_id` = `user`.`user_id`"
            + " INNER JOIN `bill_items` ON `bill_receipts`.`invoice_id` = `bill_items`.`bill_receipts_invoice_id`"
            + " INNER JOIN `stock` ON `bill_items`.`stock_stock_id` = `stock`.`stock_id`";

    private int productAvail_id;
    private int stockAvail_id;
    private int userAvail_id;
    private int stockPrice_id;
    private int userRole_id;
    private int salesDate_id;
    private int salesSort_id;

    public ReportPanel() {
        this.productStatusMap = new HashMap<>();
        this.stockStatusMap = new HashMap<>();
        this.sortByMap = new HashMap<>();
        this.userStatusMap = new HashMap<>();
        this.sortByRoleMap = new HashMap<>();
        this.salesDateMap = new HashMap<>();
        this.salesSortMap = new HashMap<>();
        initComponents();
        updateDesign();
        loadProductAvail();
        loadStockAvail();
        loadStockSortBy();
        loadUserAvail();
        loadUserSortBy();
        loadSalesDateFilter();
        loadSalesSortFilter();
        productAvailListner();
        stockAvailListner();
        stockPriceListner();
        userAvailListner();
        userRoleListner();
        salesDateListener();
        salesSortListener();
        productUpdateQuery(0);
        stockUpdateQuery(0, 0);
        userUpdateQuery(0, 0);
        salesUpdateQuery(0, 0);

    }

    private void updateDesign() {

        // Font settings
        productReportLabel.setFont(LoadFont.loadExo2(18, "plain"));
        productReportLabel1.setFont(LoadFont.loadExo2(18, "plain"));
        productPrintBtn.setFont(LoadFont.loadExo2(14, "plain"));
        stockPrintBtn.setFont(LoadFont.loadExo2(14, "plain"));
        userPrintBtn.setFont(LoadFont.loadExo2(14, "plain"));
        availCombo.setFont(LoadFont.loadExo2(14, "plain"));
        availCombo2.setFont(LoadFont.loadExo2(14, "plain"));
        availCombo3.setFont(LoadFont.loadExo2(14, "plain"));
        sortByCombo2.setFont(LoadFont.loadExo2(14, "plain"));
        sortByCombo3.setFont(LoadFont.loadExo2(14, "plain"));
        productTable.setFont(LoadFont.loadExo2(14, "plain"));
        stockTable.setFont(LoadFont.loadExo2(14, "plain"));
        userTable.setFont(LoadFont.loadExo2(14, "plain"));
        availCombo4.setFont(LoadFont.loadExo2(14, "plain"));
        sortByCombo4.setFont(LoadFont.loadExo2(14, "plain"));
        salesPrintBtn.setFont(LoadFont.loadExo2(14, "plain"));
        salesTable.setFont(LoadFont.loadExo2(14, "plain"));

        productTable.putClientProperty(FlatClientProperties.STYLE, ""
                + "showHorizontalLines:true;"
                + "showVerticalLines:true;"
                + "selectionBackground:$Table.selectionBackground;"
                + "selectionForeground:$Table.selectionForeground;"
                + "rowHeight:30;");

        JTableHeader header = productTable.getTableHeader();
        header.setFont(LoadFont.loadExo2(14, "bold"));

        DefaultTableCellRenderer cellRender = new DefaultTableCellRenderer();
        cellRender.setHorizontalAlignment(JLabel.CENTER);
        productTable.setDefaultRenderer(Object.class, cellRender);

        stockTable.putClientProperty(FlatClientProperties.STYLE, ""
                + "showHorizontalLines:true;"
                + "showVerticalLines:true;"
                + "selectionBackground:$Table.selectionBackground;"
                + "selectionForeground:$Table.selectionForeground;"
                + "rowHeight:30;");

        JTableHeader header2 = stockTable.getTableHeader();
        header2.setFont(LoadFont.loadExo2(14, "bold"));

        DefaultTableCellRenderer cellRender2 = new DefaultTableCellRenderer();
        cellRender2.setHorizontalAlignment(JLabel.CENTER);
        stockTable.setDefaultRenderer(Object.class, cellRender);

        userTable.putClientProperty(FlatClientProperties.STYLE, ""
                + "showHorizontalLines:true;"
                + "showVerticalLines:true;"
                + "selectionBackground:$Table.selectionBackground;"
                + "selectionForeground:$Table.selectionForeground;"
                + "rowHeight:30;");

        JTableHeader header3 = userTable.getTableHeader();
        header3.setFont(LoadFont.loadExo2(14, "bold"));

        DefaultTableCellRenderer cellRender3 = new DefaultTableCellRenderer();
        cellRender3.setHorizontalAlignment(JLabel.CENTER);
        userTable.setDefaultRenderer(Object.class, cellRender);

        salesTable.putClientProperty(FlatClientProperties.STYLE, ""
                + "showHorizontalLines:true;"
                + "showVerticalLines:true;"
                + "selectionBackground:$Table.selectionBackground;"
                + "selectionForeground:$Table.selectionForeground;"
                + "rowHeight:30;");

        JTableHeader header4 = salesTable.getTableHeader();
        header4.setFont(LoadFont.loadExo2(14, "bold"));

        DefaultTableCellRenderer cellRender4 = new DefaultTableCellRenderer();
        cellRender4.setHorizontalAlignment(JLabel.CENTER);
        salesTable.setDefaultRenderer(Object.class, cellRender4);

    }

    private void loadProductAvail() {
        Status[] status = Status.values();
        availCombo.removeAllItems();
        availCombo.addItem("All products");
        productStatusMap.put("All products", 0);
        for (Status s : status) {
            availCombo.addItem(String.valueOf(s));
            productStatusMap.put(String.valueOf(s), s.getId());
        }
    }

    private void loadStockAvail() {
        Status[] status = Status.values();
        availCombo2.removeAllItems();
        availCombo2.addItem("All stocks");
        stockStatusMap.put("All stocks", 0);
        for (Status s : status) {
            availCombo2.addItem(String.valueOf(s));
            stockStatusMap.put(String.valueOf(s), s.getId());
        }
    }

    private void loadUserAvail() {
        Status[] status = Status.values();
        availCombo3.removeAllItems();
        availCombo3.addItem("All users");
        userStatusMap.put("All users", 0);
        for (Status s : status) {
            availCombo3.addItem(String.valueOf(s));
            userStatusMap.put(String.valueOf(s), s.getId());
        }
    }

    private void loadStockSortBy() {
        sortByCombo2.removeAllItems();
        sortByCombo2.addItem("SortBy");
        sortByMap.put("SortBy", 0);
        sortByCombo2.addItem("Price : High to Low");
        sortByMap.put("Price : High to Low", 1);
        sortByCombo2.addItem("Price : Low to High");
        sortByMap.put("Price : Low to High", 2);

    }

    private void loadUserSortBy() {
        Role[] role = Role.values();
        sortByCombo3.removeAllItems();
        sortByCombo3.addItem("Sort By");
        sortByRoleMap.put("Sort By", 0);
        for (Role s : role) {
            sortByCombo3.addItem(String.valueOf(s));
            sortByRoleMap.put(String.valueOf(s), s.getId());
        }
    }

    private void productUpdateQuery(int availID) {
        productQuery.setLength(0);
        productParams.clear();
        productQuery.append(basePQuery);

        boolean hasAvail = availID != 0;

        if (hasAvail) {
            productQuery.append(" WHERE ");
            if (hasAvail) {
                productQuery.append("`product`.`status_status_id` = ?");
                productParams.add(availID);
            }
        }

        productQuery.append(" ORDER BY `product_id` DESC");
        productLoadTableData();

    }

    private void stockUpdateQuery(int availID, int priceID) {
        stockQuery.setLength(0);
        stockParams.clear();
        stockQuery.append(baseSQuery);

        boolean hasPrice = priceID != 0;
        boolean hasAvail = availID != 0;

        if (hasAvail) {
            stockQuery.append(" WHERE ");

            if (hasAvail) {
                stockQuery.append("`stock`.`status_status_id` = ?");
                stockParams.add(availID);
            }
        }
        if (hasPrice) {

            if (priceID == 1) {
                stockQuery.append(" ORDER BY `buy_price` DESC");
            } else if (priceID == 2) {
                stockQuery.append(" ORDER BY `buy_price` ASC");
            } else {
                stockQuery.append(" ORDER BY `stock_id` DESC");
            }

        } else {
            stockQuery.append(" ORDER BY `stock_id` DESC");

        }
        stockLoadTableData();
    }

    private void userUpdateQuery(int statusId, int roleId) {
        userQuery.setLength(0);
        userParams.clear();
        userQuery.append(baseUQuery);

        boolean hasRole = roleId != 0;
        boolean hasStatus = statusId != 0;

        if (hasRole || hasStatus) {
            userQuery.append(" WHERE ");

            if (hasRole) {
                userQuery.append("`role_role_id` = ?");
                userParams.add(roleId);
            }

            if (hasRole && hasStatus) {
                userQuery.append(" AND ");
            }

            if (hasStatus) {
                userQuery.append("`user`.`status_status_id` = ?");
                userParams.add(statusId);
            }
        }

        userQuery.append(" ORDER BY `user_id` DESC");
        userLoadTableData();

    }

    private void productLoadTableData() {

        try {
            ResultSet rs = MYSQL.executeSearch(productQuery.toString(), productParams.toArray());
            DefaultTableModel dtm = (DefaultTableModel) productTable.getModel();
            dtm.setRowCount(0);
            while (rs.next()) {
                Vector<String> v = new Vector();

                String product_id = rs.getString("product_id");
                String p_name = rs.getString("p_name");
                String b_name = rs.getString("brand_name");
                String c_name = rs.getString("cat_name");
                String status = rs.getString("status");
                v.add(product_id);
                v.add(p_name);
                v.add(b_name);
                v.add(c_name);
                v.add(status);
                dtm.addRow(v);

            }

        } catch (SQLException e) {
            Loggers.logger.log(Level.SEVERE, e.toString());
        }
    }

    private void stockLoadTableData() {

        try {

            ResultSet rs = MYSQL.executeSearch(stockQuery.toString(), stockParams.toArray());
            DefaultTableModel dtm = (DefaultTableModel) stockTable.getModel();
            dtm.setRowCount(0);
            while (rs.next()) {
                Vector<String> v = new Vector();

                String stock_id = rs.getString("stock_id");
                String barcode = rs.getString("barcode");
                String p_name = rs.getString("p_name");
                String qty = rs.getString("qty");
                String s_name = rs.getString("s_name");
                String b_price = rs.getString("buy_price");
                String s_price = rs.getString("sell_price");
                String status = rs.getString("status");
                v.add(stock_id);
                v.add(barcode);
                v.add(p_name);
                v.add(qty);
                v.add(s_name);
                v.add(b_price);
                v.add(s_price);
                v.add(status);
                dtm.addRow(v);

            }

        } catch (SQLException e) {
            Loggers.logger.log(Level.SEVERE, e.toString());
        }
    }

    private void userLoadTableData() {

        try {

            ResultSet rs = MYSQL.executeSearch(userQuery.toString(), userParams.toArray());
            DefaultTableModel dtm = (DefaultTableModel) userTable.getModel();
            dtm.setRowCount(0);
            while (rs.next()) {
                Vector<String> v = new Vector();

                String user_id = rs.getString("user_id");
                String u_name = rs.getString("u_name");
                String email = rs.getString("email");

                String mobile = rs.getString("mobile");
                String role = rs.getString("role_name");
                String status = rs.getString("status");
                v.add(user_id);
                v.add(u_name);
                v.add(email);

                v.add(mobile);
                v.add(role);
                v.add(status);
                dtm.addRow(v);
            }

        } catch (SQLException e) {
            Loggers.logger.log(Level.SEVERE, e.toString());
        }
    }

    private void productAvailListner() {
        availCombo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String status = String.valueOf(availCombo.getSelectedItem());
                productAvail_id = (int) productStatusMap.get(status);
                productUpdateQuery(productAvail_id);
            }

        });
    }

    private void stockAvailListner() {
        availCombo2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String status = String.valueOf(availCombo2.getSelectedItem());
                stockAvail_id = (int) stockStatusMap.get(status);
                stockUpdateQuery(stockAvail_id, stockPrice_id);
            }

        });
    }

    private void userAvailListner() {
        availCombo3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String status = String.valueOf(availCombo3.getSelectedItem());
                userAvail_id = (int) userStatusMap.get(status);
                userUpdateQuery(userAvail_id, userRole_id);
            }

        });
    }

    private void stockPriceListner() {
        sortByCombo2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String status = String.valueOf(sortByCombo2.getSelectedItem());
                stockPrice_id = (int) sortByMap.get(status);
                stockUpdateQuery(stockAvail_id, stockPrice_id);
            }

        });
    }

    private void userRoleListner() {
        sortByCombo3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String role = String.valueOf(sortByCombo3.getSelectedItem());

                userRole_id = (int) sortByRoleMap.get(role);
                userUpdateQuery(userAvail_id, userRole_id);
            }

        });
    }

    private void loadSalesDateFilter() {
        availCombo4.removeAllItems();
        availCombo4.addItem("All Sales");
        salesDateMap.put("All Sales", 0);
        availCombo4.addItem("Today");
        salesDateMap.put("Today", 1);
        availCombo4.addItem("This Month");
        salesDateMap.put("This Month", 2);
    }

    private void loadSalesSortFilter() {
        sortByCombo4.removeAllItems();
        sortByCombo4.addItem("Date: Newest First");
        salesSortMap.put("Date: Newest First", 1);
        sortByCombo4.addItem("Date: Oldest First");
        salesSortMap.put("Date: Oldest First", 2);
    }

    private void salesDateListener() {
        availCombo4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selected = String.valueOf(availCombo4.getSelectedItem());
                salesDate_id = (int) salesDateMap.get(selected);
                salesUpdateQuery(salesDate_id, salesSort_id);
            }
        });
    }

    private void salesSortListener() {
        sortByCombo4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selected = String.valueOf(sortByCombo4.getSelectedItem());
                salesSort_id = (int) salesSortMap.get(selected);
                salesUpdateQuery(salesDate_id, salesSort_id);
            }
        });
    }

    private void salesUpdateQuery(int dateId, int sortId) {
        salesQuery.setLength(0);
        salesQuery.append(baseSalesQuery);

        if (dateId == 1) {
            salesQuery.append(" WHERE DATE_FORMAT(`bill_receipts`.`bill_created_date`, '%Y%m%d') = DATE_FORMAT(CURDATE(), '%Y%m%d')");
        } else if (dateId == 2) {
            salesQuery.append(" WHERE DATE_FORMAT(`bill_receipts`.`bill_created_date`, '%Y%m') = DATE_FORMAT(CURDATE(), '%Y%m')");
        }

        salesQuery.append(" GROUP BY `bill_receipts`.`invoice_id`, `bill_receipts`.`bill_created_date`, `user`.`u_name`, `bill_receipts`.`pay_amount`");

        if (sortId == 2) {
            salesQuery.append(" ORDER BY `bill_receipts`.`bill_created_date` ASC");
        } else {
            salesQuery.append(" ORDER BY `bill_receipts`.`bill_created_date` DESC");
        }

        salesLoadTableData();
    }

    private void salesLoadTableData() {
        try {
            ResultSet rs = MYSQL.executeSearch(String.valueOf(salesQuery));
            DefaultTableModel dtm = (DefaultTableModel) salesTable.getModel();
            dtm.setRowCount(0);
            while (rs.next()) {
                Vector<String> v = new Vector();
                v.add(rs.getString("invoice_id"));
                v.add(rs.getString("bill_created_date"));
                v.add(rs.getString("u_name"));
                v.add(rs.getString("subtotal"));
                v.add(rs.getString("pay_amount"));
                v.add(rs.getString("balance"));
                dtm.addRow(v);
            }
        } catch (SQLException e) {
            Loggers.logger.log(Level.SEVERE, e.toString());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        availCombo = new javax.swing.JComboBox<>();
        productPrintBtn = new javax.swing.JButton();
        ProductExcelBtn = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        productTable = new javax.swing.JTable();
        productReportLabel = new javax.swing.JLabel();
        productReportLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        availCombo2 = new javax.swing.JComboBox<>();
        sortByCombo2 = new javax.swing.JComboBox<>();
        stockPrintBtn = new javax.swing.JButton();
        stockExcelBtn = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        stockTable = new javax.swing.JTable();
        productReportLabel2 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        availCombo3 = new javax.swing.JComboBox<>();
        sortByCombo3 = new javax.swing.JComboBox<>();
        userPrintBtn = new javax.swing.JButton();
        userExcelBtn = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        userTable = new javax.swing.JTable();
        jScrollPane5 = new javax.swing.JScrollPane();
        salesTable = new javax.swing.JTable();
        productReportLabel4 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        availCombo4 = new javax.swing.JComboBox<>();
        sortByCombo4 = new javax.swing.JComboBox<>();
        salesPrintBtn = new javax.swing.JButton();
        saleExcelBtn = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(908, 1550));

        availCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Availability", "All Products", "Active Products", "Disable Products" }));
        availCombo.setPreferredSize(new java.awt.Dimension(128, 22));

        productPrintBtn.setText("Print");
        productPrintBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                productPrintBtnActionPerformed(evt);
            }
        });

        ProductExcelBtn.setText("Excel Export");
        ProductExcelBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ProductExcelBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(availCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(ProductExcelBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(productPrintBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(productPrintBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
                        .addComponent(ProductExcelBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE))
                    .addComponent(availCombo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        productTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Product ID", "Product Name", "Brand", "Category", "Status"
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
        jScrollPane1.setViewportView(productTable);

        productReportLabel.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        productReportLabel.setText("Generate Product List");

        productReportLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        productReportLabel1.setText("Generate Stock List");

        availCombo2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Availability", "All Products", "Active Products", "Disable Products" }));
        availCombo2.setMinimumSize(new java.awt.Dimension(128, 22));

        sortByCombo2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Sort By", "Price: High to Low", "Price Low to High" }));
        sortByCombo2.setPreferredSize(new java.awt.Dimension(130, 22));

        stockPrintBtn.setText("Print");
        stockPrintBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                stockPrintBtnActionPerformed(evt);
            }
        });

        stockExcelBtn.setText("Excel Export");
        stockExcelBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                stockExcelBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(availCombo2, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sortByCombo2, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(stockExcelBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(stockPrintBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(stockPrintBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
                        .addComponent(stockExcelBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE))
                    .addComponent(availCombo2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(sortByCombo2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        stockTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Stock ID", "Barcode", "Product Name", "Quantity", "Supplier", "Buy Price", "Sell Price", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(stockTable);
        if (stockTable.getColumnModel().getColumnCount() > 0) {
            stockTable.getColumnModel().getColumn(4).setResizable(false);
            stockTable.getColumnModel().getColumn(5).setResizable(false);
            stockTable.getColumnModel().getColumn(6).setResizable(false);
            stockTable.getColumnModel().getColumn(7).setResizable(false);
        }

        productReportLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        productReportLabel2.setText("Generate Users List");

        availCombo3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Availability", "All Products", "Active Products", "Disable Products" }));
        availCombo3.setMinimumSize(new java.awt.Dimension(128, 22));

        sortByCombo3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Sort By", "Price: High to Low", "Price Low to High" }));
        sortByCombo3.setPreferredSize(new java.awt.Dimension(130, 22));

        userPrintBtn.setText("Print");
        userPrintBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                userPrintBtnActionPerformed(evt);
            }
        });

        userExcelBtn.setText("Excel Export");
        userExcelBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                userExcelBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(availCombo3, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sortByCombo3, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(userExcelBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(userPrintBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(userPrintBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
                        .addComponent(userExcelBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE))
                    .addComponent(availCombo3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(sortByCombo3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        userTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "User ID", "Name", "Email", "Mobile", "Role", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane3.setViewportView(userTable);

        salesTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Invoice ID", "Date", "Cashier", "Subtotal", "Pay Amount", "Balance"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane5.setViewportView(salesTable);

        productReportLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        productReportLabel4.setText("Generate Sales");

        availCombo4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Availability", "All Products", "Active Products", "Disable Products" }));
        availCombo4.setMinimumSize(new java.awt.Dimension(128, 22));

        sortByCombo4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Sort By", "Price: High to Low", "Price Low to High" }));
        sortByCombo4.setPreferredSize(new java.awt.Dimension(130, 22));
        sortByCombo4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sortByCombo4ActionPerformed(evt);
            }
        });

        salesPrintBtn.setText("Print");
        salesPrintBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                salesPrintBtnActionPerformed(evt);
            }
        });

        saleExcelBtn.setText("Excel Export");
        saleExcelBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saleExcelBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(availCombo4, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sortByCombo4, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(saleExcelBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(salesPrintBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(salesPrintBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
                        .addComponent(saleExcelBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE))
                    .addComponent(availCombo4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(sortByCombo4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 896, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 896, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(productReportLabel)
                            .addComponent(productReportLabel1)
                            .addComponent(productReportLabel2)
                            .addComponent(productReportLabel4))
                        .addGap(0, 728, Short.MAX_VALUE))
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 896, Short.MAX_VALUE)
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.DEFAULT_SIZE, 896, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(productReportLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 272, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(productReportLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 272, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(productReportLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 272, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(productReportLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 272, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void productPrintBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_productPrintBtnActionPerformed
        try {
            InputStream filePath = getClass().getClassLoader().getResourceAsStream("zenpoint/report/product_report.jasper");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String timestamp = sdf.format(new Date());
            HashMap<String, Object> parameters = new HashMap();
            parameters.put("DATE", timestamp);

            JRTableModelDataSource jrTableModelDataSource = new JRTableModelDataSource(productTable.getModel());
            JasperPrint fillReport = JasperFillManager.fillReport(filePath, parameters, jrTableModelDataSource);
            JasperViewer.viewReport(fillReport, false);
        } catch (JRException e) {
            Loggers.logger.log(Level.SEVERE, e.toString());
        }
    }//GEN-LAST:event_productPrintBtnActionPerformed

    private void stockPrintBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_stockPrintBtnActionPerformed
        try {
            InputStream filePath = getClass().getClassLoader().getResourceAsStream("zenpoint/report/stock_report.jasper");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String timestamp = sdf.format(new Date());
            HashMap<String, Object> parameters = new HashMap();
            parameters.put("DATE", timestamp);

            JRTableModelDataSource jrTableModelDataSource = new JRTableModelDataSource(stockTable.getModel());
            JasperPrint fillReport = JasperFillManager.fillReport(filePath, parameters, jrTableModelDataSource);
            JasperViewer.viewReport(fillReport, false);
        } catch (JRException e) {
            Loggers.logger.log(Level.SEVERE, e.toString());
        }
    }//GEN-LAST:event_stockPrintBtnActionPerformed

    private void userPrintBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_userPrintBtnActionPerformed
        try {
            InputStream filePath = getClass().getClassLoader().getResourceAsStream("zenpoint/report/user_report.jasper");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String timestamp = sdf.format(new Date());
            HashMap<String, Object> parameters = new HashMap();
            parameters.put("DATE", timestamp);

            JRTableModelDataSource jrTableModelDataSource = new JRTableModelDataSource(userTable.getModel());
            JasperPrint fillReport = JasperFillManager.fillReport(filePath, parameters, jrTableModelDataSource);
            JasperViewer.viewReport(fillReport, false);
        } catch (JRException e) {
            Loggers.logger.log(Level.SEVERE, e.toString());
        }
    }//GEN-LAST:event_userPrintBtnActionPerformed

    private void salesPrintBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_salesPrintBtnActionPerformed
        try {
            InputStream filePath = getClass().getClassLoader().getResourceAsStream("zenpoint/report/sales_report.jrxml");
            JasperReport compiledReport = JasperCompileManager.compileReport(filePath);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String timestamp = sdf.format(new Date());
            HashMap<String, Object> parameters = new HashMap();
            parameters.put("DATE", timestamp);

            JRTableModelDataSource jrTableModelDataSource = new JRTableModelDataSource(salesTable.getModel());
            JasperPrint fillReport = JasperFillManager.fillReport(compiledReport, parameters, jrTableModelDataSource);
            JasperViewer.viewReport(fillReport, false);
        } catch (JRException e) {
            Loggers.logger.log(Level.SEVERE, e.toString());
        }
    }//GEN-LAST:event_salesPrintBtnActionPerformed

    private void stockExcelBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_stockExcelBtnActionPerformed
        try {
            InputStream filePath = getClass().getClassLoader().getResourceAsStream("zenpoint/report/product_report.jasper");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String timestamp = sdf.format(new Date());
            HashMap<String, Object> parameters = new HashMap();
            parameters.put("DATE", timestamp);

            JRTableModelDataSource jrTableModelDataSource = new JRTableModelDataSource(productTable.getModel());
            JasperPrint fillReport = JasperFillManager.fillReport(filePath, parameters, jrTableModelDataSource);
            
            JFileChooser chooser = new JFileChooser();
            chooser.setSelectedFile(new File("stock_report.xlsx"));
            chooser.setFileFilter(new FileNameExtensionFilter("Excel Files", "xlsx"));
            if (chooser.showSaveDialog(null) == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();
                if (!file.getName().endsWith(".xlsx")) {
                    file = new File(file.getAbsolutePath() + ".xlsx");
                }
                JRXlsxExporter exporter = new JRXlsxExporter();
                exporter.setExporterInput(new SimpleExporterInput(fillReport));
                exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(file));
                exporter.exportReport();
                JOptionPane.showMessageDialog(null, "Exported to Excel successfully!");
            }
        } catch (JRException e) {
            Loggers.logger.log(Level.SEVERE, e.toString());
        }
    }//GEN-LAST:event_stockExcelBtnActionPerformed

    private void ProductExcelBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ProductExcelBtnActionPerformed
        try {
            InputStream filePath = getClass().getClassLoader().getResourceAsStream("zenpoint/report/product_report.jasper");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String timestamp = sdf.format(new Date());
            HashMap<String, Object> parameters = new HashMap();
            parameters.put("DATE", timestamp);

            JRTableModelDataSource jrTableModelDataSource = new JRTableModelDataSource(productTable.getModel());
            JasperPrint fillReport = JasperFillManager.fillReport(filePath, parameters, jrTableModelDataSource);
            JFileChooser chooser = new JFileChooser();
            chooser.setSelectedFile(new File("product_report.xlsx"));
            chooser.setFileFilter(new FileNameExtensionFilter("Excel Files", "xlsx"));
            if (chooser.showSaveDialog(null) == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();
                if (!file.getName().endsWith(".xlsx")) {
                    file = new File(file.getAbsolutePath() + ".xlsx");
                }
                JRXlsxExporter exporter = new JRXlsxExporter();
                exporter.setExporterInput(new SimpleExporterInput(fillReport));
                exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(file));
                exporter.exportReport();
                JOptionPane.showMessageDialog(null, "Exported to Excel successfully!");
            }
        } catch (JRException e) {
            Loggers.logger.log(Level.SEVERE, e.toString());
        }
    }//GEN-LAST:event_ProductExcelBtnActionPerformed

    private void userExcelBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_userExcelBtnActionPerformed
         try {
            InputStream filePath = getClass().getClassLoader().getResourceAsStream("zenpoint/report/user_report.jasper");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String timestamp = sdf.format(new Date());
            HashMap<String, Object> parameters = new HashMap();
            parameters.put("DATE", timestamp);

            JRTableModelDataSource jrTableModelDataSource = new JRTableModelDataSource(userTable.getModel());
            JasperPrint fillReport = JasperFillManager.fillReport(filePath, parameters, jrTableModelDataSource);
            JFileChooser chooser = new JFileChooser();
            chooser.setSelectedFile(new File("user_report.xlsx"));
            chooser.setFileFilter(new FileNameExtensionFilter("Excel Files", "xlsx"));
            if (chooser.showSaveDialog(null) == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();
                if (!file.getName().endsWith(".xlsx")) {
                    file = new File(file.getAbsolutePath() + ".xlsx");
                }
                JRXlsxExporter exporter = new JRXlsxExporter();
                exporter.setExporterInput(new SimpleExporterInput(fillReport));
                exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(file));
                exporter.exportReport();
                JOptionPane.showMessageDialog(null, "Exported to Excel successfully!");
            }
        } catch (JRException e) {
            Loggers.logger.log(Level.SEVERE, e.toString());
        }
    }//GEN-LAST:event_userExcelBtnActionPerformed

    private void saleExcelBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saleExcelBtnActionPerformed
        try {
            InputStream filePath = getClass().getClassLoader().getResourceAsStream("zenpoint/report/sales_report.jrxml");
            JasperReport compiledReport = JasperCompileManager.compileReport(filePath);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String timestamp = sdf.format(new Date());
            HashMap<String, Object> parameters = new HashMap();
            parameters.put("DATE", timestamp);

            JRTableModelDataSource jrTableModelDataSource = new JRTableModelDataSource(salesTable.getModel());
            JasperPrint fillReport = JasperFillManager.fillReport(compiledReport, parameters, jrTableModelDataSource);
            JFileChooser chooser = new JFileChooser();
            chooser.setSelectedFile(new File("sale_report.xlsx"));
            chooser.setFileFilter(new FileNameExtensionFilter("Excel Files", "xlsx"));
            if (chooser.showSaveDialog(null) == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();
                if (!file.getName().endsWith(".xlsx")) {
                    file = new File(file.getAbsolutePath() + ".xlsx");
                }
                JRXlsxExporter exporter = new JRXlsxExporter();
                exporter.setExporterInput(new SimpleExporterInput(fillReport));
                exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(file));
                exporter.exportReport();
                JOptionPane.showMessageDialog(null, "Exported to Excel successfully!");
            }
        } catch (JRException e) {
            Loggers.logger.log(Level.SEVERE, e.toString());
        }
    }//GEN-LAST:event_saleExcelBtnActionPerformed

    private void sortByCombo4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sortByCombo4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_sortByCombo4ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ProductExcelBtn;
    private javax.swing.JComboBox<String> availCombo;
    private javax.swing.JComboBox<String> availCombo2;
    private javax.swing.JComboBox<String> availCombo3;
    private javax.swing.JComboBox<String> availCombo4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JButton productPrintBtn;
    private javax.swing.JLabel productReportLabel;
    private javax.swing.JLabel productReportLabel1;
    private javax.swing.JLabel productReportLabel2;
    private javax.swing.JLabel productReportLabel4;
    private javax.swing.JTable productTable;
    private javax.swing.JButton saleExcelBtn;
    private javax.swing.JButton salesPrintBtn;
    private javax.swing.JTable salesTable;
    private javax.swing.JComboBox<String> sortByCombo2;
    private javax.swing.JComboBox<String> sortByCombo3;
    private javax.swing.JComboBox<String> sortByCombo4;
    private javax.swing.JButton stockExcelBtn;
    private javax.swing.JButton stockPrintBtn;
    private javax.swing.JTable stockTable;
    private javax.swing.JButton userExcelBtn;
    private javax.swing.JButton userPrintBtn;
    private javax.swing.JTable userTable;
    // End of variables declaration//GEN-END:variables
}
