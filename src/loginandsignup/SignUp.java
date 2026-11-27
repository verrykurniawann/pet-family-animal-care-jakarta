package loginandsignup;

import java.awt.Color;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import static javax.swing.JOptionPane.showMessageDialog;


/**
 *
 * @author najwan mursyidan
 */


public class SignUp extends javax.swing.JFrame {

    public SignUp() {
        initComponents();
    lb_hidePassword.setVisible(false);
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        Left = new javax.swing.JPanel();
        lb_showPassword = new javax.swing.JLabel();
        lb_hidePassword = new javax.swing.JLabel();
        daftar = new javax.swing.JLabel();
        namalengkaplabel = new javax.swing.JLabel();
        emaillabel = new javax.swing.JLabel();
        passwordlabel = new javax.swing.JLabel();
        fname = new swing.TextField();
        emailAddress = new swing.TextField();
        password = new javax.swing.JPasswordField();
        LoginBtn = new swing.Button();
        SignUpBtn = new swing.Button();
        andapunyaakun = new javax.swing.JLabel();
        Right = new javax.swing.JPanel();
        nama_toko = new javax.swing.JLabel();
        logo = new javax.swing.JLabel();
        footer = new javax.swing.JLabel();
        biglogo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sign Up");
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(925, 500));
        jPanel1.setLayout(null);

        Left.setBackground(new java.awt.Color(255, 255, 255));
        Left.setPreferredSize(new java.awt.Dimension(400, 500));
        Left.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lb_showPassword.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lb_showPassword.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8-eye-20.png"))); // NOI18N
        lb_showPassword.setPreferredSize(new java.awt.Dimension(64, 35));
        lb_showPassword.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                lb_showPasswordMousePressed(evt);
            }
        });
        Left.add(lb_showPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 290, 40, 30));

        lb_hidePassword.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lb_hidePassword.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8-invisible-20.png"))); // NOI18N
        lb_hidePassword.setPreferredSize(new java.awt.Dimension(64, 35));
        lb_hidePassword.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                lb_hidePasswordMousePressed(evt);
            }
        });
        Left.add(lb_hidePassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 290, 40, 30));

        daftar.setFont(new java.awt.Font("Perpetua", 1, 36)); // NOI18N
        daftar.setForeground(new java.awt.Color(51, 51, 51));
        daftar.setText("DAFTAR");
        Left.add(daftar, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 50, -1, -1));

        namalengkaplabel.setBackground(new java.awt.Color(102, 102, 102));
        namalengkaplabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        namalengkaplabel.setText("Nama Lengkap");
        Left.add(namalengkaplabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 100, -1, -1));

        emaillabel.setBackground(new java.awt.Color(102, 102, 102));
        emaillabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        emaillabel.setText("Email");
        Left.add(emaillabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 180, -1, -1));

        passwordlabel.setBackground(new java.awt.Color(102, 102, 102));
        passwordlabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        passwordlabel.setText("Kata Sandi");
        Left.add(passwordlabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 260, -1, -1));

        fname.setForeground(new java.awt.Color(0, 102, 102));
        fname.setCaretColor(new java.awt.Color(255, 255, 255));
        fname.setDisabledTextColor(new java.awt.Color(255, 255, 255));
        fname.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        fname.setHint("Masukkan Nama Anda");
        fname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fnameActionPerformed(evt);
            }
        });
        Left.add(fname, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 130, 241, -1));

        emailAddress.setForeground(new java.awt.Color(0, 102, 102));
        emailAddress.setCaretColor(new java.awt.Color(255, 255, 255));
        emailAddress.setDisabledTextColor(new java.awt.Color(255, 255, 255));
        emailAddress.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        emailAddress.setHint("Masukkan Email Anda");
        emailAddress.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                emailAddressActionPerformed(evt);
            }
        });
        Left.add(emailAddress, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 210, 241, -1));

        password.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        password.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        password.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        password.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        password.setPreferredSize(new java.awt.Dimension(64, 35));
        password.setSelectionColor(new java.awt.Color(255, 255, 255));
        password.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                passwordActionPerformed(evt);
            }
        });
        Left.add(password, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 290, 230, 30));

        LoginBtn.setBackground(new java.awt.Color(0, 102, 102));
        LoginBtn.setForeground(new java.awt.Color(255, 255, 255));
        LoginBtn.setText("MASUK");
        LoginBtn.setFont(new java.awt.Font("TradeGothic", 0, 14)); // NOI18N
        LoginBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                LoginBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                LoginBtnMouseExited(evt);
            }
        });
        LoginBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LoginBtnActionPerformed(evt);
            }
        });
        Left.add(LoginBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 410, 100, 30));

        SignUpBtn.setBackground(new java.awt.Color(0, 102, 102));
        SignUpBtn.setForeground(new java.awt.Color(255, 255, 255));
        SignUpBtn.setText("DAFTAR");
        SignUpBtn.setFont(new java.awt.Font("TradeGothic", 0, 24)); // NOI18N
        SignUpBtn.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        SignUpBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                SignUpBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                SignUpBtnMouseExited(evt);
            }
        });
        SignUpBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SignUpBtnActionPerformed(evt);
            }
        });
        Left.add(SignUpBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 340, 160, 40));

        andapunyaakun.setFont(new java.awt.Font("TradeGothic", 0, 12)); // NOI18N
        andapunyaakun.setText("Apakah Anda sudah punya akun?");
        Left.add(andapunyaakun, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 420, -1, -1));

        jPanel1.add(Left);
        Left.setBounds(0, 0, 380, 500);

        Right.setBackground(new java.awt.Color(0, 102, 102));
        Right.setPreferredSize(new java.awt.Dimension(450, 500));
        Right.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        nama_toko.setFont(new java.awt.Font("TradeGothic LH Extended", 1, 24)); // NOI18N
        nama_toko.setForeground(new java.awt.Color(255, 255, 255));
        nama_toko.setText("PET FAMILY ANIMAL CARE");
        Right.add(nama_toko, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 60, -1, -1));
        Right.add(logo, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 110, -1, -1));

        footer.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        footer.setForeground(new java.awt.Color(204, 204, 204));
        footer.setText("©2025 Pet Family Animal Care Semua hak dilindungi undang-undang");
        Right.add(footer, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 420, 440, -1));

        biglogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/logo1.png"))); // NOI18N
        Right.add(biglogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 100, 300, 300));

        jPanel1.add(Right);
        Right.setBounds(380, 0, 570, 500);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 925, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void fnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fnameActionPerformed

    private void emailAddressActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_emailAddressActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_emailAddressActionPerformed

    private void passwordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_passwordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_passwordActionPerformed

    private void LoginBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LoginBtnActionPerformed
    Login LoginFrame =new Login();
    LoginFrame.setVisible(true);
    LoginFrame.pack();
    LoginFrame.setLocationRelativeTo(null);
    this.dispose();

    }//GEN-LAST:event_LoginBtnActionPerformed

    private void SignUpBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SignUpBtnActionPerformed
            //System.out.println("Sign up btn clicked!");
        String fullname, email, Password,query;
        String SUrl, SUser, SPass;
            SUrl = "jdbc:mysql://localhost:3307/java_user_database";
            SUser = "root";
            SPass = "";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(SUrl, SUser, SPass);
            Statement st = con.createStatement();
            if("".equals(fname.getText())){
                JOptionPane.showMessageDialog(new JFrame(),"Silahkan Masukkan Nama Lengkap Anda","Error",
                        JOptionPane.ERROR_MESSAGE);
            }else if("".equals(emailAddress.getText())){
                JOptionPane.showMessageDialog(new JFrame(),"Silahkan Masukkan Email Anda","Error",
                        JOptionPane.ERROR_MESSAGE);
            }else if("".equals(password.getText())){
                JOptionPane.showMessageDialog(new JFrame(),"Silahkan Masukkan Password Baru Anda","Error",
                        JOptionPane.ERROR_MESSAGE);
            }else {
                fullname =fname.getText();
                email =emailAddress.getText();
                Password =password.getText();
                System.out.println(Password);
                query ="INSERT INTO user(full_name,email,password)"+
                        "VALUES('"+fullname+"','"+email+"','"+Password+"')";
                
                st.execute(query);
                fname.setText("");
                emailAddress.setText("");
                password.setText("");
                showMessageDialog(null,"Akun Anda berhasil dibuat, Silahkan masuk");
            } 
            
        }catch(Exception e){
            System.out.println("Error!"+ e.getMessage());
            
        }
    }//GEN-LAST:event_SignUpBtnActionPerformed

    private void lb_showPasswordMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lb_showPasswordMousePressed
        lb_showPassword.setVisible(false);
        lb_hidePassword.setVisible(true);
        password.setEchoChar((char)0);
    }//GEN-LAST:event_lb_showPasswordMousePressed

    private void lb_hidePasswordMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lb_hidePasswordMousePressed
        lb_showPassword.setVisible(true);
        lb_hidePassword.setVisible(false);
        password.setEchoChar('\u2022');
    }//GEN-LAST:event_lb_hidePasswordMousePressed

    private void SignUpBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SignUpBtnMouseEntered
    SignUpBtn.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_SignUpBtnMouseEntered

    private void SignUpBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SignUpBtnMouseExited
    SignUpBtn.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_SignUpBtnMouseExited

    private void LoginBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LoginBtnMouseEntered
    LoginBtn.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_LoginBtnMouseEntered

    private void LoginBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LoginBtnMouseExited
    LoginBtn.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_LoginBtnMouseExited

   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Left;
    private swing.Button LoginBtn;
    private javax.swing.JPanel Right;
    private swing.Button SignUpBtn;
    private javax.swing.JLabel andapunyaakun;
    private javax.swing.JLabel biglogo;
    private javax.swing.JLabel daftar;
    private swing.TextField emailAddress;
    private javax.swing.JLabel emaillabel;
    private swing.TextField fname;
    private javax.swing.JLabel footer;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lb_hidePassword;
    private javax.swing.JLabel lb_showPassword;
    private javax.swing.JLabel logo;
    private javax.swing.JLabel nama_toko;
    private javax.swing.JLabel namalengkaplabel;
    private javax.swing.JPasswordField password;
    private javax.swing.JLabel passwordlabel;
    // End of variables declaration//GEN-END:variables
}