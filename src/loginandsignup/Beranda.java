package loginandsignup;

import java.sql.*;
import java.sql.SQLException;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import java.io.File;
import java.util.Properties;
import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.*;
import javax.mail.internet.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import Config.koneksi;



/**
 *
 * @author najwan mursyidan
 */


public class Beranda extends javax.swing.JPanel {
    
    public Statement st;
    public ResultSet rs;
    Connection cn = Config.koneksi.bukakoneksi();
    
            
         
    /**
     * Creates new form MenuDataHewan
     */
    public Beranda() {
        initComponents();
        lb_hidePassword.setVisible(false);
        tampilkanTotalHewan();
        tampilkanTotalPemilik();
        tampilkanTotalDokter();
        tampilkanTotalKaryawan();
        tampilkanTotalLayanan();
        tampilkanTotalTransaksi();
        
        setVisible(true);
    }
    
    private void tampilkanTotalPemilik() {
        try {
            String sql = "SELECT COUNT(*) AS total_pemilik FROM db_pemilik";
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int total = rs.getInt("total_pemilik");
                tf_totalpemilik.setText(String.valueOf(total));
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage());
        }
    }
    
    private void tampilkanTotalHewan() {
        try {
            String sql = "SELECT COUNT(*) AS total_hewan FROM data_hewan_peliharaan";
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int total = rs.getInt("total_hewan");
                tf_totalhewan.setText(String.valueOf(total));
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage());
        }
    }
    
    private void tampilkanTotalDokter() {
        try {
            String sql = "SELECT COUNT(*) AS total_dokter FROM db_dokter";
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int total = rs.getInt("total_dokter");
                tf_totaldokter.setText(String.valueOf(total));
            }

            rs.close();
            ps.close();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage());
        }
    }
    
    private void tampilkanTotalKaryawan() {
        try {
            String sql = "SELECT COUNT(*) AS total_karyawan FROM db_karyawan";
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int total = rs.getInt("total_karyawan");
                tf_totalkaryawan.setText(String.valueOf(total));
            }

            rs.close();
            ps.close();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage());
        }
    }
    
    private void tampilkanTotalLayanan() {
        try {
            String sql = "SELECT COUNT(*) AS total_layanan FROM db_layanan";
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int total = rs.getInt("total_layanan");
                tf_totallayanan.setText(String.valueOf(total));
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage());
        }
    }
    
    private void tampilkanTotalTransaksi() {
        try {
            String sql = "SELECT SUM(total_bayar) AS total_transaksi FROM db_transaksi_pembayaran";
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int total = rs.getInt("total_transaksi");
                tf_totaltransaksi.setText("Rp. " + String.format("%,d", total));
            }

            rs.close();
            ps.close();
            cn.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menghitung total pembayaran: " + e.getMessage());
        }
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        beranda = new javax.swing.JLabel();
        menujumlahpemilk = new loginandsignup.Menu2a();
        jumlahpemilik = new javax.swing.JLabel();
        tf_totalpemilik = new swing.TextField();
        menujumlahhewan = new loginandsignup.Menu2b();
        jumlahhewan = new javax.swing.JLabel();
        tf_totalhewan = new swing.TextField();
        menujumlahdokter = new loginandsignup.Menu2a();
        jumlahdokter = new javax.swing.JLabel();
        tf_totaldokter = new swing.TextField();
        menujumlahkaryawan = new loginandsignup.Menu2b();
        jumlahkaryawan = new javax.swing.JLabel();
        tf_totalkaryawan = new swing.TextField();
        menutotaltransaksi = new loginandsignup.Menu7();
        totaltransaksi = new javax.swing.JLabel();
        tf_totaltransaksi = new swing.TextField();
        menukirimbukti = new loginandsignup.Menu8();
        kirimbukti = new javax.swing.JLabel();
        textFrom = new swing.TextField();
        textPassword = new javax.swing.JPasswordField();
        lb_showPassword = new javax.swing.JLabel();
        lb_hidePassword = new javax.swing.JLabel();
        textTo = new swing.TextField();
        textSubject = new swing.TextField();
        btnAttach = new swing.Button();
        textDirectoryPath = new swing.TextField();
        scrollPane = new javax.swing.JScrollPane();
        textMessage = new javax.swing.JTextArea();
        emailpengirim = new javax.swing.JLabel();
        password = new javax.swing.JLabel();
        emailpenerima = new javax.swing.JLabel();
        subject = new javax.swing.JLabel();
        namafile = new javax.swing.JLabel();
        pesanemail = new javax.swing.JLabel();
        btnKirim = new swing.Button();
        btnBatal = new swing.Button();
        menujumlahlayanan = new loginandsignup.Menu7a();
        jumlahlayanan = new javax.swing.JLabel();
        tf_totallayanan = new swing.TextField();

        setPreferredSize(new java.awt.Dimension(1000, 900));
        setLayout(new java.awt.CardLayout());

        jPanel1.setPreferredSize(new java.awt.Dimension(1135, 900));

        beranda.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 24)); // NOI18N
        beranda.setText("Beranda");
        beranda.setPreferredSize(new java.awt.Dimension(250, 30));

        jumlahpemilik.setBackground(new java.awt.Color(255, 255, 255));
        jumlahpemilik.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        jumlahpemilik.setForeground(new java.awt.Color(255, 255, 255));
        jumlahpemilik.setText("JUMLAH PEMILIK");
        jumlahpemilik.setPreferredSize(new java.awt.Dimension(150, 30));

        tf_totalpemilik.setEditable(false);
        tf_totalpemilik.setForeground(new java.awt.Color(255, 255, 255));
        tf_totalpemilik.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 18)); // NOI18N
        tf_totalpemilik.setPreferredSize(new java.awt.Dimension(150, 45));
        tf_totalpemilik.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_totalpemilikActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout menujumlahpemilkLayout = new javax.swing.GroupLayout(menujumlahpemilk);
        menujumlahpemilk.setLayout(menujumlahpemilkLayout);
        menujumlahpemilkLayout.setHorizontalGroup(
            menujumlahpemilkLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(menujumlahpemilkLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(menujumlahpemilkLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jumlahpemilik, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_totalpemilik, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25))
        );
        menujumlahpemilkLayout.setVerticalGroup(
            menujumlahpemilkLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(menujumlahpemilkLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(jumlahpemilik, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(tf_totalpemilik, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25))
        );

        jumlahhewan.setBackground(new java.awt.Color(255, 255, 255));
        jumlahhewan.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        jumlahhewan.setForeground(new java.awt.Color(255, 255, 255));
        jumlahhewan.setText("JUMLAH HEWAN");
        jumlahhewan.setPreferredSize(new java.awt.Dimension(150, 30));

        tf_totalhewan.setEditable(false);
        tf_totalhewan.setForeground(new java.awt.Color(255, 255, 255));
        tf_totalhewan.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 18)); // NOI18N
        tf_totalhewan.setPreferredSize(new java.awt.Dimension(150, 45));

        javax.swing.GroupLayout menujumlahhewanLayout = new javax.swing.GroupLayout(menujumlahhewan);
        menujumlahhewan.setLayout(menujumlahhewanLayout);
        menujumlahhewanLayout.setHorizontalGroup(
            menujumlahhewanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, menujumlahhewanLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(menujumlahhewanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(tf_totalhewan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jumlahhewan, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25))
        );
        menujumlahhewanLayout.setVerticalGroup(
            menujumlahhewanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, menujumlahhewanLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(jumlahhewan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(tf_totalhewan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25))
        );

        jumlahdokter.setBackground(new java.awt.Color(255, 255, 255));
        jumlahdokter.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        jumlahdokter.setForeground(new java.awt.Color(255, 255, 255));
        jumlahdokter.setText("JUMLAH DOKTER");
        jumlahdokter.setPreferredSize(new java.awt.Dimension(150, 30));

        tf_totaldokter.setEditable(false);
        tf_totaldokter.setForeground(new java.awt.Color(255, 255, 255));
        tf_totaldokter.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 18)); // NOI18N
        tf_totaldokter.setMinimumSize(new java.awt.Dimension(70, 30));
        tf_totaldokter.setPreferredSize(new java.awt.Dimension(160, 45));

        javax.swing.GroupLayout menujumlahdokterLayout = new javax.swing.GroupLayout(menujumlahdokter);
        menujumlahdokter.setLayout(menujumlahdokterLayout);
        menujumlahdokterLayout.setHorizontalGroup(
            menujumlahdokterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, menujumlahdokterLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(menujumlahdokterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jumlahdokter, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_totaldokter, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20))
        );
        menujumlahdokterLayout.setVerticalGroup(
            menujumlahdokterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, menujumlahdokterLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(jumlahdokter, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(tf_totaldokter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25))
        );

        jumlahkaryawan.setBackground(new java.awt.Color(255, 255, 255));
        jumlahkaryawan.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        jumlahkaryawan.setForeground(new java.awt.Color(255, 255, 255));
        jumlahkaryawan.setText("JUMLAH KARYAWAN");
        jumlahkaryawan.setPreferredSize(new java.awt.Dimension(180, 30));

        tf_totalkaryawan.setEditable(false);
        tf_totalkaryawan.setForeground(new java.awt.Color(255, 255, 255));
        tf_totalkaryawan.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 18)); // NOI18N
        tf_totalkaryawan.setPreferredSize(new java.awt.Dimension(175, 45));
        tf_totalkaryawan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_totalkaryawanActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout menujumlahkaryawanLayout = new javax.swing.GroupLayout(menujumlahkaryawan);
        menujumlahkaryawan.setLayout(menujumlahkaryawanLayout);
        menujumlahkaryawanLayout.setHorizontalGroup(
            menujumlahkaryawanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(menujumlahkaryawanLayout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(menujumlahkaryawanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(tf_totalkaryawan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jumlahkaryawan, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13))
        );
        menujumlahkaryawanLayout.setVerticalGroup(
            menujumlahkaryawanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(menujumlahkaryawanLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(jumlahkaryawan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(tf_totalkaryawan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25))
        );

        menutotaltransaksi.setPreferredSize(new java.awt.Dimension(230, 117));

        totaltransaksi.setBackground(new java.awt.Color(255, 255, 255));
        totaltransaksi.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        totaltransaksi.setForeground(new java.awt.Color(255, 255, 255));
        totaltransaksi.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totaltransaksi.setText("TOTAL TRANSAKSI");
        totaltransaksi.setPreferredSize(new java.awt.Dimension(215, 30));

        tf_totaltransaksi.setEditable(false);
        tf_totaltransaksi.setForeground(new java.awt.Color(255, 255, 255));
        tf_totaltransaksi.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        tf_totaltransaksi.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 18)); // NOI18N
        tf_totaltransaksi.setPreferredSize(new java.awt.Dimension(215, 50));

        javax.swing.GroupLayout menutotaltransaksiLayout = new javax.swing.GroupLayout(menutotaltransaksi);
        menutotaltransaksi.setLayout(menutotaltransaksiLayout);
        menutotaltransaksiLayout.setHorizontalGroup(
            menutotaltransaksiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(menutotaltransaksiLayout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addGroup(menutotaltransaksiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tf_totaltransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(totaltransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8))
        );
        menutotaltransaksiLayout.setVerticalGroup(
            menutotaltransaksiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(menutotaltransaksiLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(totaltransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tf_totaltransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25))
        );

        menukirimbukti.setPreferredSize(new java.awt.Dimension(400, 460));

        kirimbukti.setBackground(new java.awt.Color(255, 255, 255));
        kirimbukti.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        kirimbukti.setForeground(new java.awt.Color(255, 255, 255));
        kirimbukti.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        kirimbukti.setText("KIRIM BUKTI PEMBAYARAN");
        kirimbukti.setPreferredSize(new java.awt.Dimension(250, 30));

        textFrom.setForeground(new java.awt.Color(255, 255, 255));
        textFrom.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        textFrom.setDisabledTextColor(new java.awt.Color(255, 255, 255));
        textFrom.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        textFrom.setPreferredSize(new java.awt.Dimension(200, 30));
        textFrom.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                textFromActionPerformed(evt);
            }
        });

        textPassword.setBackground(new java.awt.Color(84, 99, 116));
        textPassword.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        textPassword.setForeground(new java.awt.Color(255, 255, 255));
        textPassword.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        textPassword.setPreferredSize(new java.awt.Dimension(170, 30));
        textPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                textPasswordActionPerformed(evt);
            }
        });

        lb_showPassword.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8-eye-20.png"))); // NOI18N
        lb_showPassword.setPreferredSize(new java.awt.Dimension(30, 35));
        lb_showPassword.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                lb_showPasswordMousePressed(evt);
            }
        });

        lb_hidePassword.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8-invisible-20.png"))); // NOI18N
        lb_hidePassword.setPreferredSize(new java.awt.Dimension(30, 35));
        lb_hidePassword.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                lb_hidePasswordMousePressed(evt);
            }
        });

        textTo.setForeground(new java.awt.Color(255, 255, 255));
        textTo.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        textTo.setDisabledTextColor(new java.awt.Color(255, 255, 255));
        textTo.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        textTo.setPreferredSize(new java.awt.Dimension(200, 30));
        textTo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                textToActionPerformed(evt);
            }
        });

        textSubject.setForeground(new java.awt.Color(255, 255, 255));
        textSubject.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        textSubject.setDisabledTextColor(new java.awt.Color(255, 255, 255));
        textSubject.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        textSubject.setPreferredSize(new java.awt.Dimension(200, 30));
        textSubject.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                textSubjectActionPerformed(evt);
            }
        });

        btnAttach.setBackground(new java.awt.Color(204, 204, 204));
        btnAttach.setText("Pilih Berkas");
        btnAttach.setPreferredSize(new java.awt.Dimension(100, 30));
        btnAttach.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAttachActionPerformed(evt);
            }
        });

        textDirectoryPath.setEditable(false);
        textDirectoryPath.setBackground(new java.awt.Color(255, 255, 255));
        textDirectoryPath.setForeground(new java.awt.Color(255, 255, 255));
        textDirectoryPath.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        textDirectoryPath.setDisabledTextColor(new java.awt.Color(255, 255, 255));
        textDirectoryPath.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        textDirectoryPath.setPreferredSize(new java.awt.Dimension(200, 30));
        textDirectoryPath.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                textDirectoryPathActionPerformed(evt);
            }
        });

        scrollPane.setPreferredSize(new java.awt.Dimension(220, 90));

        textMessage.setColumns(20);
        textMessage.setRows(5);
        textMessage.setPreferredSize(new java.awt.Dimension(200, 80));
        scrollPane.setViewportView(textMessage);

        emailpengirim.setBackground(new java.awt.Color(255, 255, 255));
        emailpengirim.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        emailpengirim.setForeground(new java.awt.Color(255, 255, 255));
        emailpengirim.setText("Email Pengirim");
        emailpengirim.setMinimumSize(new java.awt.Dimension(130, 25));
        emailpengirim.setPreferredSize(new java.awt.Dimension(120, 25));

        password.setBackground(new java.awt.Color(255, 255, 255));
        password.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        password.setForeground(new java.awt.Color(255, 255, 255));
        password.setText("Kata Sandi");
        password.setMinimumSize(new java.awt.Dimension(130, 25));
        password.setPreferredSize(new java.awt.Dimension(120, 25));

        emailpenerima.setBackground(new java.awt.Color(255, 255, 255));
        emailpenerima.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        emailpenerima.setForeground(new java.awt.Color(255, 255, 255));
        emailpenerima.setText("Email Penerima");
        emailpenerima.setMinimumSize(new java.awt.Dimension(130, 25));
        emailpenerima.setPreferredSize(new java.awt.Dimension(120, 25));

        subject.setBackground(new java.awt.Color(255, 255, 255));
        subject.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        subject.setForeground(new java.awt.Color(255, 255, 255));
        subject.setText("Subjek");
        subject.setMinimumSize(new java.awt.Dimension(130, 25));
        subject.setPreferredSize(new java.awt.Dimension(120, 25));

        namafile.setBackground(new java.awt.Color(255, 255, 255));
        namafile.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        namafile.setForeground(new java.awt.Color(255, 255, 255));
        namafile.setText("Lokasi Berkas");
        namafile.setMinimumSize(new java.awt.Dimension(130, 25));
        namafile.setPreferredSize(new java.awt.Dimension(120, 25));

        pesanemail.setBackground(new java.awt.Color(255, 255, 255));
        pesanemail.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        pesanemail.setForeground(new java.awt.Color(255, 255, 255));
        pesanemail.setText("Pesan Email");
        pesanemail.setMinimumSize(new java.awt.Dimension(130, 25));
        pesanemail.setPreferredSize(new java.awt.Dimension(120, 25));

        btnKirim.setBackground(new java.awt.Color(204, 204, 204));
        btnKirim.setText("KIRIM");
        btnKirim.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnKirim.setPreferredSize(new java.awt.Dimension(80, 30));
        btnKirim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKirimActionPerformed(evt);
            }
        });

        btnBatal.setBackground(new java.awt.Color(204, 204, 204));
        btnBatal.setText("BATAL");
        btnBatal.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnBatal.setPreferredSize(new java.awt.Dimension(80, 30));
        btnBatal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBatalActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout menukirimbuktiLayout = new javax.swing.GroupLayout(menukirimbukti);
        menukirimbukti.setLayout(menukirimbuktiLayout);
        menukirimbuktiLayout.setHorizontalGroup(
            menukirimbuktiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(menukirimbuktiLayout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addComponent(kirimbukti, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(75, 75, 75))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, menukirimbuktiLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addGroup(menukirimbuktiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, menukirimbuktiLayout.createSequentialGroup()
                        .addGroup(menukirimbuktiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(emailpengirim, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(namafile, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pesanemail, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(password, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(emailpenerima, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(subject, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(25, 25, 25)
                        .addGroup(menukirimbuktiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(textTo, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(textSubject, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(textFrom, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(menukirimbuktiLayout.createSequentialGroup()
                                .addComponent(textPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(7, 7, 7)
                                .addGroup(menukirimbuktiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lb_hidePassword, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lb_showPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(menukirimbuktiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, menukirimbuktiLayout.createSequentialGroup()
                                    .addComponent(btnKirim, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnBatal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(scrollPane, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                .addComponent(textDirectoryPath, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(25, 25, 25))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, menukirimbuktiLayout.createSequentialGroup()
                        .addComponent(btnAttach, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(88, 88, 88))))
        );
        menukirimbuktiLayout.setVerticalGroup(
            menukirimbuktiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(menukirimbuktiLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(kirimbukti, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(menukirimbuktiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(menukirimbuktiLayout.createSequentialGroup()
                        .addGroup(menukirimbuktiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(textFrom, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(emailpengirim, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(15, 15, 15)
                        .addGroup(menukirimbuktiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(password, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(textPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(menukirimbuktiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lb_hidePassword, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lb_showPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(15, 15, 15)
                .addGroup(menukirimbuktiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(textTo, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(emailpenerima, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(menukirimbuktiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(textSubject, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(subject, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addComponent(btnAttach, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addGroup(menukirimbuktiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(textDirectoryPath, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(namafile, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(menukirimbuktiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pesanemail, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(menukirimbuktiLayout.createSequentialGroup()
                        .addComponent(scrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15)
                        .addGroup(menukirimbuktiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnKirim, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnBatal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(20, 20, 20))
        );

        jumlahlayanan.setBackground(new java.awt.Color(255, 255, 255));
        jumlahlayanan.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        jumlahlayanan.setForeground(new java.awt.Color(255, 255, 255));
        jumlahlayanan.setText("JUMLAH LAYANAN");
        jumlahlayanan.setPreferredSize(new java.awt.Dimension(150, 30));

        tf_totallayanan.setEditable(false);
        tf_totallayanan.setForeground(new java.awt.Color(255, 255, 255));
        tf_totallayanan.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 18)); // NOI18N
        tf_totallayanan.setPreferredSize(new java.awt.Dimension(160, 45));

        javax.swing.GroupLayout menujumlahlayananLayout = new javax.swing.GroupLayout(menujumlahlayanan);
        menujumlahlayanan.setLayout(menujumlahlayananLayout);
        menujumlahlayananLayout.setHorizontalGroup(
            menujumlahlayananLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(menujumlahlayananLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(menujumlahlayananLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(tf_totallayanan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jumlahlayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21))
        );
        menujumlahlayananLayout.setVerticalGroup(
            menujumlahlayananLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, menujumlahlayananLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(jumlahlayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tf_totallayanan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(beranda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(menujumlahlayanan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(menujumlahpemilk, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(menujumlahdokter, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(40, 40, 40)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(menujumlahkaryawan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(menujumlahhewan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(menutotaltransaksi, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(30, 30, 30)
                        .addComponent(menukirimbukti, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(215, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(beranda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(menujumlahhewan, 120, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(menujumlahpemilk, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(menujumlahdokter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(menujumlahkaryawan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(menujumlahlayanan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(menutotaltransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(menukirimbukti, javax.swing.GroupLayout.PREFERRED_SIZE, 509, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(516, 516, 516))
        );

        add(jPanel1, "card2");
    }// </editor-fold>//GEN-END:initComponents
    
    private void textFromActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_textFromActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_textFromActionPerformed

    private void textToActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_textToActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_textToActionPerformed

    private void textSubjectActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_textSubjectActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_textSubjectActionPerformed

    private void textDirectoryPathActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_textDirectoryPathActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_textDirectoryPathActionPerformed

    private void btnAttachActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAttachActionPerformed
        JFileChooser fileChooser = new JFileChooser();
        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            textDirectoryPath.setText(selectedFile.getAbsolutePath());
        }
    }//GEN-LAST:event_btnAttachActionPerformed

    private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalActionPerformed
    textFrom.setText("");
    textPassword.setText("");
    textTo.setText("");
    textSubject.setText("");
    textDirectoryPath.setText("");
    textMessage.setText("");
    }//GEN-LAST:event_btnBatalActionPerformed

    private void btnKirimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKirimActionPerformed
    String from = textFrom.getText().trim();
    String password = textPassword.getText().trim();
    String to = textTo.getText().trim();
    String subject = textSubject.getText().trim();
    String messageText = textMessage.getText().trim();
    String filePath = textDirectoryPath.getText().trim();

    // Validasi awal
    if (from.isEmpty() || password.isEmpty() || to.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Alamat email pengirim, password, dan penerima wajib diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
    }

    Properties props = new Properties();
    props.put("mail.smtp.host", "smtp.gmail.com");
    props.put("mail.smtp.port", "587");
    props.put("mail.smtp.auth", "true");
    props.put("mail.smtp.starttls.enable", "true");

    Session session = Session.getInstance(props, new javax.mail.Authenticator() {
        @Override
        protected PasswordAuthentication getPasswordAuthentication() {
            return new PasswordAuthentication(from, password);
        }
    });

    try {
        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(from));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
        message.setSubject(subject);

        // Buat body pesan utama
        MimeBodyPart messageBodyPart = new MimeBodyPart();
        messageBodyPart.setText(messageText);

        Multipart multipart = new MimeMultipart();
        multipart.addBodyPart(messageBodyPart);

        // Tambahkan lampiran jika ada
        if (!filePath.isEmpty()) {
            File file = new File(filePath);
            if (file.exists() && file.isFile()) {
                MimeBodyPart attachmentPart = new MimeBodyPart();
                DataSource source = new FileDataSource(file);
                attachmentPart.setDataHandler(new DataHandler(source));
                attachmentPart.setFileName(file.getName());
                multipart.addBodyPart(attachmentPart);
            } else {
                JOptionPane.showMessageDialog(this, "File tidak ditemukan atau path tidak valid:\n" + filePath, "File Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        message.setContent(multipart);

        // Kirim email
        Transport.send(message);
        JOptionPane.showMessageDialog(this, "Email berhasil dikirim!");

    } catch (AuthenticationFailedException ae) {
        JOptionPane.showMessageDialog(this, "Autentikasi gagal! Periksa email dan password atau gunakan wifi dari hotspot HP Anda.", "Login Error", JOptionPane.ERROR_MESSAGE);
    } catch (MessagingException me) {
        me.printStackTrace();
        JOptionPane.showMessageDialog(this, "Gagal mengirim email:\n" + me.getMessage(), "Email Error", JOptionPane.ERROR_MESSAGE);
    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Terjadi kesalahan:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_btnKirimActionPerformed

    private void textPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_textPasswordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_textPasswordActionPerformed

    private void lb_showPasswordMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lb_showPasswordMousePressed
        lb_showPassword.setVisible(false);
        lb_hidePassword.setVisible(true);
        textPassword.setEchoChar((char)0);
    }//GEN-LAST:event_lb_showPasswordMousePressed

    private void tf_totalkaryawanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_totalkaryawanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_totalkaryawanActionPerformed

    private void tf_totalpemilikActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_totalpemilikActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_totalpemilikActionPerformed

    private void lb_hidePasswordMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lb_hidePasswordMousePressed
        lb_showPassword.setVisible(true);
        lb_hidePassword.setVisible(false);
        textPassword.setEchoChar('\u2022');
    }//GEN-LAST:event_lb_hidePasswordMousePressed

    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel beranda;
    private swing.Button btnAttach;
    private swing.Button btnBatal;
    private swing.Button btnKirim;
    private javax.swing.JLabel emailpenerima;
    private javax.swing.JLabel emailpengirim;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel jumlahdokter;
    private javax.swing.JLabel jumlahhewan;
    private javax.swing.JLabel jumlahkaryawan;
    private javax.swing.JLabel jumlahlayanan;
    private javax.swing.JLabel jumlahpemilik;
    private javax.swing.JLabel kirimbukti;
    private javax.swing.JLabel lb_hidePassword;
    private javax.swing.JLabel lb_showPassword;
    private loginandsignup.Menu2a menujumlahdokter;
    private loginandsignup.Menu2b menujumlahhewan;
    private loginandsignup.Menu2b menujumlahkaryawan;
    private loginandsignup.Menu7a menujumlahlayanan;
    private loginandsignup.Menu2a menujumlahpemilk;
    private loginandsignup.Menu8 menukirimbukti;
    private loginandsignup.Menu7 menutotaltransaksi;
    private javax.swing.JLabel namafile;
    private javax.swing.JLabel password;
    private javax.swing.JLabel pesanemail;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JLabel subject;
    private swing.TextField textDirectoryPath;
    private swing.TextField textFrom;
    private javax.swing.JTextArea textMessage;
    private javax.swing.JPasswordField textPassword;
    private swing.TextField textSubject;
    private swing.TextField textTo;
    private swing.TextField tf_totaldokter;
    private swing.TextField tf_totalhewan;
    private swing.TextField tf_totalkaryawan;
    private swing.TextField tf_totallayanan;
    private swing.TextField tf_totalpemilik;
    private swing.TextField tf_totaltransaksi;
    private javax.swing.JLabel totaltransaksi;
    // End of variables declaration//GEN-END:variables
}