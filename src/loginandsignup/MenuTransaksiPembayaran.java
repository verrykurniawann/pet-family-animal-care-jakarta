package loginandsignup;

import java.sql.*;
import Config.koneksi;
import java.util.logging.Logger;
import java.awt.Color;
import java.io.File;
import java.util.HashMap;


import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.logging.Level;
import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import javax.swing.JFrame;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.view.JasperViewer;
import net.sf.jasperreports.engine.DefaultJasperReportsContext;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRPropertiesUtil;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperPrintManager;
import net.sf.jasperreports.swing.JRViewer;


/**
 *
 * @author najwan
 */


public class MenuTransaksiPembayaran extends javax.swing.JPanel {
    
    public Statement st;
    public ResultSet rs;
    Connection cn = Config.koneksi.bukakoneksi();
            
         
    /**
     * Creates new form MenuDataHewan
     */
    public MenuTransaksiPembayaran() {
        initComponents();
        TampilData(null);
        loadIDTransaksi();
    }
    
    private void loadIDTransaksi() {
    try {
        String sql = "SELECT id_transaksi FROM db_transaksi_medis";
        PreparedStatement pst = cn.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            cmbidtransaksi.addItem(rs.getString("id_transaksi"));
        }

        rs.close();
        pst.close();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Gagal memuat ID Transaksi: " + e.getMessage());
    }
}

    
    private void Bersih()  {
    tf_nopembayaran.setText("");
    cmbidtransaksi.setSelectedItem("Pilih");
    tf_namapemilik.setText("");
    tf_namahewan.setText("");
    tf_namadokter.setText("");
    tf_diagnosa.setText("");
    jDateChooser1.setDate(null);
    tf_detaillayanan.setText("");
    tf_hargalayanan.setText("");
    tf_hargakamar.setText("");
    tf_jumlahhari.setText("");
    tf_metodepembayaran.setText("");
    tf_totalbayar.setText("");
    tf_bayar.setText("");
    tf_kembalian.setText("");
    tf_search.setText("");
    
    SaveBtn.setText("SIMPAN");
    tf_nopembayaran.setEditable(true);
    }
    
    private void TampilData(String cari) {
        DefaultTableModel model = new DefaultTableModel();
            model.addColumn("No.");
            model.addColumn("No Pembayaran");
            model.addColumn("ID Transaksi");
            model.addColumn("Nama Pemilik");
            model.addColumn("Nama Hewan");
            model.addColumn("Nama Dokter");
            model.addColumn("Detail Layanan");
            model.addColumn("Diagnosis");
            model.addColumn("Tanggal");
            model.addColumn("Harga");
            model.addColumn("Harga Kamar");
            model.addColumn("Jumlah Hari");
            model.addColumn("Metode Pembayaran");
            model.addColumn("Total Bayar");
            model.addColumn("Bayar");
            model.addColumn("Kembalian");

        model.setRowCount(0); // Bersihkan isi tabel
        int no = 1;

        String sql;
        if (cari == null || cari.trim().isEmpty()) {
            sql = "SELECT * FROM db_transaksi_pembayaran ";
        } else {
            sql = "SELECT * FROM db_transaksi_pembayaran "
                + "WHERE no_pembayaran LIKE '%" + cari + "%' "
                + "OR id_transaksi LIKE '%" + cari + "%' "
                + "OR nama_pemilik LIKE '%" + cari + "%' ";
        }

        try {
             st = cn.createStatement();
            rs = st.executeQuery(sql);

            while (rs.next()) {
                Object[] data = new Object[] {
                    no++,
                    rs.getString("no_pembayaran"),
                    rs.getString("id_transaksi"),
                    rs.getString("nama_pemilik"),
                    rs.getString("nama_hewan"),
                    rs.getString("nama_dokter"),
                    rs.getString("detail_layanan"),
                    rs.getString("diagnosa"),
                    rs.getDate("tanggal"),
                    rs.getString("harga"),
                    rs.getString("harga_kamar"),
                    rs.getString("jumlah_hari"),
                    rs.getString("metode_pembayaran"),
                    rs.getString("total_bayar"),
                    rs.getString("bayar"),
                    rs.getString("kembalian")
                    };
                model.addRow(data);
            }


            jTableTransaksiPembayaran.setModel(model);
        } catch (Exception e) {
            e.printStackTrace(); // tampilkan error agar mudah debug
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        transaksipembayaran = new javax.swing.JLabel();
        nopembayaran = new javax.swing.JLabel();
        idtransaksi = new javax.swing.JLabel();
        namapemilik = new javax.swing.JLabel();
        namahewan = new javax.swing.JLabel();
        namadokter = new javax.swing.JLabel();
        diagnosa = new javax.swing.JLabel();
        tanggal = new javax.swing.JLabel();
        detaillayanan = new javax.swing.JLabel();
        hargalayanan = new javax.swing.JLabel();
        hargakamar = new javax.swing.JLabel();
        jumlahhari = new javax.swing.JLabel();
        metodepembayaran = new javax.swing.JLabel();
        search = new javax.swing.JLabel();
        tf_nopembayaran = new javax.swing.JTextField();
        cmbidtransaksi = new javax.swing.JComboBox<>();
        tf_namapemilik = new javax.swing.JTextField();
        tf_namahewan = new javax.swing.JTextField();
        tf_namadokter = new javax.swing.JTextField();
        tf_diagnosa = new javax.swing.JTextField();
        tf_detaillayanan = new javax.swing.JTextField();
        tf_hargalayanan = new javax.swing.JTextField();
        tf_hargakamar = new javax.swing.JTextField();
        tf_jumlahhari = new javax.swing.JTextField();
        tf_metodepembayaran = new javax.swing.JTextField();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        tf_search = new javax.swing.JTextField();
        SaveBtn = new swing.Button();
        UpdateBtn = new swing.Button();
        DeleteBtn = new swing.Button();
        ResetBtn = new swing.Button();
        PrintBtn = new swing.Button();
        jScrollPane2 = new javax.swing.JScrollPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableTransaksiPembayaran = new javax.swing.JTable();
        menu1 = new loginandsignup.Menu();
        tf_kembalian = new javax.swing.JTextField();
        kembalian = new javax.swing.JLabel();
        tf_bayar = new javax.swing.JTextField();
        bayar = new javax.swing.JLabel();
        totalbayar = new javax.swing.JLabel();
        tf_totalbayar = new javax.swing.JTextField();
        rp1 = new javax.swing.JLabel();
        rp2 = new javax.swing.JLabel();
        rp3 = new javax.swing.JLabel();

        setLayout(new java.awt.CardLayout());

        jPanel1.setPreferredSize(new java.awt.Dimension(1135, 900));

        transaksipembayaran.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 24)); // NOI18N
        transaksipembayaran.setText("Transaksi Pembayaran");
        transaksipembayaran.setPreferredSize(new java.awt.Dimension(350, 30));

        nopembayaran.setBackground(new java.awt.Color(0, 0, 0));
        nopembayaran.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        nopembayaran.setText("No Pembayaran");
        nopembayaran.setPreferredSize(new java.awt.Dimension(115, 25));

        idtransaksi.setBackground(new java.awt.Color(0, 0, 0));
        idtransaksi.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        idtransaksi.setText("ID Transaksi");
        idtransaksi.setPreferredSize(new java.awt.Dimension(115, 30));

        namapemilik.setBackground(new java.awt.Color(0, 0, 0));
        namapemilik.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        namapemilik.setText("Nama Pemilik");
        namapemilik.setPreferredSize(new java.awt.Dimension(115, 27));

        namahewan.setBackground(new java.awt.Color(0, 0, 0));
        namahewan.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        namahewan.setText("Nama Hewan");
        namahewan.setPreferredSize(new java.awt.Dimension(115, 30));

        namadokter.setBackground(new java.awt.Color(0, 0, 0));
        namadokter.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        namadokter.setText("Nama Dokter");
        namadokter.setPreferredSize(new java.awt.Dimension(115, 30));

        diagnosa.setBackground(new java.awt.Color(0, 0, 0));
        diagnosa.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        diagnosa.setText("Diagnosis");
        diagnosa.setPreferredSize(new java.awt.Dimension(115, 30));

        tanggal.setBackground(new java.awt.Color(0, 0, 0));
        tanggal.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        tanggal.setText("Tanggal");
        tanggal.setPreferredSize(new java.awt.Dimension(75, 27));

        detaillayanan.setBackground(new java.awt.Color(0, 0, 0));
        detaillayanan.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        detaillayanan.setText("Detail Layanan");
        detaillayanan.setPreferredSize(new java.awt.Dimension(165, 30));

        hargalayanan.setBackground(new java.awt.Color(0, 0, 0));
        hargalayanan.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        hargalayanan.setText("Harga Layanan");
        hargalayanan.setPreferredSize(new java.awt.Dimension(165, 30));

        hargakamar.setBackground(new java.awt.Color(0, 0, 0));
        hargakamar.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        hargakamar.setText("Harga Kamar/ Hari");
        hargakamar.setPreferredSize(new java.awt.Dimension(165, 30));

        jumlahhari.setBackground(new java.awt.Color(0, 0, 0));
        jumlahhari.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        jumlahhari.setText("Jumlah Hari");
        jumlahhari.setPreferredSize(new java.awt.Dimension(165, 30));

        metodepembayaran.setBackground(new java.awt.Color(0, 0, 0));
        metodepembayaran.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        metodepembayaran.setText("Metode Pembayaran");
        metodepembayaran.setPreferredSize(new java.awt.Dimension(165, 30));

        search.setBackground(new java.awt.Color(0, 0, 0));
        search.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        search.setText("Cari");
        search.setPreferredSize(new java.awt.Dimension(75, 27));

        tf_nopembayaran.setBackground(new java.awt.Color(220, 220, 220));
        tf_nopembayaran.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_nopembayaran.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_nopembayaranActionPerformed(evt);
            }
        });

        cmbidtransaksi.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        cmbidtransaksi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pilih" }));
        cmbidtransaksi.setPreferredSize(new java.awt.Dimension(150, 30));
        cmbidtransaksi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbidtransaksiActionPerformed(evt);
            }
        });

        tf_namapemilik.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_namapemilik.setPreferredSize(new java.awt.Dimension(150, 30));
        tf_namapemilik.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_namapemilikActionPerformed(evt);
            }
        });

        tf_namahewan.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_namahewan.setPreferredSize(new java.awt.Dimension(150, 30));
        tf_namahewan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_namahewanActionPerformed(evt);
            }
        });

        tf_namadokter.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_namadokter.setPreferredSize(new java.awt.Dimension(150, 30));
        tf_namadokter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_namadokterActionPerformed(evt);
            }
        });

        tf_diagnosa.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_diagnosa.setPreferredSize(new java.awt.Dimension(150, 30));
        tf_diagnosa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_diagnosaActionPerformed(evt);
            }
        });

        tf_detaillayanan.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_detaillayanan.setPreferredSize(new java.awt.Dimension(150, 30));
        tf_detaillayanan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_detaillayananActionPerformed(evt);
            }
        });

        tf_hargalayanan.setEditable(false);
        tf_hargalayanan.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_hargalayanan.setPreferredSize(new java.awt.Dimension(150, 30));
        tf_hargalayanan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_hargalayananActionPerformed(evt);
            }
        });

        tf_hargakamar.setEditable(false);
        tf_hargakamar.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_hargakamar.setPreferredSize(new java.awt.Dimension(150, 30));
        tf_hargakamar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_hargakamarActionPerformed(evt);
            }
        });

        tf_jumlahhari.setEditable(false);
        tf_jumlahhari.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_jumlahhari.setPreferredSize(new java.awt.Dimension(150, 30));
        tf_jumlahhari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_jumlahhariActionPerformed(evt);
            }
        });

        tf_metodepembayaran.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_metodepembayaran.setPreferredSize(new java.awt.Dimension(150, 30));
        tf_metodepembayaran.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_metodepembayaranActionPerformed(evt);
            }
        });

        jDateChooser1.setPreferredSize(new java.awt.Dimension(150, 30));

        tf_search.setPreferredSize(new java.awt.Dimension(150, 30));
        tf_search.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_searchActionPerformed(evt);
            }
        });
        tf_search.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tf_searchKeyReleased(evt);
            }
        });

        SaveBtn.setBackground(new java.awt.Color(0, 102, 102));
        SaveBtn.setForeground(new java.awt.Color(255, 255, 255));
        SaveBtn.setText("SIMPAN");
        SaveBtn.setFont(new java.awt.Font("TradeGothic", 0, 24)); // NOI18N
        SaveBtn.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        SaveBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                SaveBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                SaveBtnMouseExited(evt);
            }
        });
        SaveBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SaveBtnActionPerformed(evt);
            }
        });

        UpdateBtn.setBackground(new java.awt.Color(0, 102, 102));
        UpdateBtn.setForeground(new java.awt.Color(255, 255, 255));
        UpdateBtn.setText("PERBARUI");
        UpdateBtn.setFont(new java.awt.Font("TradeGothic", 0, 24)); // NOI18N
        UpdateBtn.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        UpdateBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                UpdateBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                UpdateBtnMouseExited(evt);
            }
        });
        UpdateBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdateBtnActionPerformed(evt);
            }
        });

        DeleteBtn.setBackground(new java.awt.Color(220, 20, 60));
        DeleteBtn.setForeground(new java.awt.Color(255, 255, 255));
        DeleteBtn.setText("HAPUS");
        DeleteBtn.setFont(new java.awt.Font("TradeGothic", 0, 24)); // NOI18N
        DeleteBtn.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        DeleteBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                DeleteBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                DeleteBtnMouseExited(evt);
            }
        });
        DeleteBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DeleteBtnActionPerformed(evt);
            }
        });

        ResetBtn.setBackground(new java.awt.Color(70, 130, 180));
        ResetBtn.setForeground(new java.awt.Color(255, 255, 255));
        ResetBtn.setText("KOSONGKAN");
        ResetBtn.setFont(new java.awt.Font("TradeGothic", 0, 24)); // NOI18N
        ResetBtn.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        ResetBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                ResetBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                ResetBtnMouseExited(evt);
            }
        });
        ResetBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ResetBtnActionPerformed(evt);
            }
        });

        PrintBtn.setBackground(new java.awt.Color(0, 102, 102));
        PrintBtn.setForeground(new java.awt.Color(255, 255, 255));
        PrintBtn.setText("CETAK");
        PrintBtn.setFont(new java.awt.Font("TradeGothic", 0, 24)); // NOI18N
        PrintBtn.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        PrintBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                PrintBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                PrintBtnMouseExited(evt);
            }
        });
        PrintBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PrintBtnActionPerformed(evt);
            }
        });

        jTableTransaksiPembayaran.setFont(new java.awt.Font("TradeGothic", 0, 12)); // NOI18N
        jTableTransaksiPembayaran.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "No Pembayaran", "ID Transaksi", "Nama Pemilik", "Nama Hewan", "Nama Dokter", "Diagnosis", "Tanggal", "Detail Layanan", "Harga", "Harga Kamar", "Jumlah Hari", "Metode Pembayaran", "Total Bayar", "Bayar", "Kembalian"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableTransaksiPembayaran.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableTransaksiPembayaranMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTableTransaksiPembayaran);
        if (jTableTransaksiPembayaran.getColumnModel().getColumnCount() > 0) {
            jTableTransaksiPembayaran.getColumnModel().getColumn(0).setResizable(false);
            jTableTransaksiPembayaran.getColumnModel().getColumn(1).setResizable(false);
            jTableTransaksiPembayaran.getColumnModel().getColumn(2).setResizable(false);
            jTableTransaksiPembayaran.getColumnModel().getColumn(3).setResizable(false);
            jTableTransaksiPembayaran.getColumnModel().getColumn(4).setResizable(false);
            jTableTransaksiPembayaran.getColumnModel().getColumn(5).setResizable(false);
            jTableTransaksiPembayaran.getColumnModel().getColumn(6).setResizable(false);
            jTableTransaksiPembayaran.getColumnModel().getColumn(7).setResizable(false);
            jTableTransaksiPembayaran.getColumnModel().getColumn(8).setResizable(false);
            jTableTransaksiPembayaran.getColumnModel().getColumn(9).setResizable(false);
            jTableTransaksiPembayaran.getColumnModel().getColumn(10).setResizable(false);
            jTableTransaksiPembayaran.getColumnModel().getColumn(11).setResizable(false);
            jTableTransaksiPembayaran.getColumnModel().getColumn(12).setResizable(false);
            jTableTransaksiPembayaran.getColumnModel().getColumn(13).setResizable(false);
            jTableTransaksiPembayaran.getColumnModel().getColumn(14).setResizable(false);
        }

        jScrollPane2.setViewportView(jScrollPane1);

        menu1.setPreferredSize(new java.awt.Dimension(280, 140));

        tf_kembalian.setEditable(false);
        tf_kembalian.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_kembalian.setPreferredSize(new java.awt.Dimension(130, 30));
        tf_kembalian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_kembalianActionPerformed(evt);
            }
        });

        kembalian.setBackground(new java.awt.Color(0, 0, 0));
        kembalian.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        kembalian.setForeground(new java.awt.Color(255, 255, 255));
        kembalian.setText("Kembalian");

        tf_bayar.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_bayar.setPreferredSize(new java.awt.Dimension(130, 30));
        tf_bayar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_bayarActionPerformed(evt);
            }
        });

        bayar.setBackground(new java.awt.Color(0, 0, 0));
        bayar.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        bayar.setForeground(new java.awt.Color(255, 255, 255));
        bayar.setText("Bayar");

        totalbayar.setBackground(new java.awt.Color(0, 0, 0));
        totalbayar.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        totalbayar.setForeground(new java.awt.Color(255, 255, 255));
        totalbayar.setText("Total Bayar");

        tf_totalbayar.setEditable(false);
        tf_totalbayar.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_totalbayar.setPreferredSize(new java.awt.Dimension(130, 30));
        tf_totalbayar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_totalbayarActionPerformed(evt);
            }
        });

        rp1.setBackground(new java.awt.Color(0, 0, 0));
        rp1.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        rp1.setForeground(new java.awt.Color(255, 255, 255));
        rp1.setText("Rp.");
        rp1.setMinimumSize(new java.awt.Dimension(30, 27));
        rp1.setPreferredSize(new java.awt.Dimension(30, 27));

        rp2.setBackground(new java.awt.Color(0, 0, 0));
        rp2.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        rp2.setForeground(new java.awt.Color(255, 255, 255));
        rp2.setText("Rp.");
        rp2.setMinimumSize(new java.awt.Dimension(30, 27));
        rp2.setPreferredSize(new java.awt.Dimension(30, 27));

        rp3.setBackground(new java.awt.Color(0, 0, 0));
        rp3.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        rp3.setForeground(new java.awt.Color(255, 255, 255));
        rp3.setText("Rp.");
        rp3.setMinimumSize(new java.awt.Dimension(30, 27));
        rp3.setPreferredSize(new java.awt.Dimension(30, 27));

        javax.swing.GroupLayout menu1Layout = new javax.swing.GroupLayout(menu1);
        menu1.setLayout(menu1Layout);
        menu1Layout.setHorizontalGroup(
            menu1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(menu1Layout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addGroup(menu1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(totalbayar, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bayar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(kembalian, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 21, Short.MAX_VALUE)
                .addGroup(menu1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, menu1Layout.createSequentialGroup()
                        .addComponent(rp1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tf_totalbayar, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(menu1Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addGroup(menu1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(menu1Layout.createSequentialGroup()
                                .addComponent(rp3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(tf_kembalian, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(menu1Layout.createSequentialGroup()
                                .addComponent(rp2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(tf_bayar, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addContainerGap())
        );
        menu1Layout.setVerticalGroup(
            menu1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, menu1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(menu1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(totalbayar, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_totalbayar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rp1, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(menu1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tf_bayar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bayar, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rp2, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(menu1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tf_kembalian, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(kembalian, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rp3, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(nopembayaran, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(30, 30, 30)
                                .addComponent(tf_nopembayaran, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(idtransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(namapemilik, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(namadokter, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(diagnosa, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(namahewan, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(30, 30, 30)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(tf_namahewan, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(tf_diagnosa, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(tf_namadokter, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(tf_namapemilik, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cmbidtransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(30, 30, 30)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(hargalayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(tf_hargalayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(metodepembayaran, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jumlahhari, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(hargakamar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(detaillayanan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addGap(30, 30, 30)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(tf_detaillayanan, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(tf_hargakamar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(tf_jumlahhari, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addComponent(tf_metodepembayaran, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGap(15, 15, 15)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(menu1, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(tanggal, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(15, 15, 15)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(tf_search, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                        .addContainerGap(140, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(SaveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(35, 35, 35)
                                .addComponent(UpdateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(35, 35, 35)
                                .addComponent(DeleteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(35, 35, 35)
                                .addComponent(ResetBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(35, 35, 35)
                                .addComponent(PrintBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 965, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(transaksipembayaran, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(transaksipembayaran, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(nopembayaran, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_nopembayaran))
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(idtransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(detaillayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_detaillayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbidtransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(hargalayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_hargalayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(namapemilik, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_namapemilik, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(namahewan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_namahewan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(hargakamar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_hargakamar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(menu1, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tf_namadokter, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(namadokter, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jumlahhari, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_jumlahhari, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tanggal, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(tf_search, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(tf_diagnosa, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(diagnosa, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(metodepembayaran, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(tf_metodepembayaran, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(SaveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(DeleteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(UpdateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(ResetBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(PrintBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(30, 30, 30)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(194, Short.MAX_VALUE))
        );

        add(jPanel1, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void tf_nopembayaranActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_nopembayaranActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_nopembayaranActionPerformed

    private void SaveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SaveBtnActionPerformed
        try {
           st = cn.createStatement();
            if (tf_nopembayaran.getText().equals("") || cmbidtransaksi.getSelectedItem().equals("")||
                tf_namapemilik.getText().equals("")|| tf_namahewan.getText().equals("")||
                tf_namadokter.getText().equals("")|| tf_detaillayanan.getText().equals("")||
                tf_diagnosa.getText().equals("")|| jDateChooser1.getDate()== null||
                tf_hargalayanan.getText().equals("")|| tf_hargakamar.getText().equals("")|| 
                tf_jumlahhari.getText().equals("")| tf_metodepembayaran.getText().equals("")||
                tf_totalbayar.getText().equals("")||
                tf_bayar.getText().equals("")|| tf_kembalian.getText().equals("") ){
            JOptionPane.showMessageDialog(null, "Data Tidak Boleh Kosong","Validasi Data",JOptionPane.INFORMATION_MESSAGE);
                return;
            } 
            if ("SIMPAN".equals(SaveBtn.getText())) {
                String cek = "SELECT * FROM db_transaksi_pembayaran WHERE no_pembayaran ='"+ tf_nopembayaran.getText()+"'";
                rs = st.executeQuery(cek);
                if(rs.next()) {
                    JOptionPane.showMessageDialog(null, "Maaf data Anda sudah ada");
                }else{
                    
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    String tanggal = sdf.format(jDateChooser1.getDate());

                    
                    String sql ="INSERT INTO db_transaksi_pembayaran VALUES ('"+ tf_nopembayaran.getText()+
                    "','"+cmbidtransaksi.getSelectedItem()+
                    "','"+tf_namapemilik.getText()+
                    "','"+tf_namahewan.getText()+
                    "','"+tf_namadokter.getText()+
                    "','"+tf_detaillayanan.getText()+
                    "','"+tf_diagnosa.getText()+
                    "','" + tanggal +
                    "','"+tf_hargalayanan.getText()+
                    "','"+tf_hargakamar.getText()+
                    "','"+tf_jumlahhari.getText()+
                    "','"+tf_metodepembayaran.getText()+
                    "','"+tf_totalbayar.getText()+
                    "','"+tf_bayar.getText()+
                    "','"+tf_kembalian.getText()+ "')";
                    
                st.executeUpdate(sql);
                JOptionPane.showMessageDialog(null, "Data berhasil disimpan");
                Bersih();
                TampilData(null);
                }
            }else{
            
            }
        } catch (Exception e) {
        }
    }//GEN-LAST:event_SaveBtnActionPerformed

    private void UpdateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdateBtnActionPerformed
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    String tanggalFormatted = sdf.format(jDateChooser1.getDate());

        
        String Update = "UPDATE db_transaksi_pembayaran SET id_transaksi = '"+cmbidtransaksi.getSelectedItem()+
                "', nama_pemilik = '"+tf_namapemilik.getText() +  
                "', nama_hewan = '"+tf_namahewan.getText() + 
                "', nama_dokter = '"+tf_namadokter.getText() + 
                "', detail_layanan = '"+tf_detaillayanan.getText() + 
                "', diagnosa = '"+tf_diagnosa.getText() +
                "', tanggal = '"+tanggalFormatted+ 
                "', harga = '"+tf_hargalayanan.getText() +
                "', harga_kamar = '"+tf_hargakamar.getText() +
                "', jumlah_hari = '"+tf_jumlahhari.getText() +  
                "', metode_pembayaran = '"+tf_metodepembayaran.getText() +
                "', total_bayar = '"+tf_totalbayar.getText() +
                "', bayar = '"+tf_bayar.getText() +
                "', kembalian = '"+tf_kembalian.getText() +
                "' WHERE no_pembayaran = '" + tf_nopembayaran.getText() + "'";

        try {
            st.executeUpdate(Update);
        } catch (SQLException ex) {
            Logger.getLogger(MenuTransaksiPembayaran.class.getName()).log(Level.SEVERE, null, ex);
        }
                JOptionPane.showMessageDialog(null, "Data berhasil diubah");
                Bersih();
                TampilData(null);
    }//GEN-LAST:event_UpdateBtnActionPerformed

    private void DeleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteBtnActionPerformed
    if (tf_nopembayaran.getText().equals("")){
        JOptionPane.showMessageDialog(null, "Silahkan pilih data yang akan dihapus");
    }else{
        int jawab = JOptionPane.showConfirmDialog(null, "Data ini akan dihapus, Yakin?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (jawab == 0) {
            try {
                st = cn.createStatement();
                String sql="DELETE FROM db_transaksi_pembayaran WHERE no_pembayaran ='"+ tf_nopembayaran.getText()+"'"; 
                st.executeUpdate(sql);
                JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
                TampilData(null);
                Bersih();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e);  
            }
        } 
        }
    }//GEN-LAST:event_DeleteBtnActionPerformed

    private void ResetBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ResetBtnActionPerformed
    Bersih();
    }//GEN-LAST:event_ResetBtnActionPerformed

    private void SaveBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SaveBtnMouseEntered
    SaveBtn.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_SaveBtnMouseEntered

    private void SaveBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SaveBtnMouseExited
    SaveBtn.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_SaveBtnMouseExited

    private void UpdateBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_UpdateBtnMouseEntered
    UpdateBtn.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_UpdateBtnMouseEntered

    private void UpdateBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_UpdateBtnMouseExited
    UpdateBtn.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_UpdateBtnMouseExited

    private void DeleteBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DeleteBtnMouseEntered
    DeleteBtn.setBackground(new Color(246,193,204));
    }//GEN-LAST:event_DeleteBtnMouseEntered

    private void DeleteBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DeleteBtnMouseExited
    DeleteBtn.setBackground(new Color(220,20,60));
    }//GEN-LAST:event_DeleteBtnMouseExited

    private void ResetBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ResetBtnMouseEntered
    ResetBtn.setBackground(new Color(180,204,225));
    }//GEN-LAST:event_ResetBtnMouseEntered

    private void ResetBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ResetBtnMouseExited
    ResetBtn.setBackground(new Color(70,130,180));
    }//GEN-LAST:event_ResetBtnMouseExited

    private void jTableTransaksiPembayaranMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableTransaksiPembayaranMouseClicked
    int row=jTableTransaksiPembayaran.getSelectedRow();
    tf_nopembayaran.setText((String)jTableTransaksiPembayaran.getValueAt(row, 1));
    cmbidtransaksi.setSelectedItem((String)jTableTransaksiPembayaran.getValueAt(row, 2));
    tf_namapemilik.setText((String)jTableTransaksiPembayaran.getValueAt(row, 3));
    tf_namahewan.setText((String)jTableTransaksiPembayaran.getValueAt(row, 4));
    tf_namadokter.setText((String)jTableTransaksiPembayaran.getValueAt(row, 5));
    tf_detaillayanan.setText((String)jTableTransaksiPembayaran.getValueAt(row, 6));
    tf_diagnosa.setText((String)jTableTransaksiPembayaran.getValueAt(row, 7));
    Date a=((Date)jTableTransaksiPembayaran.getValueAt(row, 8));
    jDateChooser1.setDate(a);
    tf_hargalayanan.setText((String)jTableTransaksiPembayaran.getValueAt(row, 9));
    tf_hargakamar.setText((String)jTableTransaksiPembayaran.getValueAt(row, 10));
    tf_jumlahhari.setText((String)jTableTransaksiPembayaran.getValueAt(row, 11));
    tf_metodepembayaran.setText((String)jTableTransaksiPembayaran.getValueAt(row, 12));
    tf_totalbayar.setText((String)jTableTransaksiPembayaran.getValueAt(row, 13));
    tf_bayar.setText((String)jTableTransaksiPembayaran.getValueAt(row, 14));
    tf_kembalian.setText((String)jTableTransaksiPembayaran.getValueAt(row, 15));
    }//GEN-LAST:event_jTableTransaksiPembayaranMouseClicked

    private void tf_namadokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_namadokterActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_namadokterActionPerformed

    private void tf_detaillayananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_detaillayananActionPerformed
    
    }//GEN-LAST:event_tf_detaillayananActionPerformed

    private void tf_diagnosaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_diagnosaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_diagnosaActionPerformed

    private void tf_jumlahhariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_jumlahhariActionPerformed
    
    }//GEN-LAST:event_tf_jumlahhariActionPerformed

    private void tf_totalbayarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_totalbayarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_totalbayarActionPerformed

    private void tf_hargalayananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_hargalayananActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_hargalayananActionPerformed

    private void tf_namahewanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_namahewanActionPerformed
    
    }//GEN-LAST:event_tf_namahewanActionPerformed

    private void tf_namapemilikActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_namapemilikActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_namapemilikActionPerformed

    private void tf_bayarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_bayarActionPerformed
    try {
        int total = Integer.parseInt(tf_totalbayar.getText().trim());
        int bayar = Integer.parseInt(tf_bayar.getText().trim());

        if (bayar < total) {
            JOptionPane.showMessageDialog(null, "Maaf, uang Anda tidak cukup untuk melakukan pembayaran");
            tf_kembalian.setText(""); // Kosongkan field kembalian jika gagal
        } else {
            int kembalian = bayar - total;
            tf_kembalian.setText(String.valueOf(kembalian));
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "Input harus berupa angka yang valid");
    }
    }//GEN-LAST:event_tf_bayarActionPerformed

    private void tf_kembalianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_kembalianActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_kembalianActionPerformed

    private void tf_metodepembayaranActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_metodepembayaranActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_metodepembayaranActionPerformed

    private void cmbidtransaksiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbidtransaksiActionPerformed
    try {
        String selectedTransaksi = cmbidtransaksi.getSelectedItem().toString();

        String sql = "SELECT tm.nama_pemilik, tm.nama_hewan, tm.nama_dokter, tm.detail_layanan, " +
                     "tm.diagnosa, tm.harga, tm.harga_kamar, tm.jumlah_hari, tm.total_harga " +
                     "FROM db_transaksi_medis tm " +
                     "WHERE tm.id_transaksi = ?";

            try (PreparedStatement pst = cn.prepareStatement(sql)) {
                pst.setString(1, selectedTransaksi); 
                try (ResultSet rs = pst.executeQuery()) {
                    if (rs.next()) {
                        tf_namapemilik.setText(rs.getString("nama_pemilik"));
                        tf_namahewan.setText(rs.getString("nama_hewan"));
                        tf_namadokter.setText(rs.getString("nama_dokter"));
                        tf_detaillayanan.setText(rs.getString("detail_layanan"));
                        tf_diagnosa.setText(rs.getString("diagnosa"));
                        tf_hargalayanan.setText(rs.getString("harga"));
                        tf_hargakamar.setText(rs.getString("harga_kamar"));
                        tf_jumlahhari.setText(rs.getString("jumlah_hari"));
                        tf_totalbayar.setText(rs.getString("total_harga"));
                    } else {
                        tf_namapemilik.setText("");
                        tf_namahewan.setText("");
                        tf_namadokter.setText("");
                        tf_detaillayanan.setText("");
                        tf_diagnosa.setText("");
                        tf_hargalayanan.setText("");
                        tf_hargakamar.setText("");
                        tf_jumlahhari.setText("");
                        tf_totalbayar.setText("");
                    }
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_cmbidtransaksiActionPerformed

    private void PrintBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PrintBtnMouseEntered
    PrintBtn.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_PrintBtnMouseEntered

    private void PrintBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PrintBtnMouseExited
    PrintBtn.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_PrintBtnMouseExited

    private void PrintBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PrintBtnActionPerformed
    String noPembayaran = tf_nopembayaran.getText().trim();
    Object selectedTransaksi = cmbidtransaksi.getSelectedItem();

    // Validasi input
    if (noPembayaran.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Nomor pembayaran belum diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
    }

    if (selectedTransaksi == null || selectedTransaksi.toString().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "ID Transaksi belum dipilih!", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
    }

    String idTransaksi = selectedTransaksi.toString().trim();

    try {
        // Path laporan
        String reportPath = "src/loginandsignup/LaporanTransaksiPembayaran.jasper";
        File reportFile = new File(reportPath);

        if (!reportFile.exists()) {
            JOptionPane.showMessageDialog(this, "File laporan tidak ditemukan di:\n" + reportFile.getAbsolutePath(), "File Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Parameter laporan
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put("pnopembayaran", noPembayaran);
        parameters.put("pidtransaksi", idTransaksi);

        // Cetak isi laporan
        JasperPrint jasperPrint = JasperFillManager.fillReport(reportPath, parameters, cn);

        // --- Tampilkan Laporan ---
        JasperViewer viewer = new JasperViewer(jasperPrint, false);
        viewer.setExtendedState(JFrame.MAXIMIZED_BOTH); // Maksimalkan jendela

        JRViewer jrv = new JRViewer(jasperPrint);
        jrv.setZoomRatio(0.5f);

        viewer.getContentPane().removeAll();
        viewer.getContentPane().add(jrv);
        viewer.revalidate();
        viewer.repaint();

        viewer.setVisible(true);

        // --- Cetak Otomatis (langsung ke printer default) ---
        int confirmPrint = JOptionPane.showConfirmDialog(this, "Apakah Anda ingin langsung simpan file laporan?", "Cetak", JOptionPane.YES_NO_OPTION);
        if (confirmPrint == JOptionPane.YES_OPTION) {
            JasperPrintManager.printReport(jasperPrint, true); // true = muncul dialog print
        }

        // [Bagian simpan ke PDF dihapus]

    } catch (JRException jrEx) {
        jrEx.printStackTrace();
        JOptionPane.showMessageDialog(this, "Kesalahan saat memproses laporan:\n" + jrEx.getMessage(), "JasperReports Error", JOptionPane.ERROR_MESSAGE);
    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Terjadi kesalahan:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_PrintBtnActionPerformed

    private void tf_hargakamarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_hargakamarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_hargakamarActionPerformed

    private void tf_searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_searchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_searchActionPerformed

    private void tf_searchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tf_searchKeyReleased
    TampilData(tf_search.getText().trim() );
    }//GEN-LAST:event_tf_searchKeyReleased


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private swing.Button DeleteBtn;
    private swing.Button PrintBtn;
    private swing.Button ResetBtn;
    private swing.Button SaveBtn;
    private swing.Button UpdateBtn;
    private javax.swing.JLabel bayar;
    private javax.swing.JComboBox<String> cmbidtransaksi;
    private javax.swing.JLabel detaillayanan;
    private javax.swing.JLabel diagnosa;
    private javax.swing.JLabel hargakamar;
    private javax.swing.JLabel hargalayanan;
    private javax.swing.JLabel idtransaksi;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTableTransaksiPembayaran;
    private javax.swing.JLabel jumlahhari;
    private javax.swing.JLabel kembalian;
    private loginandsignup.Menu menu1;
    private javax.swing.JLabel metodepembayaran;
    private javax.swing.JLabel namadokter;
    private javax.swing.JLabel namahewan;
    private javax.swing.JLabel namapemilik;
    private javax.swing.JLabel nopembayaran;
    private javax.swing.JLabel rp1;
    private javax.swing.JLabel rp2;
    private javax.swing.JLabel rp3;
    private javax.swing.JLabel search;
    private javax.swing.JLabel tanggal;
    private javax.swing.JTextField tf_bayar;
    private javax.swing.JTextField tf_detaillayanan;
    private javax.swing.JTextField tf_diagnosa;
    private javax.swing.JTextField tf_hargakamar;
    private javax.swing.JTextField tf_hargalayanan;
    private javax.swing.JTextField tf_jumlahhari;
    private javax.swing.JTextField tf_kembalian;
    private javax.swing.JTextField tf_metodepembayaran;
    private javax.swing.JTextField tf_namadokter;
    private javax.swing.JTextField tf_namahewan;
    private javax.swing.JTextField tf_namapemilik;
    private javax.swing.JTextField tf_nopembayaran;
    private javax.swing.JTextField tf_search;
    private javax.swing.JTextField tf_totalbayar;
    private javax.swing.JLabel totalbayar;
    private javax.swing.JLabel transaksipembayaran;
    // End of variables declaration//GEN-END:variables

}