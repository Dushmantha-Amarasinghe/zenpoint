package zenpoint.panel;

import com.formdev.flatlaf.FlatClientProperties;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;
import java.sql.SQLException;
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
import zenpoint.connection.MYSQL;
import zenpoint.password.PasswordHash;
import zenpoint.dialog.UserDialog;
import zenpoint.entity.Role;
import zenpoint.entity.Status;
import zenpoint.fonts.LoadFont;
import zenpoint.gui.HomePanel;
import zenpoint.logger.Loggers;
import zenpoint.password.GeneratePasswords;

public class UserManagePanel extends javax.swing.JPanel {

    private final HomePanel homePanel;
    private String userID;
    private String userStatus;
    private final HashMap<String, Integer> roleMap;

    private StringBuilder query = new StringBuilder();
    private final java.util.List<Object> queryParams = new java.util.ArrayList<>();

    private int totalUserNumber;
    private int activeUserNumber;
    private int deactiveUserNumber;
    private final String baseQuery = "SELECT * FROM `user` INNER JOIN `status` ON `user`.status_status_id = `status`.status_id "
            + "INNER JOIN `role` ON `user`.role_role_id = `role`.role_id";
    private int role_id;
    private String searchValue;

    public UserManagePanel(HomePanel panel) {
        this.homePanel = panel;
        roleMap = new HashMap();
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
        StockTable.setFont(LoadFont.loadExo2(14, "plain"));
        selectSortCombo.setFont(LoadFont.loadExo2(14, "plain"));
        resetPasswordBtn.setFont(LoadFont.loadExo2(14, "plain"));
        searchTextField.setFont(LoadFont.loadExo2(14, "plain"));
        searchTextField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Search [email/name]");

        selectSortCombo.putClientProperty(FlatClientProperties.STYLE, "");

        StockTable.putClientProperty(FlatClientProperties.STYLE, ""
                + "showHorizontalLines:true;"
                + "showVerticalLines:true;"
                + "selectionBackground:$Table.selectionBackground;"
                + "selectionForeground:$Table.selectionForeground;"
                + "rowHeight:30;");

        JTableHeader header = StockTable.getTableHeader();
        header.setFont(LoadFont.loadExo2(14, "bold"));

        DefaultTableCellRenderer cellRender = new DefaultTableCellRenderer();
        cellRender.setHorizontalAlignment(JLabel.CENTER);
        StockTable.setDefaultRenderer(Object.class, cellRender);

    }

    private void updateCards() {
        statscardPanel.removeAll();
        statscardPanel.add(createCard("Total Users", String.valueOf(totalUserNumber), new Color(0, 100, 200)));
        statscardPanel.add(createCard("Inactive USers", String.valueOf(deactiveUserNumber), new Color(72, 202, 228)));
        statscardPanel.add(createCard("Active Users", String.valueOf(activeUserNumber), new Color(255, 159, 28)));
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

        // Value label
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(LoadFont.loadExo2(26, "bold"));
        valueLabel.setForeground(valueColor);
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    private void loadSortBy() {
        Role[] role = Role.values();
        selectSortCombo.removeAllItems();
        selectSortCombo.addItem("Sort By");
        roleMap.put("Sort By", 0);
        for (Role s : role) {
            selectSortCombo.addItem(String.valueOf(s));
            roleMap.put(String.valueOf(s), s.getId());
        }
    }

    public HashMap getRoleMap() {
        return roleMap;
    }

    public void RefreshUserTableData() {
        loadTableData();
    }

    public void RefreshUserCards() {
        updateCards();
    }

    private void loadTableData() {

        try {

            ResultSet rs = MYSQL.executeSearch(query.toString(), queryParams.toArray());
            DefaultTableModel dtm = (DefaultTableModel) StockTable.getModel();
            dtm.setRowCount(0);
            while (rs.next()) {
                Vector<String> v = new Vector();

                String user_id = rs.getString("user_id");
                String u_name = rs.getString("u_name");
                String email = rs.getString("email");
                String password = "********";
                String mobile = rs.getString("mobile");
                String role = rs.getString("role_name");
                String status = rs.getString("status");
                v.add(user_id);
                v.add(u_name);
                v.add(email);
                v.add(password);
                v.add(mobile);
                v.add(role);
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
        totalUserNumber = 0;
        activeUserNumber = 0;
        deactiveUserNumber = 0;
        try {
            ResultSet rs = MYSQL.executeSearch(baseQuery);

            while (rs.next()) {

                String status = rs.getString("status");

                totalUserNumber++;
                if ("ACTIVE".equalsIgnoreCase(status)) {
                    activeUserNumber++;
                } else if ("DEACTIVE".equalsIgnoreCase(status)) {
                    deactiveUserNumber++;
                }

            }
        } catch (SQLException e) {
            Loggers.logger.log(Level.SEVERE,e.toString());
        }
    }

    private void updateQuery(String searchValue, int roleId) {
        query.setLength(0);
        queryParams.clear();
        query.append(baseQuery);

        boolean hasSearch = searchValue != null && !searchValue.isBlank();
        boolean hasRole = roleId != 0;

        if (hasSearch || hasRole) {
            query.append(" WHERE ");

            if (hasSearch) {
                query.append("(`u_name` LIKE ? OR `email` LIKE ?)");
                queryParams.add("%" + searchValue + "%");
                queryParams.add("%" + searchValue + "%");
            }

            if (hasSearch && hasRole) {
                query.append(" AND ");
            }

            if (hasRole) {
                query.append("`role_role_id` = ?");
                queryParams.add(roleId);
            }
        }

        query.append(" ORDER BY `user_id` DESC");
        loadTableData();

    }

    private void searchListener() {
        searchTextField.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                searchValue = searchTextField.getText().trim();

                updateQuery(searchValue, role_id);
            }
        });
    }

    private void SortByListner() {
        selectSortCombo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String role = String.valueOf(selectSortCombo.getSelectedItem());

                role_id = (int) roleMap.get(role);
                updateQuery(searchValue, role_id);
            }

        });
    }

    private void selectRowListener() {
        StockTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                selectRow();
            }
        });
    }

    private void selectRow() {
        int selectedRow = StockTable.getSelectedRow();
        if (selectedRow != -1) {
            String userId = StockTable.getValueAt(selectedRow, 0).toString();
            String status = StockTable.getValueAt(selectedRow, 6).toString();

            if ("ACTIVE".equalsIgnoreCase(status)) {
                DisableButton.setText("Disable User");
                userStatus = "ACTIVE";
                userID = userId;
            } else {
                DisableButton.setText("Enable User");
                userStatus = "DEACTIVE";
                userID = userId;

            }
            DisableButton.setEnabled(true);
            resetPasswordBtn.setEnabled(true);

        } else {
            DisableButton.setEnabled(false);
            resetPasswordBtn.setEnabled(false);
        }
    }

    private void updateUserStatus() {
        if ("ACTIVE".equalsIgnoreCase(userStatus)) {
            //deactive product
            MYSQL.executeIUD("UPDATE `user` SET `status_status_id` = ? WHERE `user_id` = ?", Status.DEACTIVE.getId(), userID);
            RefreshUserTableData();
            updateCards();
        } else if ("DEACTIVE".equals(userStatus)) {
            //active product
            MYSQL.executeIUD("UPDATE `user` SET `status_status_id` = ? WHERE `user_id` = ?", Status.ACTIVE.getId(), userID);
            RefreshUserTableData();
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
        selectSortCombo = new javax.swing.JComboBox<>();
        searchTextField = new javax.swing.JTextField();
        resetPasswordBtn = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        StockTable = new javax.swing.JTable();

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(908, 538));

        statscardPanel.setBackground(new java.awt.Color(255, 255, 255));
        statscardPanel.setLayout(new java.awt.GridLayout(1, 3, 10, 0));

        AddButton.setText("Add New User");
        AddButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddButtonActionPerformed(evt);
            }
        });

        DisableButton.setText("Disable User");
        DisableButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DisableButtonActionPerformed(evt);
            }
        });

        selectSortCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Sort By", "Customers", "Managers", "Product Managers" }));

        resetPasswordBtn.setText("Reset Password");
        resetPasswordBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                resetPasswordBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(AddButton, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(DisableButton, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(resetPasswordBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(searchTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(selectSortCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(resetPasswordBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(AddButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(DisableButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(selectSortCombo)
                    .addComponent(searchTextField))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        StockTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "User ID", "Name", "Email", "Password", "Mobile", "Role", "Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(StockTable);
        if (StockTable.getColumnModel().getColumnCount() > 0) {
            StockTable.getColumnModel().getColumn(0).setPreferredWidth(20);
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
        UserDialog userDialog = new UserDialog(homePanel, UserManagePanel.this, true);
        userDialog.setLocationRelativeTo(this);
        userDialog.setVisible(true);
    }//GEN-LAST:event_AddButtonActionPerformed

    private void DisableButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DisableButtonActionPerformed
        updateUserStatus();
    }//GEN-LAST:event_DisableButtonActionPerformed

    private void resetPasswordBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_resetPasswordBtnActionPerformed
        String newPassword = GeneratePasswords.generate();
        MYSQL.executeIUD("UPDATE `user` SET `password` = ? WHERE `user_id` = ?", PasswordHash.hash(newPassword), userID);
        javax.swing.JOptionPane.showMessageDialog(null, "New password: " + newPassword + "\nGive it to the user. It is not shown again.", "Password Reset", javax.swing.JOptionPane.INFORMATION_MESSAGE);
        RefreshUserTableData();
    
    }//GEN-LAST:event_resetPasswordBtnActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddButton;
    private javax.swing.JButton DisableButton;
    private javax.swing.JTable StockTable;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton resetPasswordBtn;
    private javax.swing.JTextField searchTextField;
    private javax.swing.JComboBox<String> selectSortCombo;
    private javax.swing.JPanel statscardPanel;
    // End of variables declaration//GEN-END:variables

}
