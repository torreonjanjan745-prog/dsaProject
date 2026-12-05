 package commerce;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.swing.JOptionPane;
import javax.swing.JOptionPane;
public class ser extends javax.swing.JFrame {
    
  
    public ser() {
        initComponents();
         setResizable(false);
      // DESIGN
java.awt.Color grayBorder = new java.awt.Color(220, 220, 220);
javax.swing.border.Border niceBorder = javax.swing.BorderFactory.createCompoundBorder(
    javax.swing.BorderFactory.createLineBorder(grayBorder, 1, true),
    javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10)
);

txtFirstname.setBorder(niceBorder);
txtUsername.setBorder(niceBorder);
txtEmailAdd.setBorder(niceBorder);
txtPassword.setBorder(niceBorder);
txtConfirm.setBorder(niceBorder);

btnCreate.setBackground(new java.awt.Color(255, 106, 0));
btnCreate.setForeground(new java.awt.Color(255, 255, 255));
btnCreate.setFocusPainted(false);
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtFirstname = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        txtUser = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        txtUsername = new javax.swing.JLabel();
        txtEmailAdd = new javax.swing.JLabel();
        txtPassword = new javax.swing.JLabel();
        txtConfirm = new javax.swing.JLabel();
        btnCreate = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        checkbox = new javax.swing.JCheckBox();
        jLabel5 = new javax.swing.JLabel();
        txtPasswords = new javax.swing.JPasswordField();
        txtCon = new javax.swing.JPasswordField();
        jPanel1 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/creates.jpg"))); // NOI18N
        jLabel1.setText("jLabel1");

        jLabel2.setText("jLabel2");

        jLabel8.setText("jLabel8");

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/LOGS.jpg"))); // NOI18N

        jLabel6.setText("jLabel6");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("CREATE YOUR ACCOUNT ");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 20, 340, 20));

        txtFirstname.setBackground(new java.awt.Color(0, 0, 0));
        txtFirstname.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtFirstname.setForeground(new java.awt.Color(255, 255, 255));
        txtFirstname.setText("First Name : ");
        getContentPane().add(txtFirstname, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, 110, 20));

        txtName.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtName.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        getContentPane().add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 60, 250, 30));

        txtUser.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        getContentPane().add(txtUser, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 100, 250, 30));

        txtEmail.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        getContentPane().add(txtEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 140, 250, 30));

        txtUsername.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtUsername.setForeground(new java.awt.Color(255, 255, 255));
        txtUsername.setText("Username : ");
        getContentPane().add(txtUsername, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 100, 30));

        txtEmailAdd.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtEmailAdd.setForeground(new java.awt.Color(255, 255, 255));
        txtEmailAdd.setText("Email Address :");
        getContentPane().add(txtEmailAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, 100, 30));

        txtPassword.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtPassword.setForeground(new java.awt.Color(255, 255, 255));
        txtPassword.setText("Password :");
        getContentPane().add(txtPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 180, 90, 30));

        txtConfirm.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtConfirm.setForeground(new java.awt.Color(255, 255, 255));
        txtConfirm.setText("Confirm Password : ");
        getContentPane().add(txtConfirm, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 220, 120, 30));

        btnCreate.setBackground(new java.awt.Color(255, 153, 0));
        btnCreate.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnCreate.setText("CREATE ACCOUNT");
        btnCreate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCreateActionPerformed(evt);
            }
        });
        getContentPane().add(btnCreate, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 340, 290, 50));

        jLabel9.setText("jLabel9");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 110, -1, -1));

        checkbox.setBackground(new java.awt.Color(0, 0, 0));
        checkbox.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        checkbox.setForeground(new java.awt.Color(255, 255, 255));
        checkbox.setText("I Agree To Terms & Conditions");
        checkbox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                checkboxActionPerformed(evt);
            }
        });
        getContentPane().add(checkbox, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 280, 210, -1));
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        txtPasswords.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        getContentPane().add(txtPasswords, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 180, 250, 30));

        txtCon.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        getContentPane().add(txtCon, new org.netbeans.lib.awtextra.AbsoluteConstraints(151, 220, 250, 30));

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/BACKFROUND.jpg"))); // NOI18N
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -6, 470, 430));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 470, 420));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCreateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreateActionPerformed
       String unangPangalan = txtName.getText().trim();
        String tawag = txtUser.getText().trim();
        String Email = txtEmail.getText().trim();
        String pass = new String(txtPasswords.getPassword()).trim();
        String confirm = new String(txtCon.getPassword()).trim();
        
        

        if (unangPangalan.isEmpty() || tawag.isEmpty() || Email.isEmpty() || pass.isEmpty() || confirm.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please Complete All Fields!");
            return;
        }
        if (!unangPangalan.matches("[a-zA-Z ]+")) {
            JOptionPane.showMessageDialog(this, "Name Only! Numbers Are Not Allowed!");
            txtName.requestFocus(); return;
        }
        if (tawag.length() < 4) {
            JOptionPane.showMessageDialog(this, "Username Must Be At Least 4 Characters!");
            txtUser.requestFocus(); return;
        }
        if (!Email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            JOptionPane.showMessageDialog(this, "Invalid Email Address!");
            txtEmail.requestFocus(); return;
        }
        if (pass.length() < 6) {
            JOptionPane.showMessageDialog(this, "Password Must Contain 6 Characters And Above!");
            txtPass.requestFocus(); return;
        }
        if (!pass.equals(confirm)) {
            JOptionPane.showMessageDialog(this, "Passwords Do Not Match! Try Again.");
            txtCon.setText(""); txtCon.requestFocus(); return;
        }
        if (!checkbox.isSelected()) {
            JOptionPane.showMessageDialog(this, "Please agree to Terms & Conditions first!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Diri na mag-hash, human na sa tanan check
        String hashedPassword = hashPassword(pass);
        if (hashedPassword == null) {
            JOptionPane.showMessageDialog(this, "Failed to secure password!");
            return;
        }

        String sql = "INSERT INTO accounts (full_name, username, email, password) VALUES (?, ?, ?, ?)";
        try (java.sql.Connection con = database.connect()) {
            if (con == null) {
                JOptionPane.showMessageDialog(this, "DATABASE CONNECTION FAILED!");
                return;
            }
            try (java.sql.PreparedStatement pst = con.prepareStatement(sql)) {
                pst.setString(1, unangPangalan);
                pst.setString(2, tawag);
                pst.setString(3, Email);
                pst.setString(4, hashedPassword);
                int result = pst.executeUpdate();
                if (result > 0) {
                    JOptionPane.showMessageDialog(this, "WELCOME " + unangPangalan + "!\n\nUsername: " + tawag + "\nEmail: " + Email + "\n\nACCOUNT CREATED SUCCESSFULLY!");
                    txtName.setText(""); txtUser.setText(""); txtEmail.setText(""); txtPasswords.setText(""); txtCon.setText("");
                    checkbox.setSelected(false);
                    login loginForm = new login();
                    loginForm.setVisible(true);
                    this.dispose();
                }
            }
        } catch (java.sql.SQLException e) {
            if ("23000".equals(e.getSQLState())) {
                JOptionPane.showMessageDialog(this, "Username or Email Already Exists!");
            } else {
                JOptionPane.showMessageDialog(this, "DATABASE ERROR: " + e.getMessage());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "ERROR: " + e.getMessage());
        }
    }

    // ==========================================================
    // HASH PASSWORD METHOD - DIRI SA GAWAS SA BUTTON, SULOD SA CLASS
    // MAO NI ANG NAWALA NIMO, MAO NA PULA ANG hashPassword
    // ==========================================================
    private String hashPassword(String password) {
        try {
            java.security.MessageDigest digest = java.security.MessageDigest.getInstance("SHA-256");
            byte[] passwordBytes = password.getBytes(java.nio.charset.StandardCharsets.UTF_8);
            byte[] hashedBytes = digest.digest(passwordBytes);
            StringBuilder hashedPassword = new StringBuilder();
            for (byte value : hashedBytes) {
                hashedPassword.append(String.format("%02x", value & 0xff));
            }
            return hashedPassword.toString();
        } catch (java.security.NoSuchAlgorithmException e) {
            JOptionPane.showMessageDialog(this, "Unable to secure password: " + e.getMessage(), "Password Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            new ser().setVisible(true);
        });
    }//GEN-LAST:event_btnCreateActionPerformed

    private void checkboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkboxActionPerformed
   

if (!checkbox.isSelected()) {

    JOptionPane.showMessageDialog(
        this,
        "Please agree to Terms & Conditions first!",
        "Warning",
        JOptionPane.WARNING_MESSAGE
    );

    return;
}

   try (java.sql.Connection con = database.connect()) {

    if (con == null) {
        javax.swing.JOptionPane.showMessageDialog(this,
            "DATABASE CONNECTION FAILED!");
        return;
    }

    // Ilagay dito ang database code mo

} catch (java.sql.SQLException e) {

    javax.swing.JOptionPane.showMessageDialog(this,
        "DATABASE ERROR: " + e.getMessage());

} catch (Exception e) {

    javax.swing.JOptionPane.showMessageDialog(this,
        "ERROR: " + e.getMessage());
 }
 
    }//GEN-LAST:event_checkboxActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCreate;
    private javax.swing.JCheckBox checkbox;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPasswordField txtCon;
    private javax.swing.JLabel txtConfirm;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JLabel txtEmailAdd;
    private javax.swing.JLabel txtFirstname;
    private javax.swing.JTextField txtName;
    private javax.swing.JLabel txtPassword;
    private javax.swing.JPasswordField txtPasswords;
    private javax.swing.JTextField txtUser;
    private javax.swing.JLabel txtUsername;
    // End of variables declaration//GEN-END:variables
}


