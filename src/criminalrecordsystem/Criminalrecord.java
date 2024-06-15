
package criminalrecordsystem;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Stack;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class Criminalrecord extends javax.swing.JFrame {
public static Criminalrecord cr = new Criminalrecord();
    public Criminalrecord() {
        initComponents();
        Main.setVisible(true);
        
        Login.setVisible(false); 
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Login = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        ID = new javax.swing.JTextField();
        password = new javax.swing.JPasswordField();
        LoginButton = new javax.swing.JButton();
        New = new javax.swing.JButton();
        bg = new javax.swing.JLabel();
        Main = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Login.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(170, 171, 171));
        jLabel2.setText("ID");
        Login.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 180, -1, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(170, 171, 171));
        jLabel3.setText("Password");
        Login.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 290, -1, -1));

        ID.setBackground(new java.awt.Color(30, 56, 57));
        ID.setForeground(new java.awt.Color(170, 171, 171));
        ID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                IDActionPerformed(evt);
            }
        });
        Login.add(ID, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 220, 180, -1));

        password.setBackground(new java.awt.Color(30, 56, 57));
        password.setForeground(new java.awt.Color(170, 171, 171));
        password.setToolTipText("");
        password.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                passwordActionPerformed(evt);
            }
        });
        Login.add(password, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 320, 180, -1));

        LoginButton.setBackground(new java.awt.Color(22, 41, 42));
        LoginButton.setForeground(new java.awt.Color(170, 171, 171));
        LoginButton.setText("Login");
        LoginButton.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        LoginButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LoginButtonActionPerformed(evt);
            }
        });
        Login.add(LoginButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 380, 80, 30));

        New.setBackground(new java.awt.Color(22, 41, 42));
        New.setForeground(new java.awt.Color(170, 171, 171));
        New.setText("Change");
        New.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        New.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NewActionPerformed(evt);
            }
        });
        Login.add(New, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 380, 80, 30));

        bg.setFont(new java.awt.Font("Segoe UI", 3, 10)); // NOI18N
        bg.setForeground(new java.awt.Color(255, 255, 255));
        bg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGES/Login-Screen-Criminal-management-System.png"))); // NOI18N
        bg.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                bgPropertyChange(evt);
            }
        });
        Login.add(bg, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 960, 540));

        getContentPane().add(Login, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        Main.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel1MouseClicked(evt);
            }
        });
        Main.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 230, 680, 80));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IMAGES/mainScreenCriminal.png"))); // NOI18N
        Main.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 960, 540));

        getContentPane().add(Main, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 960, 540));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void passwordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_passwordActionPerformed
        
    }//GEN-LAST:event_passwordActionPerformed

    private void LoginButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LoginButtonActionPerformed
   String username = ID.getText().trim();
    String pass = new String(password.getPassword());
    
    // Database connection parameters
    String url = "jdbc:mysql://localhost:3306/mysql";
    String user = "root";
    String dbPassword = "1234";
    
    // SQL query to check if the user exists
    String selectQuery = "SELECT * FROM login WHERE username = ? AND password = ?";
    
    try (Connection conn = DriverManager.getConnection(url, user, dbPassword);
         PreparedStatement selectStmt = conn.prepareStatement(selectQuery)) {
        // Set parameters for select statement
        selectStmt.setString(1, username);
        selectStmt.setString(2, pass);
        // Execute the select query
        try (ResultSet rs = selectStmt.executeQuery()) {
            if (rs.next()) {
                // User authenticated successfully
                JOptionPane.showMessageDialog(this, "Login Successful!");
                Login.setVisible(false);
                cr.setVisible(false);
                new HomePanel().setVisible(true);
                
                // Proceed to the next page or perform any other action
            } else {
                // Invalid username or password
                JOptionPane.showMessageDialog(this, "Invalid Username or Password", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    } catch (SQLException ex) {
        // Handle any SQL exceptions
        Logger.getLogger(Criminalrecord.class.getName()).log(Level.SEVERE, null, ex);
        JOptionPane.showMessageDialog(this, "Database Error", "Error", JOptionPane.ERROR_MESSAGE);
    }
      
        
    }//GEN-LAST:event_LoginButtonActionPerformed

    private void bgPropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_bgPropertyChange
        // TODO add your handling code here:
    }//GEN-LAST:event_bgPropertyChange

    private void jLabel1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel1MouseClicked
      Main.setVisible(false);
        Login.setVisible(true);
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel1MouseClicked

    private void IDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_IDActionPerformed

    private void NewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NewActionPerformed
              String username = ID.getText().trim();
              String pass = new String(password.getPassword());
    
    // Call method to register new user
    registerNewUser(username, pass);
    }//GEN-LAST:event_NewActionPerformed
private void registerNewUser(String username, String password) {
    // Database connection parameters
    String url = "jdbc:mysql://localhost:3306/mysql";
    String user = "root";
    String dbPassword = "1234";
    
    // SQL query to insert a new user
    String insertQuery = "INSERT INTO login (username, password) VALUES (?, ?)";

    try (Connection conn = DriverManager.getConnection(url, user, dbPassword);
         PreparedStatement insertStmt = conn.prepareStatement(insertQuery)) {
        // Set parameters for insert statement
        insertStmt.setString(1, username);
        insertStmt.setString(2, password);

        // Execute the insert query
        int rowsInserted = insertStmt.executeUpdate();
        if (rowsInserted > 0) {
            //System.out.println("A new user was registered.");
            JOptionPane.showMessageDialog(this, "New credentials saved successfully!");
        }
    } catch (SQLException ex) {
        // Handle any SQL exceptions
        
        ex.printStackTrace(); // Print the stack trace for debugging
        JOptionPane.showMessageDialog(this, "Error registering new user", "Error", JOptionPane.ERROR_MESSAGE);
    }
}
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Criminalrecord.class.getName()).log(Level.SEVERE, null, ex);
        }
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mysql", "root","1234");
        } catch (SQLException ex) {
            Logger.getLogger(Criminalrecord.class.getName()).log(Level.SEVERE, null, ex);
        }
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Criminalrecord.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Criminalrecord.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Criminalrecord.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Criminalrecord.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                cr.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField ID;
    private javax.swing.JPanel Login;
    private javax.swing.JButton LoginButton;
    private javax.swing.JPanel Main;
    private javax.swing.JButton New;
    private javax.swing.JLabel bg;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPasswordField password;
    // End of variables declaration//GEN-END:variables
}