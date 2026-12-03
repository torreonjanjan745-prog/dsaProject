
package commerce;
import javax.swing.JOptionPane;
public class ser extends javax.swing.JFrame {
    
  
    public ser() {
        initComponents();
         setResizable(false);
        // PAGANDAHIN LAHAT NG TEXTFIELD - ISANG BAGSKAN!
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
        jLabel3 = new javax.swing.JLabel();
        txtFirstname = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        txtUser = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        txtPass = new javax.swing.JTextField();
        txtCon = new javax.swing.JTextField();
        txtUsername = new javax.swing.JLabel();
        txtEmailAdd = new javax.swing.JLabel();
        txtPassword = new javax.swing.JLabel();
        txtConfirm = new javax.swing.JLabel();
        btnCreate = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        checkbox = new javax.swing.JCheckBox();
        jLabel5 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/creates.jpg"))); // NOI18N
        jLabel1.setText("jLabel1");

        jLabel2.setText("jLabel2");

        jLabel8.setText("jLabel8");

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

        txtName.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        getContentPane().add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 60, 250, 30));
        getContentPane().add(txtUser, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 100, 250, 30));
        getContentPane().add(txtEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 140, 250, 30));
        getContentPane().add(txtPass, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 180, 250, 30));
        getContentPane().add(txtCon, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 220, 250, 30));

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
        getContentPane().add(btnCreate, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 330, 290, 50));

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
        getContentPane().add(checkbox, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 270, 210, -1));
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/commerce/LOGS.jpg"))); // NOI18N
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(-20, -30, 480, 450));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCreateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreateActionPerformed
  String unangPangalan =txtName.getText().trim();
  String tawag = txtUser.getText().trim();
  String Email= txtEmail.getText().trim();
  String pass = txtPass.getText();
  String confirm = txtCon.getText();
    
    
    // CHECK KUNG MAY KULANG!
   // 1. WALANG DAPAT BAKANTE!
if (unangPangalan.isEmpty() || tawag.isEmpty() || Email.isEmpty() || pass.isEmpty() || confirm.isEmpty()) {
    javax.swing.JOptionPane.showMessageDialog(this, "Pleasse Complete Your Full Name");
    return;
}

// 2. UNANG PANGALAN - BAWAL NUMERO!
if (!unangPangalan.matches("[a-zA-Z ]+")) {
    javax.swing.JOptionPane.showMessageDialog(this, "Cici, Pangalan lang! Bawal numero!");
    txtName.requestFocus();
    return;
}

// 3. TAWAG / USERNAME - DAPAT 4 PATAAS!
if (tawag.length() < 4) {
    javax.swing.JOptionPane.showMessageDialog(this, "Username Must Atleast 4 Characters");
    txtUser.requestFocus();
    return;
}

// 4. EMAIL - DAPAT MAY @ AT . !
if (!Email.contains("@") || !Email.contains(".")) {
    javax.swing.JOptionPane.showMessageDialog(this, "The Email Does Not Contain @");
    txtEmail.requestFocus();
    return;
}

// 5. PASSWORD - DAPAT 6 PATAAS!
if (pass.length() < 6) {
    javax.swing.JOptionPane.showMessageDialog(this, "Password Must Contain 6 Characters And Above");
    txtPass.requestFocus();
    return;
}

// 6. CONFIRM - DAPAT TUGMA!
if (!pass.equals(confirm)) {
    javax.swing.JOptionPane.showMessageDialog(this, "Match Your Password . Try Again");
    txtCon.setText("");
    txtCon.requestFocus();
    return;
}

// PAG LAHAT TAMA NA!
javax.swing.JOptionPane.showMessageDialog(this, "Welcome " + unangPangalan + "!\n\nTawag: " + tawag + "\nEmail: " + Email + "\n\nAccount Created Successfully!");

// LINISIN!
txtName.setText("");
txtUser.setText("");
txtEmail.setText("");
txtPass.setText("");
txtCon.setText("");
txtName.requestFocus();
        
    }//GEN-LAST:event_btnCreateActionPerformed

    private void checkboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkboxActionPerformed
     if (!checkbox.isSelected()) {
    JOptionPane.showMessageDialog(this, "Please agree to Terms & Conditions first!", "Warning", JOptionPane.WARNING_MESSAGE);
    return; // DITO DAPAT YUNG RETURN! SA LOOB NG IF!
}

// DITO NA YUNG IBANG CODE MO!
// PAG UMABOT DITO, IBIG SABIHIN NI-CHECK NA NIYA!
JOptionPane.showMessageDialog(this, "Account Created Successfully!");
    login loginForm = new login();
    loginForm.setVisible(true);
     this.dispose();
    }//GEN-LAST:event_checkboxActionPerformed

  public static void main(String args[]) {
    java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            new ser().setVisible(true);
    
        }
    });
}

        /* Create and display the form */
    
   
   
    
   
  
 

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCreate;
    private javax.swing.JCheckBox checkbox;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JTextField txtCon;
    private javax.swing.JLabel txtConfirm;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JLabel txtEmailAdd;
    private javax.swing.JLabel txtFirstname;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtPass;
    private javax.swing.JLabel txtPassword;
    private javax.swing.JTextField txtUser;
    private javax.swing.JLabel txtUsername;
    // End of variables declaration//GEN-END:variables
}


