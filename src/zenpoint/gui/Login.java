package zenpoint.gui;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.FlatLightLaf;
import java.awt.Color;
import zenpoint.fonts.LoadFont;
import zenpoint.validation.Validator;
import java.sql.ResultSet;
import zenpoint.connection.MYSQL;
import zenpoint.password.PasswordHash;
import java.sql.SQLException;
import java.util.logging.Level;
import javax.swing.JOptionPane;
import zenpoint.logger.Loggers;
import static zenpoint.logger.Loggers.logger;
import zenpoint.loguser.User;

public class Login extends javax.swing.JFrame {

    /**
     * Creates new form Login
     */
    public Login() {
        initComponents();
        updateDesign();

    }

    private void updateDesign() {
        setShape(new java.awt.geom.RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 40, 40));
        bgPanel.putClientProperty(FlatClientProperties.STYLE, "arc:20");
        Headin.setFont(LoadFont.loadExo2(18, "bold"));
        loginToContinueLabel.setFont(LoadFont.loadExo2(12, "plain"));

        usernameLablel.setFont(LoadFont.loadExo2(14, "plain"));
        passwordLabel.setFont(LoadFont.loadExo2(14, "plain"));
        userNameInput.setFont(LoadFont.loadExo2(14, "plain"));
        passwordInput.setFont(LoadFont.loadExo2(14, "plain"));
        loginBtn.setFont(LoadFont.loadExo2(14, "plain"));

        userNameInput.putClientProperty(FlatClientProperties.STYLE, "arc:12");
        passwordInput.putClientProperty(FlatClientProperties.STYLE, "arc:12");
        loginBtn.putClientProperty(FlatClientProperties.STYLE, "arc:12");

    }

    private void login() {
        String email = userNameInput.getText().trim();
        String password = new String(passwordInput.getPassword());

        if (!Validator.isEmailValid(email)) {
            return;
        }
        
        try {
            ResultSet rs = MYSQL.executeSearch("SELECT * FROM `user` WHERE `email` = ?", email);
            if(rs.next() && PasswordHash.matches(password, rs.getString("password"))){
                boolean status = rs.getInt("status_status_id") == 1;
                if(status){
                    int userRole = rs.getInt("role_role_id");
                    if (!PasswordHash.isHashed(rs.getString("password"))) {
                        MYSQL.executeIUD("UPDATE `user` SET `password` = ? WHERE `user_id` = ?", PasswordHash.hash(password), rs.getInt("user_id"));
                    }
                    User.setUser(email, rs.getInt("user_id"), userRole);
                    Loggers.logger.log(Level.INFO, "User: {0} has Logged into the Application", email);
                    this.dispose();
                    new HomePanel().setVisible(true);
                }else{
                    JOptionPane.showMessageDialog(null, "Account has been suspended by Admins",
                    "Account Validation",
                    JOptionPane.WARNING_MESSAGE);
                }
            }else{
                 JOptionPane.showMessageDialog(null, "Username or Password is incorrect!",
                    "Account Validation",
                    JOptionPane.WARNING_MESSAGE);
            }

        } catch (SQLException e) {
            Loggers.logger.log(Level.SEVERE,e.toString());
        }

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        basePanel = new javax.swing.JPanel();
        bgPanel = new javax.swing.JPanel();
        usernameLablel = new javax.swing.JLabel();
        userNameInput = new javax.swing.JTextField();
        passwordLabel = new javax.swing.JLabel();
        passwordInput = new javax.swing.JPasswordField();
        loginBtn = new javax.swing.JButton();
        Headin = new javax.swing.JLabel();
        loginToContinueLabel = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Zenpoint - Login");
        setUndecorated(true);
        setResizable(false);

        basePanel.setBackground(new java.awt.Color(72, 202, 228));

        bgPanel.setBackground(new java.awt.Color(255, 255, 255));

        usernameLablel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        usernameLablel.setText("Username");

        userNameInput.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        userNameInput.setPreferredSize(new java.awt.Dimension(71, 40));

        passwordLabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        passwordLabel.setText("Password");

        passwordInput.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        loginBtn.setBackground(new java.awt.Color(52, 152, 219));
        loginBtn.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        loginBtn.setForeground(new java.awt.Color(255, 255, 255));
        loginBtn.setText("LOGIN");
        loginBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                loginBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout bgPanelLayout = new javax.swing.GroupLayout(bgPanel);
        bgPanel.setLayout(bgPanelLayout);
        bgPanelLayout.setHorizontalGroup(
            bgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bgPanelLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(bgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(loginBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 320, Short.MAX_VALUE)
                    .addComponent(userNameInput, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(usernameLablel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(passwordInput, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(passwordLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        bgPanelLayout.setVerticalGroup(
            bgPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bgPanelLayout.createSequentialGroup()
                .addGap(47, 47, 47)
                .addComponent(usernameLablel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(userNameInput, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(passwordLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(passwordInput, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(61, 61, 61)
                .addComponent(loginBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(76, Short.MAX_VALUE))
        );

        Headin.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        Headin.setForeground(new java.awt.Color(255, 255, 255));
        Headin.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Headin.setText("ZenPoint POS SYSTEM");

        loginToContinueLabel.setForeground(new java.awt.Color(255, 255, 255));
        loginToContinueLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        loginToContinueLabel.setText("Please login to continue");

        jLabel1.setBackground(new java.awt.Color(204, 204, 204));

        javax.swing.GroupLayout basePanelLayout = new javax.swing.GroupLayout(basePanel);
        basePanel.setLayout(basePanelLayout);
        basePanelLayout.setHorizontalGroup(
            basePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(basePanelLayout.createSequentialGroup()
                .addGroup(basePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(basePanelLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(basePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(loginToContinueLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 348, Short.MAX_VALUE)
                            .addComponent(Headin, javax.swing.GroupLayout.DEFAULT_SIZE, 348, Short.MAX_VALUE)
                            .addComponent(bgPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(basePanelLayout.createSequentialGroup()
                        .addGap(154, 154, 154)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        basePanelLayout.setVerticalGroup(
            basePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, basePanelLayout.createSequentialGroup()
                .addContainerGap(29, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Headin)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(loginToContinueLabel)
                .addGap(32, 32, 32)
                .addComponent(bgPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(basePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(basePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void loginBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loginBtnActionPerformed
        login();
    }//GEN-LAST:event_loginBtnActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        FlatLightLaf.setup();
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Login().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Headin;
    private javax.swing.JPanel basePanel;
    private javax.swing.JPanel bgPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JButton loginBtn;
    private javax.swing.JLabel loginToContinueLabel;
    private javax.swing.JPasswordField passwordInput;
    private javax.swing.JLabel passwordLabel;
    private javax.swing.JTextField userNameInput;
    private javax.swing.JLabel usernameLablel;
    // End of variables declaration//GEN-END:variables
}
