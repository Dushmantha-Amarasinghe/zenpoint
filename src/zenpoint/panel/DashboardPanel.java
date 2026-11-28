package zenpoint.panel;

import com.formdev.flatlaf.FlatClientProperties;
import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import zenpoint.fonts.LoadFont;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import java.util.logging.Level;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import zenpoint.connection.MYSQL;
import zenpoint.logger.Loggers;

public class DashboardPanel extends javax.swing.JPanel {

    float revenueCompare;
    float profitCompare;
    float monthyRevenue;
    float monthyProfit;
    int customers;
    int customerCompare;
    int lowStockCount;

    public DashboardPanel() {
        initComponents();
        updateDesign();
        calculateStatics();
        loadLowStockTableData();
        loadMostBuyTableData();
        updatePanel();
    }

    private void updateDesign() {
        jLabel1.setFont(LoadFont.loadExo2(18, "plain"));
        jLabel2.setFont(LoadFont.loadExo2(18, "plain"));
        LowStockTable.setFont(LoadFont.loadExo2(14, "plain"));
        MostBuyTable.setFont(LoadFont.loadExo2(14, "plain"));

        LowStockTable.putClientProperty(FlatClientProperties.STYLE, ""
                + "showHorizontalLines:true;"
                + "showVerticalLines:true;"
                + "selectionBackground:$Table.selectionBackground;"
                + "selectionForeground:$Table.selectionForeground;"
                + "rowHeight:30;");
        MostBuyTable.putClientProperty(FlatClientProperties.STYLE, ""
                + "showHorizontalLines:true;"
                + "showVerticalLines:true;"
                + "selectionBackground:$Table.selectionBackground;"
                + "selectionForeground:$Table.selectionForeground;"
                + "rowHeight:30;");

        JTableHeader header = LowStockTable.getTableHeader();
        header.setFont(LoadFont.loadExo2(14, "bold"));
        JTableHeader header1 = MostBuyTable.getTableHeader();
        header1.setFont(LoadFont.loadExo2(14, "bold"));

        DefaultTableCellRenderer cellRender = new DefaultTableCellRenderer();
        cellRender.setHorizontalAlignment(JLabel.CENTER);
        LowStockTable.setDefaultRenderer(Object.class, cellRender);
        MostBuyTable.setDefaultRenderer(Object.class, cellRender);

    }

    public void calculateStatics() {
        float previousMonthlyRevenue = 0;
        float previousMonthlyProfit = 0;
        float previousMonthlyBuying = 0;
        float monthlyBuying = 0;
        int pCustomers = 0;
        customers = 0;
        customerCompare = 0;
        monthyRevenue = 0;
        monthyProfit = 0;

        try {
            ResultSet prs = MYSQL.executeSearch("SELECT * FROM `bill_receipts`"
                    + "WHERE MONTH(`bill_created_date`) = MONTH(CURDATE() - INTERVAL 1 MONTH)"
                    + "  AND YEAR(`bill_created_date`) = YEAR(CURDATE() - INTERVAL 1 MONTH);");
            while (prs.next()) {
                String invoiceId = prs.getString("invoice_id");
                ResultSet pItemRs = MYSQL.executeSearch("SELECT * FROM `bill_items` INNER JOIN `stock` ON `stock`.`stock_id` = `bill_items`.`stock_stock_id` WHERE `bill_receipts_invoice_id` = ?", invoiceId);
                while (pItemRs.next()) {
                    int pQty = pItemRs.getInt("qty");
                    float pSellPrice = pItemRs.getInt("sell_price");
                    float pBuyPrice = pItemRs.getInt("buy_price");
                    previousMonthlyRevenue = previousMonthlyRevenue + (pSellPrice * pQty);
                    previousMonthlyBuying = previousMonthlyBuying + (pBuyPrice * pQty);

                }
            }
            previousMonthlyProfit = previousMonthlyRevenue - previousMonthlyBuying;

            ResultSet rs = MYSQL.executeSearch("SELECT * FROM `bill_receipts`"
                    + "WHERE MONTH(`bill_created_date`) = MONTH(CURDATE())"
                    + "  AND YEAR(`bill_created_date`) = YEAR(CURDATE());");
            while (rs.next()) {
                String invoiceId = rs.getString("invoice_id");
                ResultSet ItemRs = MYSQL.executeSearch("SELECT * FROM `bill_items` INNER JOIN `stock` ON `stock`.`stock_id` = `bill_items`.`stock_stock_id` WHERE `bill_receipts_invoice_id` = ?", invoiceId);
                while (ItemRs.next()) {
                    int pQty = ItemRs.getInt("qty");
                    float pSellPrice = ItemRs.getInt("sell_price");
                    float pBuyPrice = ItemRs.getInt("buy_price");
                    monthyRevenue = monthyRevenue + (pSellPrice * pQty);
                    monthlyBuying = monthlyBuying + (pBuyPrice * pQty);

                }
            }
            monthyProfit = monthyRevenue - monthlyBuying;

            revenueCompare = monthyRevenue - previousMonthlyRevenue;
            profitCompare = monthyProfit - previousMonthlyProfit;

            ResultSet pCustRs = MYSQL.executeSearch("SELECT * FROM `bill_receipts` WHERE DATE(`bill_created_date`) = CURDATE() - INTERVAL 1 DAY;");
            while (pCustRs.next()) {
                pCustomers++;
            }
            ResultSet CustRs = MYSQL.executeSearch("SELECT * FROM `bill_receipts` WHERE DATE(`bill_created_date`) = CURDATE();");
            while (CustRs.next()) {
                customers++;
            }
            customerCompare = customers - pCustomers;
        } catch (SQLException e) {
            Loggers.logger.log(Level.SEVERE, e.toString());
        }
    }

    public void updatePanel() {
        statscardsPanel.removeAll();

        if (revenueCompare > 0) {
            statscardsPanel.add(createCard("Monthly Revenue", "LKR " + String.valueOf(monthyRevenue), "+" + String.valueOf(revenueCompare) + " increase from last month", new Color(0, 100, 200)));
        } else if (revenueCompare < 0) {
            statscardsPanel.add(createCard("Monthly Revenue", "LKR " + String.valueOf(monthyRevenue), String.valueOf(revenueCompare) + " decrease from last month", new Color(0, 100, 200)));

        } else {
            statscardsPanel.add(createCard("Monthly Revenue", "LKR " + String.valueOf(monthyRevenue), "No change from last month", new Color(0, 100, 200)));
        }

        if (profitCompare > 0) {
            statscardsPanel.add(createCard("Monthly Profit", "LKR " + String.valueOf(monthyProfit), "+" + String.valueOf(profitCompare) + " increase from last month", new Color(72, 202, 228)));
        } else if (profitCompare < 0) {
            statscardsPanel.add(createCard("Monthly Profit", "LKR " + String.valueOf(monthyProfit), String.valueOf(profitCompare) + " decrease from last month", new Color(72, 202, 228)));

        } else {
            statscardsPanel.add(createCard("Monthly Profit", "LKR " + String.valueOf(monthyProfit), "No change from last month", new Color(72, 202, 228)));
        }

        statscardsPanel.add(createCard("Low Stock", String.valueOf(lowStockCount), "Needs attention", new Color(255, 159, 28)));

        if (customerCompare > 0) {
            statscardsPanel.add(createCard("Happy Customers", String.valueOf(customers), "+" + String.valueOf(customerCompare) + " increase from yesterday", new Color(155, 81, 224)));
        } else if (customerCompare < 0) {
            statscardsPanel.add(createCard("Happy Customers", String.valueOf(customers), String.valueOf(customerCompare) + " decrease from yesterday", new Color(155, 81, 224)));

        } else {
            statscardsPanel.add(createCard("Happy Customers", String.valueOf(customers), "No change from yesterday", new Color(155, 81, 224)));
        }

        statscardsPanel.revalidate();
    }

    private JPanel createCard(String title, String value, String change, Color valueColor) {
        JPanel card = new JPanel(new BorderLayout(5, 5));

        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230)),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        card.putClientProperty(FlatClientProperties.STYLE, "arc:20;"
                + "padding:10; "
                + "background:#FFFFFF; "
                + "borderColor:#E6E6E6;"
        );

        // Title label
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(LoadFont.loadExo2(14, "bold"));
        titleLabel.setForeground(new Color(100, 100, 100));
        card.add(titleLabel, BorderLayout.NORTH);

        // Value label
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(LoadFont.loadExo2(26, "bold"));
        valueLabel.setForeground(valueColor);
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(valueLabel, BorderLayout.CENTER);

        // Change indicator
        JLabel changeLabel = new JLabel(change);
        changeLabel.setFont(LoadFont.loadExo2(14, "plain"));
        changeLabel.setForeground(change.startsWith("↑") ? new Color(0, 150, 0) : new Color(200, 0, 0));
        changeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(changeLabel, BorderLayout.SOUTH);

        return card;
    }

    public void refreshLowStockTable() {
        loadLowStockTableData();
    }

    private void loadLowStockTableData() {

        lowStockCount = 0;
        try {
            ResultSet rs = MYSQL.executeSearch(String.valueOf("SELECT * FROM `stock` INNER JOIN `product` ON `stock`.product_product_id = `product`.product_id INNER JOIN `suppliers` ON `stock`.suppliers_supplier_id = `suppliers`.supplier_id INNER JOIN `status` ON `stock`.status_status_id = `status`.status_id WHERE `qty` < '20' AND `stock`.`status_status_id` = '1'"));
            DefaultTableModel dtm = (DefaultTableModel) LowStockTable.getModel();
            dtm.setRowCount(0);
            while (rs.next()) {
                Vector<String> v = new Vector();

                String stock_id = rs.getString("stock_id");
                String barcode = rs.getString("barcode");
                String p_name = rs.getString("p_name");
                String qty = rs.getString("qty");
                String s_name = rs.getString("s_name");

                v.add(stock_id);
                v.add(barcode);
                v.add(p_name);
                v.add(qty);
                v.add(s_name);
                dtm.addRow(v);
                lowStockCount++;

            }

        } catch (SQLException e) {
            Loggers.logger.log(Level.SEVERE, e.toString());
        }
    }

    private void loadMostBuyTableData() {

        try {
            ResultSet rs = MYSQL.executeSearch(String.valueOf("SELECT `stock`.`barcode`,`product`.`p_name`,`brand_name`,`cat_name`, SUM(`bill_items`.`qty`) AS total_qty_sold"
                    + " FROM `bill_items` INNER JOIN `stock` ON `stock`.`stock_id` = `bill_items`.`stock_stock_id` INNER JOIN `product` ON `product`.`product_id` = `stock`.`product_product_id`"
                    + " INNER JOIN `category` ON `product`.category_cat_id = `category`.cat_id INNER JOIN `brand` ON `brand`.brand_id = `product`.brand_brand_id GROUP BY `stock`.`barcode`, `product`.`p_name`,`brand_name`,`cat_name` ORDER BY total_qty_sold DESC LIMIT 10;"));
            DefaultTableModel dtm = (DefaultTableModel) MostBuyTable.getModel();
            dtm.setRowCount(0);
            while (rs.next()) {

                Vector<String> v = new Vector();

                String barcode = rs.getString("barcode");
                String p_name = rs.getString("p_name");
                String brandName = rs.getString("brand_name");
                String catName = rs.getString("cat_name");

                v.add(barcode);
                v.add(p_name);
                v.add(brandName);
                v.add(catName);
                dtm.addRow(v);

            }

        } catch (SQLException e) {
            Loggers.logger.log(Level.SEVERE, e.toString());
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

        dashboardPanel = new javax.swing.JPanel();
        statscardsPanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        LowStockTable = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        MostBuyTable = new javax.swing.JTable();

        setPreferredSize(new java.awt.Dimension(908, 966));

        dashboardPanel.setBackground(new java.awt.Color(255, 255, 255));

        statscardsPanel.setBackground(new java.awt.Color(255, 255, 255));
        statscardsPanel.setLayout(new java.awt.GridLayout(1, 4, 10, 0));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setText("Low Stock Products");

        LowStockTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Stock ID", "Barcode", "Product Name", "Qunatity", "Supplier"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                true, true, false, false, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(LowStockTable);
        if (LowStockTable.getColumnModel().getColumnCount() > 0) {
            LowStockTable.getColumnModel().getColumn(0).setHeaderValue("Stock ID");
        }

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setText("Most buy Products");

        MostBuyTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Barcode", "Product Name", "Brand Name", "Category Name"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                true, false, false, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(MostBuyTable);

        javax.swing.GroupLayout dashboardPanelLayout = new javax.swing.GroupLayout(dashboardPanel);
        dashboardPanel.setLayout(dashboardPanelLayout);
        dashboardPanelLayout.setHorizontalGroup(
            dashboardPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dashboardPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(dashboardPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 896, Short.MAX_VALUE)
                    .addComponent(statscardsPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 896, Short.MAX_VALUE)
                    .addGroup(dashboardPanelLayout.createSequentialGroup()
                        .addGroup(dashboardPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        dashboardPanelLayout.setVerticalGroup(
            dashboardPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dashboardPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(statscardsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 331, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 331, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 908, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(dashboardPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 966, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(dashboardPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable LowStockTable;
    private javax.swing.JTable MostBuyTable;
    private javax.swing.JPanel dashboardPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JPanel statscardsPanel;
    // End of variables declaration//GEN-END:variables
}
