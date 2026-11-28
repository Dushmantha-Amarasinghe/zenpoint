package zenpoint.panel;

import com.formdev.flatlaf.FlatClientProperties;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import zenpoint.connection.MYSQL;
import zenpoint.dialog.ProductDialog;
import zenpoint.fonts.LoadFont;
import zenpoint.gui.HomePanel;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Vector;
import java.util.logging.Level;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import zenpoint.entity.Status;
import zenpoint.logger.Loggers;

public class ProductManagePanel extends javax.swing.JPanel {

    private final HomePanel homePanel;
    private String productID;
    private String productStatus;
    private final HashMap<String, Integer> statusMap;

    private StringBuilder query = new StringBuilder();
    private final java.util.List<Object> queryParams = new java.util.ArrayList<>();

    private int totalProductNumber;
    private int activeProductNumber;
    private int deactiveProductNumber;
    private final String baseQuery = "SELECT * FROM `product` "
            + "INNER JOIN `category` ON `product`.category_cat_id = `category`.cat_id "
            + "INNER JOIN `brand` ON `product`.brand_brand_id = `brand`.brand_id "
            + "INNER JOIN `status` ON `product`.status_status_id = `status`.status_id";
    private int status_id;
    private String searchValue;

    public ProductManagePanel(HomePanel panel) {
        this.homePanel = panel;
        this.statusMap = new HashMap<>();
        initComponents();
        loadSortBy();
        searchListener();
        SortByListner();
        updateQuery(null, 0);
        selectRowListener();
        selectRow();
        updateCards();
        updateDesign();
    }

    private void updateDesign() {
        AddButton.setFont(LoadFont.loadExo2(14, "plain"));
        DisableButton.setFont(LoadFont.loadExo2(14, "plain"));
        ProductTable.setFont(LoadFont.loadExo2(14, "plain"));
        selectSortCombo.setFont(LoadFont.loadExo2(14, "plain"));
        searchTextField.setFont(LoadFont.loadExo2(14, "plain"));
        searchTextField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Search [product name/category name/ brand name]");

        ProductTable.putClientProperty(FlatClientProperties.STYLE, ""
                + "showHorizontalLines:true;"
                + "showVerticalLines:true;"
                + "selectionBackground:$Table.selectionBackground;"
                + "selectionForeground:$Table.selectionForeground;"
                + "rowHeight:30;");

        JTableHeader header = ProductTable.getTableHeader();
        header.setFont(LoadFont.loadExo2(14, "bold"));

        DefaultTableCellRenderer cellRender = new DefaultTableCellRenderer();
        cellRender.setHorizontalAlignment(JLabel.CENTER);
        ProductTable.setDefaultRenderer(Object.class, cellRender);

    }

    private void updateCards() {

        statscardPanel.removeAll();

        statscardPanel.add(createCard("Total Products", String.valueOf(totalProductNumber), new Color(0, 100, 200)));
        statscardPanel.add(createCard("Disabled Products", String.valueOf(deactiveProductNumber), new Color(72, 202, 228)));
        statscardPanel.add(createCard("Active Products", String.valueOf(activeProductNumber), new Color(255, 159, 28)));

        statscardPanel.revalidate();
    }

    private JPanel createCard(String title, String value, Color valueColor) {
        JPanel card = new JPanel(new BorderLayout(5, 5));

        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230)),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));

        card.putClientProperty(FlatClientProperties.STYLE, "arc:20;"
                + "padding:10;"
                + "background:#FFFFFF;"
                + "borderColor:#E6E6E6;");

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(LoadFont.loadExo2(14, "bold"));
        titleLabel.setForeground(new Color(100, 100, 100));
        card.add(titleLabel, BorderLayout.NORTH);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(LoadFont.loadExo2(26, "bold"));
        valueLabel.setForeground(valueColor);
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    private void loadSortBy() {
        Status[] status = Status.values();
        selectSortCombo.removeAllItems();
        selectSortCombo.addItem("Sort By");
        statusMap.put("Sort By", 0);
        for (Status s : status) {
            selectSortCombo.addItem(String.valueOf(s));
            statusMap.put(String.valueOf(s), s.getId());
        }
    }

    public HashMap<String, Integer> getStatusMap() {
        return statusMap;
    }

    public void RefreshProductTableData() {
        loadTableData();
    }

    public void RefreshUserCards() {
        updateCards();
    }

    private void loadTableData() {
        
        try {
            ResultSet rs = MYSQL.executeSearch(query.toString(), queryParams.toArray());
            DefaultTableModel dtm = (DefaultTableModel) ProductTable.getModel();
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
            loadCardData();
            selectRow();
        } catch (SQLException e) {
            Loggers.logger.log(Level.SEVERE,e.toString());
        }
    }

    private void loadCardData() {
        totalProductNumber = 0;
        activeProductNumber = 0;
        deactiveProductNumber = 0;
        try {
            ResultSet rs = MYSQL.executeSearch(baseQuery);

            while (rs.next()) {

                String status = rs.getString("status");

                totalProductNumber++;
                if ("ACTIVE".equalsIgnoreCase(status)) {
                    activeProductNumber++;
                } else if ("DEACTIVE".equalsIgnoreCase(status)) {
                    deactiveProductNumber++;
                }

            }
        } catch (SQLException e) {
            Loggers.logger.log(Level.SEVERE,e.toString());
        }
    }

    private void updateQuery(String searchValue, int statusId) {
        query.setLength(0);
        queryParams.clear();
        query.append(baseQuery);

        boolean hasSearch = searchValue != null && !searchValue.isBlank();
        boolean hasStatus = statusId != 0;

        if (hasSearch || hasStatus) {
            query.append(" WHERE ");

            if (hasSearch) {
                query.append("(`p_name` LIKE ? OR `cat_name` LIKE ? OR `brand_name` LIKE ?)");
                queryParams.add("%" + searchValue + "%");
                queryParams.add("%" + searchValue + "%");
                queryParams.add("%" + searchValue + "%");
            }

            if (hasSearch && hasStatus) {
                query.append(" AND ");
            }

            if (hasStatus) {
                query.append("`status_status_id` = ?");
                queryParams.add(statusId);
            }
        }

        query.append(" ORDER BY `product_id` DESC");
        loadTableData();

    }

    private void searchListener() {
        searchTextField.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                searchValue = searchTextField.getText().trim();

                updateQuery(searchValue, status_id);
            }
        });
    }

    private void SortByListner() {
        selectSortCombo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String status = String.valueOf(selectSortCombo.getSelectedItem());

                status_id = (int) statusMap.get(status);
                updateQuery(searchValue, status_id);
            }

        });
    }

    private void selectRowListener() {
        ProductTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                selectRow();
            }
        });
    }

    private void selectRow() {

        int selectedRow = ProductTable.getSelectedRow();
        if (selectedRow != -1) {
            String productId = ProductTable.getValueAt(selectedRow, 0).toString();
            String status = ProductTable.getValueAt(selectedRow, 4).toString();

            if ("ACTIVE".equalsIgnoreCase(status)) {
                DisableButton.setText("Disable Product");
                productStatus = "ACTIVE";
                productID = productId;
            } else {
                DisableButton.setText("Enable Product");
                productStatus = "DEACTIVE";
                productID = productId;

            }
            DisableButton.setEnabled(true);

        } else {
            DisableButton.setEnabled(false);

        }

    }

    private void updateProductStatus() {
        if ("ACTIVE".equalsIgnoreCase(productStatus)) {
            //deactive product
            MYSQL.executeIUD("UPDATE `product` SET `status_status_id` = ? WHERE `product_id` = ?", Status.DEACTIVE.getId(), productID);
            RefreshProductTableData();
            updateCards();
        } else if ("DEACTIVE".equals(productStatus)) {
            //active product
            MYSQL.executeIUD("UPDATE `product` SET `status_status_id` = ? WHERE `product_id` = ?", Status.ACTIVE.getId(), productID);
            RefreshProductTableData();
            updateCards();

        } else {
            DisableButton.setEnabled(false);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        statscardPanel = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        AddButton = new javax.swing.JButton();
        DisableButton = new javax.swing.JButton();
        searchTextField = new javax.swing.JTextField();
        selectSortCombo = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        ProductTable = new javax.swing.JTable();

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(908, 538));

        statscardPanel.setBackground(new java.awt.Color(255, 255, 255));
        statscardPanel.setLayout(new java.awt.GridLayout(1, 3, 10, 0));

        AddButton.setText("Add Product");
        AddButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddButtonActionPerformed(evt);
            }
        });

        DisableButton.setText("Disable Product");
        DisableButton.setEnabled(false);
        DisableButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DisableButtonActionPerformed(evt);
            }
        });

        selectSortCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Sort By", "Customers", "Managers", "Product Managers" }));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(AddButton, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(DisableButton, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(searchTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(selectSortCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(selectSortCombo)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(AddButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(DisableButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(searchTextField))
                .addContainerGap())
        );

        ProductTable.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(ProductTable);
        if (ProductTable.getColumnModel().getColumnCount() > 0) {
            ProductTable.getColumnModel().getColumn(0).setPreferredWidth(20);
        }

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(statscardPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 896, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(statscardPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 272, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void AddButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddButtonActionPerformed
        ProductDialog productDialog = new ProductDialog(homePanel, ProductManagePanel.this, true);
        productDialog.setLocationRelativeTo(this);
        productDialog.setVisible(true);
    }//GEN-LAST:event_AddButtonActionPerformed

    private void DisableButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DisableButtonActionPerformed
        updateProductStatus();
    }//GEN-LAST:event_DisableButtonActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddButton;
    private javax.swing.JButton DisableButton;
    private javax.swing.JTable ProductTable;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField searchTextField;
    private javax.swing.JComboBox<String> selectSortCombo;
    private javax.swing.JPanel statscardPanel;
    // End of variables declaration//GEN-END:variables
}
