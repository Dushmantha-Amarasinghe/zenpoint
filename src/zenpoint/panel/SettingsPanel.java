package zenpoint.panel;

import com.formdev.flatlaf.FlatClientProperties;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Desktop;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import zenpoint.fonts.LoadFont;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Properties;
import java.util.logging.Level;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;
import javax.swing.filechooser.FileNameExtensionFilter;
import zenpoint.connection.MYSQL;
import zenpoint.password.PasswordHash;
import zenpoint.gui.Login;
import zenpoint.logger.Loggers;
import zenpoint.loguser.User;
import zenpoint.validation.Validator;

public class SettingsPanel extends javax.swing.JPanel {

    /**
     * Creates new form ProductManagePanel
     */
    private static Properties appProperties;
    File backupFile;
    String savePath;

    public SettingsPanel() {
        initComponents();
        updateDesign();
        designRoleUpdate();
        loadProperties();
    }

    private void designRoleUpdate() {
        int roleId = User.getRoleId();

        if (roleId == 2) {
            jPanel2.setVisible(true);
        }
    }

    private void loadProperties() {
        if (appProperties == null) {
            appProperties = new Properties();
        }

        String filePath = System.getProperty("user.dir") + "\\app.properties";
        try {
            FileInputStream fis = new FileInputStream(filePath);
            appProperties.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
        BackupTextField.setText(appProperties.getProperty("app.db.backup_path"));
        savePath = appProperties.getProperty("app.db.backup_path");
    }

    public void updateDesign() {
        jLabel1.setFont(LoadFont.loadExo2(18, "plain"));
        jLabel4.setFont(LoadFont.loadExo2(18, "plain"));
        jLabel5.setFont(LoadFont.loadExo2(14, "plain"));
        jLabel6.setFont(LoadFont.loadExo2(18, "plain"));
        jLabel7.setFont(LoadFont.loadExo2(14, "plain"));
        previousPTextFeild.setFont(LoadFont.loadExo2(14, "plain"));
        newPTextFeild.setFont(LoadFont.loadExo2(14, "plain"));
        confirmPTextFeild.setFont(LoadFont.loadExo2(14, "plain"));
        changePasswordBtn.setFont(LoadFont.loadExo2(14, "plain"));
        previousPTextFeild.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Old Password");
        newPTextFeild.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "New Password");
        confirmPTextFeild.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Confirm Password");
        BackupTextField.setFont(LoadFont.loadExo2(14, "plain"));
        BackupApplyBtn.setFont(LoadFont.loadExo2(14, "plain"));
        BackupChangeBtn.setFont(LoadFont.loadExo2(14, "plain"));
        RestoreTextField.setFont(LoadFont.loadExo2(14, "plain"));
        RestoreApplyBtn.setFont(LoadFont.loadExo2(14, "plain"));
        RestoreChangeBtn.setFont(LoadFont.loadExo2(14, "plain"));
        jPanel2.setVisible(false);
    }

    private void changePassword() {
        String oldPw = new String(previousPTextFeild.getPassword()).trim();
        String newPw = new String(newPTextFeild.getPassword()).trim();
        String ConPw = new String(confirmPTextFeild.getPassword()).trim();

        try {
            ResultSet rs = MYSQL.executeSearch("SELECT * FROM `user` WHERE `email` = ?", User.getName());
            if (rs.next() && PasswordHash.matches(oldPw, rs.getString("password"))) {
                if (Validator.isPasswordValid(newPw)) {
                    if (newPw.equals(ConPw)) {
                        MYSQL.executeIUD("UPDATE `user` SET `password` = ? WHERE `email` = ?", PasswordHash.hash(newPw), User.getName());
                        JOptionPane.showMessageDialog(null, "Password changed successfully", "Password Validation", JOptionPane.INFORMATION_MESSAGE);
                        previousPTextFeild.setText("");
                        newPTextFeild.setText("");
                        confirmPTextFeild.setText("");
                    } else {
                        JOptionPane.showMessageDialog(null, "Confirm Password is not matching with new Password!", "Password Validation", JOptionPane.WARNING_MESSAGE);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(null, "Old password is incorrent!", "Password Validation", JOptionPane.WARNING_MESSAGE);
            }
        } catch (SQLException e) {
            Loggers.logger.log(Level.SEVERE, e.toString());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        passowrdPanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        previousPTextFeild = new javax.swing.JPasswordField();
        newPTextFeild = new javax.swing.JPasswordField();
        confirmPTextFeild = new javax.swing.JPasswordField();
        changePasswordBtn = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        jPanel2 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        BackupTextField = new javax.swing.JTextField();
        BackupChangeBtn = new javax.swing.JButton();
        BackupApplyBtn = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        RestoreTextField = new javax.swing.JTextField();
        RestoreChangeBtn = new javax.swing.JButton();
        RestoreApplyBtn = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(908, 485));

        passowrdPanel.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setText("Change Password");

        previousPTextFeild.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        newPTextFeild.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        confirmPTextFeild.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        changePasswordBtn.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        changePasswordBtn.setText("Change Password");
        changePasswordBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                changePasswordBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout passowrdPanelLayout = new javax.swing.GroupLayout(passowrdPanel);
        passowrdPanel.setLayout(passowrdPanelLayout);
        passowrdPanelLayout.setHorizontalGroup(
            passowrdPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(passowrdPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(passowrdPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(passowrdPanelLayout.createSequentialGroup()
                        .addGroup(passowrdPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(changePasswordBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(passowrdPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(confirmPTextFeild, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel1)
                                .addGroup(passowrdPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(previousPTextFeild, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(newPTextFeild, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );
        passowrdPanelLayout.setVerticalGroup(
            passowrdPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(passowrdPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(previousPTextFeild, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(newPTextFeild, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(confirmPTextFeild, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(changePasswordBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setText("Backup Database");

        jLabel5.setFont(new java.awt.Font("Yu Gothic UI", 0, 14)); // NOI18N
        jLabel5.setText("Save Path :");

        BackupTextField.setEditable(false);
        BackupTextField.setFont(new java.awt.Font("Yu Gothic UI", 0, 14)); // NOI18N

        BackupChangeBtn.setText("Change");
        BackupChangeBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackupChangeBtnActionPerformed(evt);
            }
        });

        BackupApplyBtn.setText("Backup");
        BackupApplyBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackupApplyBtnActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setText("Restore Database");

        jLabel7.setFont(new java.awt.Font("Yu Gothic UI", 0, 14)); // NOI18N
        jLabel7.setText("File Path :");

        RestoreTextField.setEditable(false);
        RestoreTextField.setFont(new java.awt.Font("Yu Gothic UI", 0, 14)); // NOI18N

        RestoreChangeBtn.setText("Change");
        RestoreChangeBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RestoreChangeBtnActionPerformed(evt);
            }
        });

        RestoreApplyBtn.setText("Restore");
        RestoreApplyBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RestoreApplyBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BackupTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 358, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BackupChangeBtn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BackupApplyBtn))
                    .addComponent(jLabel6)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(RestoreTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 358, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(RestoreChangeBtn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(RestoreApplyBtn)))
                .addContainerGap(315, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(BackupChangeBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(BackupApplyBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(BackupTextField)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(RestoreTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(RestoreChangeBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(RestoreApplyBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(83, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(passowrdPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(passowrdPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void changePasswordBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_changePasswordBtnActionPerformed
        changePassword();
    }//GEN-LAST:event_changePasswordBtnActionPerformed


    private void BackupChangeBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackupChangeBtnActionPerformed
        JFileChooser choose = new JFileChooser();
        choose.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        choose.setAcceptAllFileFilterUsed(false);

        int option = choose.showOpenDialog(this);

        if (option == JFileChooser.APPROVE_OPTION) {
            File selectedFolder = choose.getSelectedFile();
            savePath = selectedFolder.getAbsolutePath();
            BackupTextField.setText(savePath);
            appProperties.setProperty("app.db.backup_path", savePath);

            String filePath = System.getProperty("user.dir") + "\\app.properties";
            try (FileOutputStream out = new FileOutputStream(filePath)) {
                appProperties.store(out, "Updated backup folder path");
            } catch (IOException e) {
                Loggers.logger.log(Level.SEVERE, e.toString());
            }
        }

    }//GEN-LAST:event_BackupChangeBtnActionPerformed

    private void RestoreChangeBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RestoreChangeBtnActionPerformed
        JFileChooser chooser = new JFileChooser();
        FileNameExtensionFilter filter = new FileNameExtensionFilter("Sql files only", "sql");
        chooser.setFileFilter(filter);
        int option = chooser.showOpenDialog(this);
        if (option == JFileChooser.APPROVE_OPTION) {
            backupFile = chooser.getSelectedFile();
            RestoreTextField.setText(String.valueOf(backupFile));
        }
    }//GEN-LAST:event_RestoreChangeBtnActionPerformed

    private void BackupApplyBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackupApplyBtnActionPerformed
        new Thread(new Runnable() {
            @Override
            public void run() {
                databaseBackup();
            }
        }).start();
    }//GEN-LAST:event_BackupApplyBtnActionPerformed

    private void RestoreApplyBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RestoreApplyBtnActionPerformed
        new Thread(new Runnable() {
            @Override
            public void run() {
                databaseRestore();
            }
        }).start();
    }//GEN-LAST:event_RestoreApplyBtnActionPerformed

    private void databaseRestore() {
        String mysqlPath = appProperties.getProperty("app.db.mysql_path");
        String database = appProperties.getProperty("app.db.name");
        String backupFilePath = String.valueOf(backupFile);
        
        if (backupFile == null || backupFilePath.isBlank() || backupFilePath.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Restore sql file not found!", "Restore", JOptionPane.INFORMATION_MESSAGE);
        } else {
            try {
                List<String> command = Arrays.asList(
                        mysqlPath,
                        "--defaults-extra-file=mysql.cnf",
                        database
                );

                ProcessBuilder builder = new ProcessBuilder(command);
                builder.redirectInput(new File(backupFilePath));
                builder.redirectErrorStream(true);

                Process process = builder.start();
                BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                while (reader.readLine() != null) {
                }
                int result = process.waitFor();
                if (result == 0) {
                    JOptionPane.showMessageDialog(null, "Backup restore successfully", "Restore Successful", JOptionPane.INFORMATION_MESSAGE);

                } else {
                    JOptionPane.showMessageDialog(null, "Could not restore the backup", "Restore Failed", JOptionPane.WARNING_MESSAGE);
                }
            } catch (IOException | InterruptedException e) {
                Loggers.logger.log(Level.SEVERE, e.toString());
            }
        }

    }

    private void databaseBackup() {
        String dumpPath = appProperties.getProperty("app.db.mysqldump_path");
        String database = appProperties.getProperty("app.db.name");

        try {

            String backupPath = appProperties.getProperty("app.db.backup_path");
            if (backupPath.isBlank() || backupPath.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Backup Path not found!", "Backup", JOptionPane.INFORMATION_MESSAGE);
            } else {

                String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
                String backupFileName = savePath + "\\" + database + "_" + timestamp + ".sql";

                List<String> command = Arrays.asList(
                        dumpPath,
                        "--defaults-extra-file=mysql.cnf",
                        database
                );
                ProcessBuilder builder = new ProcessBuilder(command);
                builder.redirectOutput(new File(backupFileName));

                Process process = builder.start();
                int result = process.waitFor();

                if (result == 0) {
                    // Custom option buttons
                    Object[] options = {"Show", "OK"};

                    int choice = JOptionPane.showOptionDialog(
                            null,
                            "Database backup created successfully.",
                            "Backup Successful",
                            JOptionPane.DEFAULT_OPTION,
                            JOptionPane.INFORMATION_MESSAGE,
                            null,
                            options,
                            options[1]
                    );

                    // If "Show" clicked, open the folder
                    if (choice == 0) {
                        try {
                            File folder = new File(savePath);
                            if (folder.exists()) {
                                Desktop.getDesktop().open(folder);
                            }
                        } catch (IOException ioEx) {
                            JOptionPane.showMessageDialog(null, "Unable to open folder.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }

                    Loggers.logger.log(Level.INFO, "Database Backup Created");
                } else {
                    JOptionPane.showMessageDialog(null, "Database backup failed", "Backup Unsuccessful", JOptionPane.WARNING_MESSAGE);
                    Loggers.logger.log(Level.WARNING, "Database Backup could not create!");
                }
            }
        } catch (IOException | InterruptedException e) {
            Loggers.logger.log(Level.SEVERE, e.toString());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BackupApplyBtn;
    private javax.swing.JButton BackupChangeBtn;
    private javax.swing.JTextField BackupTextField;
    private javax.swing.JButton RestoreApplyBtn;
    private javax.swing.JButton RestoreChangeBtn;
    private javax.swing.JTextField RestoreTextField;
    private javax.swing.JButton changePasswordBtn;
    private javax.swing.JPasswordField confirmPTextFeild;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JPasswordField newPTextFeild;
    private javax.swing.JPanel passowrdPanel;
    private javax.swing.JPasswordField previousPTextFeild;
    // End of variables declaration//GEN-END:variables
}
