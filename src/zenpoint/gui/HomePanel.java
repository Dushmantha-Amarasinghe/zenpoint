package zenpoint.gui;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.FlatLightLaf;
import com.formdev.flatlaf.util.SwingUtils;
import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.Panel;
import java.awt.Point;
import java.util.logging.Level;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import zenpoint.fonts.LoadFont;
import zenpoint.logger.Loggers;
import zenpoint.loguser.User;
import zenpoint.panel.BillingPanel;
import zenpoint.panel.DashboardPanel;
import zenpoint.panel.ProductManagePanel;
import zenpoint.panel.ReportPanel;
import zenpoint.panel.SettingsPanel;
import zenpoint.panel.StockManagePanel;
import zenpoint.panel.UserManagePanel;

public class HomePanel extends javax.swing.JFrame {

    private DashboardPanel dashBoardPanel;
    private ProductManagePanel productManagePanel;
    private StockManagePanel stockManagePanel;
    private UserManagePanel userManagePanel;
    private ReportPanel reportPanel;
    private SettingsPanel settingsPanel;
    private BillingPanel billingPanel;

    public HomePanel() {
        initComponents();
        updateDesign();
        loadPanels();
        changePanel(dashBoardPanel, dashboardBtn, "ZenPoint Dashboard");
        designRoleUpdate();
    }

    private void updateDesign() {

        setMinimumSize(new Dimension(1250, 600));
        navigationPanel.setPreferredSize(new Dimension(192, 272));

        mainLabel.setFont(LoadFont.loadExo2(18, "bold"));
        logoutBtn.setFont(LoadFont.loadExo2(14, "bold"));
        profileEmailLabel.setFont(LoadFont.loadExo2(14, "bold"));

        // Color scheme
        Color primaryColor = new Color(72, 202, 228);

        // Main panel styling
        navigationPanel.setBackground(new Color(245, 247, 250));
        headerPanel.setBackground(primaryColor);

        // active dashboard btn with styling
        changeCurrentButton(dashboardBtn);

        // Logout button styling
        logoutBtn.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc:5;"
                + "borderWidth:0;"
                + "focusWidth:0;"
                + "innerFocusWidth:0;"
                + "background:#0077B6;"
                + "foreground:#ffffff;"
                + "hoverBackground:#005f8c;"
        );

    }

    private void loadPanels() {

        this.dashBoardPanel = new DashboardPanel();
        this.productManagePanel = new ProductManagePanel(this);
        this.stockManagePanel = new StockManagePanel(this,dashBoardPanel);
        this.userManagePanel = new UserManagePanel(this);
        this.reportPanel = new ReportPanel();
        this.settingsPanel = new SettingsPanel();
        this.billingPanel = new BillingPanel(dashBoardPanel);

        jScrollPane1.getVerticalScrollBar().setUnitIncrement(20);

    }

    private void changeCurrentButton(JButton btn) {
        JButton[] sidebarButtons = {dashboardBtn, productManageBtn, stockManageBtn,
            billingBtn, reportBtn, manageUserBtn, SettingsBtn};

        for (JButton button : sidebarButtons) {
            button.putClientProperty(FlatClientProperties.STYLE, ""
                    + "arc:0;"
                    + "borderWidth:0;"
                    + "focusWidth:0;"
                    + "innerFocusWidth:0;"
                    + "background:$Component.background;"
                    + "foreground:#4a4a4a;"
                    + "hoverBackground:#e6f7ff;"
                    + "selectedBackground:#d0ebff;"
                    + "selectedForeground:#0077b6;"
            );
            button.setHorizontalAlignment(SwingConstants.LEFT);
            button.setMargin(new Insets(5, 15, 5, 5));
            button.setFont(LoadFont.loadExo2(14, "plain"));
        }

        // Highlight the current dashboard button
        btn.putClientProperty(FlatClientProperties.STYLE, ""
                + "arc:0;"
                + "borderWidth:0;"
                + "focusWidth:0;"
                + "innerFocusWidth:0;"
                + "background:#d0ebff;"
                + "foreground:#0077b6;"
                + "hoverBackground:#e6f7ff;"
        );

    }

    private void designRoleUpdate() {
        int roleId = User.getRoleId();
        profileEmailLabel.setText(User.getName());
        if (roleId == 1) {

            dashboardBtn.setVisible(false);
            productManageBtn.setVisible(false);
            stockManageBtn.setVisible(false);
            manageUserBtn.setVisible(false);
            reportBtn.setVisible(false);
            changePanel(billingPanel, billingBtn, "ZenPoint Billing");
        } else if (roleId == 3) {
            dashboardBtn.setVisible(false);
            manageUserBtn.setVisible(false);
            reportBtn.setVisible(false);
            changePanel(productManagePanel, productManageBtn, "ZenPoint Manage Products");
        } else if (roleId == 0) {
            JOptionPane.showMessageDialog(null, "There was a problem in logging, Please try again",
                    "Account Validation",
                    JOptionPane.WARNING_MESSAGE);
            User.ClearUser();

            SwingUtilities.invokeLater(() -> {
                setDefaultCloseOperation(DISPOSE_ON_CLOSE);
                this.dispose();
                new Login().setVisible(true);
            });
        }
    }

    private void logout() {
        Loggers.logger.log(Level.INFO, "User: {0} has Logout from the Application", User.getName());
        User.ClearUser();

        SwingUtilities.invokeLater(() -> {
            setDefaultCloseOperation(DISPOSE_ON_CLOSE);
            this.dispose();
            new Login().setVisible(true);
        });
    }

    //changePanel
    private void changePanel(JPanel panel, JButton button, String label) {
        jScrollPane1.setViewportView(panel);
        changeCurrentButton(button);
        mainLabel.setText(label);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        navigationPanel = new javax.swing.JPanel();
        dashboardBtn = new javax.swing.JButton();
        productManageBtn = new javax.swing.JButton();
        stockManageBtn = new javax.swing.JButton();
        billingBtn = new javax.swing.JButton();
        reportBtn = new javax.swing.JButton();
        manageUserBtn = new javax.swing.JButton();
        SettingsBtn = new javax.swing.JButton();
        headerPanel = new javax.swing.JPanel();
        mainLabel = new javax.swing.JLabel();
        logoutBtn = new javax.swing.JButton();
        profileEmailLabel = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(1300, 600));

        navigationPanel.setBackground(new java.awt.Color(255, 255, 255));
        navigationPanel.setMinimumSize(new java.awt.Dimension(192, 272));

        dashboardBtn.setText("DashBoard");
        dashboardBtn.setBorder(null);
        dashboardBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dashboardBtnActionPerformed(evt);
            }
        });

        productManageBtn.setText("Product Manage");
        productManageBtn.setBorder(null);
        productManageBtn.setPreferredSize(new java.awt.Dimension(57, 16));
        productManageBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                productManageBtnActionPerformed(evt);
            }
        });

        stockManageBtn.setText("Stock Manage");
        stockManageBtn.setBorder(null);
        stockManageBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                stockManageBtnActionPerformed(evt);
            }
        });

        billingBtn.setText("Billing");
        billingBtn.setBorder(null);
        billingBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                billingBtnActionPerformed(evt);
            }
        });

        reportBtn.setText("Reports");
        reportBtn.setBorder(null);
        reportBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                reportBtnActionPerformed(evt);
            }
        });

        manageUserBtn.setText("Manage Users");
        manageUserBtn.setBorder(null);
        manageUserBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                manageUserBtnActionPerformed(evt);
            }
        });

        SettingsBtn.setText("Settings");
        SettingsBtn.setBorder(null);
        SettingsBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SettingsBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout navigationPanelLayout = new javax.swing.GroupLayout(navigationPanel);
        navigationPanel.setLayout(navigationPanelLayout);
        navigationPanelLayout.setHorizontalGroup(
            navigationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(dashboardBtn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(productManageBtn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(stockManageBtn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 192, Short.MAX_VALUE)
            .addComponent(billingBtn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(manageUserBtn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(reportBtn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(SettingsBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        navigationPanelLayout.setVerticalGroup(
            navigationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(navigationPanelLayout.createSequentialGroup()
                .addComponent(dashboardBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(productManageBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(stockManageBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(billingBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(reportBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(manageUserBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(SettingsBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        headerPanel.setBackground(new java.awt.Color(72, 202, 228));
        headerPanel.setPreferredSize(new java.awt.Dimension(688, 60));

        mainLabel.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        mainLabel.setForeground(new java.awt.Color(255, 255, 255));
        mainLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        mainLabel.setText("ZenPoint DashBoard");

        logoutBtn.setBackground(new java.awt.Color(0, 153, 204));
        logoutBtn.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        logoutBtn.setForeground(new java.awt.Color(255, 255, 255));
        logoutBtn.setText("Logout");
        logoutBtn.setBorder(null);
        logoutBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                logoutBtnActionPerformed(evt);
            }
        });

        profileEmailLabel.setForeground(new java.awt.Color(255, 255, 255));
        profileEmailLabel.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        profileEmailLabel.setText("Email");

        javax.swing.GroupLayout headerPanelLayout = new javax.swing.GroupLayout(headerPanel);
        headerPanel.setLayout(headerPanelLayout);
        headerPanelLayout.setHorizontalGroup(
            headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(headerPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(mainLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 677, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(profileEmailLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(logoutBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        headerPanelLayout.setVerticalGroup(
            headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(headerPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(logoutBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 42, Short.MAX_VALUE)
                        .addComponent(profileEmailLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(mainLabel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(10, Short.MAX_VALUE))
        );

        jScrollPane1.setBorder(null);
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(navigationPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(headerPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 987, Short.MAX_VALUE)
                    .addComponent(jScrollPane1)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(navigationPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addComponent(headerPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 542, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void dashboardBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dashboardBtnActionPerformed
        changePanel(dashBoardPanel, dashboardBtn, "ZenPoint Dashboard");
    }//GEN-LAST:event_dashboardBtnActionPerformed

    private void productManageBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_productManageBtnActionPerformed
        changePanel(productManagePanel, productManageBtn, "ZenPoint Manage Products");
    }//GEN-LAST:event_productManageBtnActionPerformed

    private void stockManageBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_stockManageBtnActionPerformed
        changePanel(stockManagePanel, stockManageBtn, "ZenPoint Manage Stocks");
    }//GEN-LAST:event_stockManageBtnActionPerformed

    private void manageUserBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_manageUserBtnActionPerformed
        changePanel(userManagePanel, manageUserBtn, "ZenPoint Manage Users");
    }//GEN-LAST:event_manageUserBtnActionPerformed

    private void reportBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reportBtnActionPerformed
        changePanel(reportPanel, reportBtn, "ZenPoint Manage Reports");
    }//GEN-LAST:event_reportBtnActionPerformed

    private void SettingsBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SettingsBtnActionPerformed
        changePanel(settingsPanel, SettingsBtn, "ZenPoint Settings");
    }//GEN-LAST:event_SettingsBtnActionPerformed

    private void billingBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_billingBtnActionPerformed

        changePanel(billingPanel, billingBtn, "ZenPoint Billing");
    }//GEN-LAST:event_billingBtnActionPerformed

    private void logoutBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutBtnActionPerformed
        logout();
    }//GEN-LAST:event_logoutBtnActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        FlatLightLaf.setup();
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new HomePanel().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton SettingsBtn;
    private javax.swing.JButton billingBtn;
    private javax.swing.JButton dashboardBtn;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton logoutBtn;
    private javax.swing.JLabel mainLabel;
    private javax.swing.JButton manageUserBtn;
    private javax.swing.JPanel navigationPanel;
    private javax.swing.JButton productManageBtn;
    private javax.swing.JLabel profileEmailLabel;
    private javax.swing.JButton reportBtn;
    private javax.swing.JButton stockManageBtn;
    // End of variables declaration//GEN-END:variables
}
