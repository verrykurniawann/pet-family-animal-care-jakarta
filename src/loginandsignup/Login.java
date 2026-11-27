package loginandsignup;

import java.awt.Color;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JFrame;
import javax.swing.JOptionPane;


/**
 *
 * @author najwan mursyidan
 */


public class Login extends javax.swing.JFrame {


    public Login() {
        initComponents();
        
        lb_hidePassword.setVisible(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        Left = new javax.swing.JPanel();
        nama_toko = new javax.swing.JLabel();
        logo = new javax.swing.JLabel();
        footer = new javax.swing.JLabel();
        biglogo = new javax.swing.JLabel();
        Right = new javax.swing.JPanel();
        lb_showPassword = new javax.swing.JLabel();
        lb_hidePassword = new javax.swing.JLabel();
        Welcome = new javax.swing.JLabel();
        emaillabel = new javax.swing.JLabel();
        passwordlabel = new javax.swing.JLabel();
        email = new swing.TextField();
        password = new javax.swing.JPasswordField();
        LoginBtn = new swing.Button();
        SignUpBtn = new swing.Button();
        andabelumpunyaakun = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Login");
        setPreferredSize(new java.awt.Dimension(925, 500));
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(925, 500));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Left.setBackground(new java.awt.Color(0, 102, 102));
        Left.setPreferredSize(new java.awt.Dimension(450, 500));
        Left.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        nama_toko.setFont(new java.awt.Font("TradeGothic LH Extended", 1, 24)); // NOI18N
        nama_toko.setForeground(new java.awt.Color(255, 255, 255));
        nama_toko.setText("PET FAMILY ANIMAL CARE");
        Left.add(nama_toko, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 50, -1, -1));
        Left.add(logo, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 110, -1, -1));

        footer.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        footer.setForeground(new java.awt.Color(204, 204, 204));
        footer.setText("©2025 Pet Family Animal Care Semua hak dilindungi undang-undang");
        Left.add(footer, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 420, -1, -1));

        biglogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/logo1.png"))); // NOI18N
        Left.add(biglogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 100, 300, 300));

        jPanel1.add(Left, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 550, 500));

        Right.setBackground(new java.awt.Color(255, 255, 255));
        Right.setMinimumSize(new java.awt.Dimension(400, 500));
        Right.setPreferredSize(new java.awt.Dimension(1135, 900));
        Right.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lb_showPassword.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8-eye-20.png"))); // NOI18N
        lb_showPassword.setPreferredSize(new java.awt.Dimension(64, 35));
        lb_showPassword.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                lb_showPasswordMousePressed(evt);
            }
        });
        Right.add(lb_showPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(295, 255, 40, 30));

        lb_hidePassword.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8-invisible-20.png"))); // NOI18N
        lb_hidePassword.setPreferredSize(new java.awt.Dimension(64, 35));
        lb_hidePassword.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                lb_hidePasswordMousePressed(evt);
            }
        });
        Right.add(lb_hidePassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(295, 255, 40, 30));

        Welcome.setFont(new java.awt.Font("Perpetua", 1, 36)); // NOI18N
        Welcome.setForeground(new java.awt.Color(0, 102, 102));
        Welcome.setText("Selamat Datang");
        Welcome.setPreferredSize(new java.awt.Dimension(150, 45));
        Right.add(Welcome, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 40, 240, -1));

        emaillabel.setFont(new java.awt.Font("TradeGothic", 0, 14)); // NOI18N
        emaillabel.setText("Email");
        Right.add(emaillabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 130, 71, -1));

        passwordlabel.setFont(new java.awt.Font("TradeGothic", 0, 14)); // NOI18N
        passwordlabel.setText("Kata Sandi");
        Right.add(passwordlabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 220, 99, 20));

        email.setForeground(new java.awt.Color(0, 102, 102));
        email.setCaretColor(new java.awt.Color(255, 255, 255));
        email.setDisabledTextColor(new java.awt.Color(255, 255, 255));
        email.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        email.setHint("Masukkan Email Anda");
        email.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                emailActionPerformed(evt);
            }
        });
        Right.add(email, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 160, 230, 40));

        password.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        password.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        password.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true));
        password.setPreferredSize(new java.awt.Dimension(64, 35));
        password.setSelectionColor(new java.awt.Color(255, 255, 255));
        password.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                passwordActionPerformed(evt);
            }
        });
        Right.add(password, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 250, 230, 40));

        LoginBtn.setBackground(new java.awt.Color(0, 102, 102));
        LoginBtn.setForeground(new java.awt.Color(255, 255, 255));
        LoginBtn.setText("MASUK");
        LoginBtn.setFont(new java.awt.Font("TradeGothic", 0, 24)); // NOI18N
        LoginBtn.setVerticalAlignment(javax.swing.SwingConstants.TOP);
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
        Right.add(LoginBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 315, 169, 40));
        LoginBtn.getAccessibleContext().setAccessibleParent(LoginBtn);

        SignUpBtn.setBackground(new java.awt.Color(0, 0, 0));
        SignUpBtn.setForeground(new java.awt.Color(255, 255, 255));
        SignUpBtn.setText("DAFTAR");
        SignUpBtn.setFont(new java.awt.Font("TradeGothic", 0, 14)); // NOI18N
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
        Right.add(SignUpBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 380, 100, 30));

        andabelumpunyaakun.setFont(new java.awt.Font("TradeGothic", 0, 12)); // NOI18N
        andabelumpunyaakun.setText("Apakah Anda belum punya akun?");
        Right.add(andabelumpunyaakun, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 390, -1, -1));

        jPanel1.add(Right, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 0, 380, 500));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 925, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        getAccessibleContext().setAccessibleName("LOGIN");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void passwordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_passwordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_passwordActionPerformed

    private void LoginBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LoginBtnActionPerformed
        // TODO add your handling code here:
        //System.out.println("Sign up btn clicked!");
        String Email, Password,query, passDb = null;
        String SUrl, SUser, SPass;
            SUrl = "jdbc:mysql://localhost:3307/java_user_database";
            SUser = "root";
            SPass = "";
            int notFound=0;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(SUrl, SUser, SPass);
            Statement st = con.createStatement();
           
            if("".equals(email.getText())){
                JOptionPane.showMessageDialog(new JFrame(),"Silahkan Masukkan Email Anda","Error",
                        JOptionPane.ERROR_MESSAGE);
            }else if("".equals(password.getText())){
                JOptionPane.showMessageDialog(new JFrame(),"Silahkan Masukkan Password Anda","Error",
                        JOptionPane.ERROR_MESSAGE);
            }else {
                
                Email =email.getText();
                Password =password.getText();
                query ="SELECT * FROM user WHERE email='"+Email+"'";
                ResultSet rs = st.executeQuery(query);
                while(rs.next()){
                   passDb= rs.getString("password");
                    notFound=1;
                }
                if(notFound==1 && Password.equals(passDb)){
        Home HomeFrame =new Home();
        HomeFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        HomeFrame.setVisible(true);
        this.dispose(); 
            } else{
                JOptionPane.showMessageDialog(new JFrame(),"Email atau Password Anda salah","Error",
                        JOptionPane.ERROR_MESSAGE);
                        }
                
                
                password.setText("");
                
            } 
            
        }catch(Exception e){
            System.out.println("Error!"+ e.getMessage()); 
        }                       
    }//GEN-LAST:event_LoginBtnActionPerformed

    private void SignUpBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SignUpBtnActionPerformed
        SignUp SignUpFrame =new SignUp();
        SignUpFrame.setVisible(true);
        SignUpFrame.pack();
        SignUpFrame.setLocationRelativeTo(null);
        this.dispose();        this.dispose();        this.dispose();        this.dispose();    }//GEN-LAST:event_SignUpBtnActionPerformed

    private void emailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_emailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_emailActionPerformed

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

    private void LoginBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LoginBtnMouseEntered
    LoginBtn.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_LoginBtnMouseEntered

    private void LoginBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LoginBtnMouseExited
    LoginBtn.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_LoginBtnMouseExited

    private void SignUpBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SignUpBtnMouseEntered
    SignUpBtn.setBackground(new Color(172,172,172));
    }//GEN-LAST:event_SignUpBtnMouseEntered

    private void SignUpBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SignUpBtnMouseExited
    SignUpBtn.setBackground(new Color(0,0,0));
    }//GEN-LAST:event_SignUpBtnMouseExited

    /**
     * @param args the command line arguments
     */
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Left;
    private swing.Button LoginBtn;
    private javax.swing.JPanel Right;
    private swing.Button SignUpBtn;
    private javax.swing.JLabel Welcome;
    private javax.swing.JLabel andabelumpunyaakun;
    private javax.swing.JLabel biglogo;
    private swing.TextField email;
    private javax.swing.JLabel emaillabel;
    private javax.swing.JLabel footer;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lb_hidePassword;
    private javax.swing.JLabel lb_showPassword;
    private javax.swing.JLabel logo;
    private javax.swing.JLabel nama_toko;
    private javax.swing.JPasswordField password;
    private javax.swing.JLabel passwordlabel;
    // End of variables declaration//GEN-END:variables
}