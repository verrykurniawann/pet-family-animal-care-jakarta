package loginandsignup;

import java.sql.*;
import Config.koneksi;
import java.util.logging.Logger;
import java.awt.Color;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Date;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperPrintManager;
import net.sf.jasperreports.swing.JRViewer;
import net.sf.jasperreports.view.JasperViewer;


/**
 *
 * @author najwan
 */


public class MenuLaporanTransaksiPembayaran extends javax.swing.JPanel {
    
    public Statement st;
    public ResultSet rs;
    Connection cn = Config.koneksi.bukakoneksi();
    String sql;
            
         
    /**
     * Creates new form MenuDataHewan
     */
    public MenuLaporanTransaksiPembayaran() {
        initComponents();
        TampilData(null, null);
        
    }
    
    private void TampilData(Date tanggalMulai, Date tanggalAkhir) {
        String sql = "SELECT tp.no_pembayaran, tp.id_transaksi, p.id_pemilik, tp.nama_pemilik, "
                + "h.id_hewan, tp.nama_hewan, d.id_dokter, tp.nama_dokter, tp.detail_layanan, "
                + "tp.tanggal, tp.harga, tp.harga_kamar, tp.jumlah_hari, tp.total_bayar,"
                + " tp.metode_pembayaran "
                + "FROM db_transaksi_pembayaran tp "
                + "INNER JOIN db_pemilik p ON tp.nama_pemilik = p.nama_pemilik "
                + "INNER JOIN data_hewan_peliharaan h ON tp.nama_hewan = h.nama_hewan "
                + "INNER JOIN db_dokter d ON tp.nama_dokter = d.nama_dokter ";

        // Jika filter tanggal digunakan
        if (tanggalMulai != null && tanggalAkhir != null) {
            sql += "WHERE tp.tanggal BETWEEN ? AND ?";
        }

        try {
            PreparedStatement pst = cn.prepareStatement(sql);

            if (tanggalMulai != null && tanggalAkhir != null) {
                java.sql.Date tgl1 = new java.sql.Date(tanggalMulai.getTime());
                java.sql.Date tgl2 = new java.sql.Date(tanggalAkhir.getTime());
                pst.setDate(1, tgl1);
                pst.setDate(2, tgl2);
            }

            ResultSet rs = pst.executeQuery();
            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("No.");
            model.addColumn("No Pembayaran");
            model.addColumn("ID Transaksi");
            model.addColumn("ID Pemilik");
            model.addColumn("Nama Pemilik");
            model.addColumn("ID Hewan");
            model.addColumn("Nama Hewan");
            model.addColumn("ID Dokter");
            model.addColumn("Nama Dokter");
            model.addColumn("Detail Layanan");
            model.addColumn("Tanggal");
            model.addColumn("Harga");
            model.addColumn("Harga Kamar");
            model.addColumn("Jumlah Hari");
            model.addColumn("Total Harga");
            model.addColumn("Metode Pembayaran");

            int no = 1;
            while (rs.next()) {
                Object[] data = {
                    no++,
                    rs.getString("no_pembayaran"),
                    rs.getString("id_transaksi"),
                    rs.getString("id_pemilik"),
                    rs.getString("nama_pemilik"),
                    rs.getString("id_hewan"),
                    rs.getString("nama_hewan"),
                    rs.getString("id_dokter"),
                    rs.getString("nama_dokter"),
                    rs.getString("detail_layanan"),
                    rs.getString("tanggal"),
                    rs.getString("harga"),
                    rs.getString("harga_kamar"),
                    rs.getString("jumlah_hari"),
                    rs.getString("total_bayar"),
                    rs.getString("metode_pembayaran")
                };
                model.addRow(data);
            }

            jTableDataTransaksiPembayaran.setModel(model);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal mengambil data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        laporantransaksipembayaran = new javax.swing.JLabel();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        jDateChooser2 = new com.toedter.calendar.JDateChooser();
        TampilkanBtn = new swing.Button();
        PrintBtn = new swing.Button();
        ResetBtn = new swing.Button();
        jScrollPane2 = new javax.swing.JScrollPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableDataTransaksiPembayaran = new javax.swing.JTable();

        setLayout(new java.awt.CardLayout());

        jPanel1.setPreferredSize(new java.awt.Dimension(1135, 900));

        laporantransaksipembayaran.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 24)); // NOI18N
        laporantransaksipembayaran.setText("Laporan Transaksi Pembayaran");
        laporantransaksipembayaran.setPreferredSize(new java.awt.Dimension(450, 30));

        TampilkanBtn.setBackground(new java.awt.Color(70, 130, 180));
        TampilkanBtn.setForeground(new java.awt.Color(255, 255, 255));
        TampilkanBtn.setText("TAMPILKAN");
        TampilkanBtn.setFont(new java.awt.Font("TradeGothic", 0, 24)); // NOI18N
        TampilkanBtn.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        TampilkanBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                TampilkanBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                TampilkanBtnMouseExited(evt);
            }
        });
        TampilkanBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TampilkanBtnActionPerformed(evt);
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

        jScrollPane2.setPreferredSize(new java.awt.Dimension(965, 250));

        jTableDataTransaksiPembayaran.setModel(new javax.swing.table.DefaultTableModel(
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
                "No Pembayaran", "ID Transaksi", "ID Pemilik", "Nama Pemilik", "ID Hewan", "Nama Hewan", "ID Dokter", "Nama Dokter", "Detail  Layanan", "Tanggal", "Harga", "Harga Kamar", "Jumlah Hari", "Total Harga", "Metode Pembayaran"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTableDataTransaksiPembayaran);
        if (jTableDataTransaksiPembayaran.getColumnModel().getColumnCount() > 0) {
            jTableDataTransaksiPembayaran.getColumnModel().getColumn(0).setResizable(false);
            jTableDataTransaksiPembayaran.getColumnModel().getColumn(1).setResizable(false);
            jTableDataTransaksiPembayaran.getColumnModel().getColumn(2).setResizable(false);
            jTableDataTransaksiPembayaran.getColumnModel().getColumn(3).setResizable(false);
            jTableDataTransaksiPembayaran.getColumnModel().getColumn(4).setResizable(false);
            jTableDataTransaksiPembayaran.getColumnModel().getColumn(5).setResizable(false);
            jTableDataTransaksiPembayaran.getColumnModel().getColumn(6).setResizable(false);
            jTableDataTransaksiPembayaran.getColumnModel().getColumn(7).setResizable(false);
            jTableDataTransaksiPembayaran.getColumnModel().getColumn(8).setResizable(false);
            jTableDataTransaksiPembayaran.getColumnModel().getColumn(9).setResizable(false);
            jTableDataTransaksiPembayaran.getColumnModel().getColumn(10).setResizable(false);
            jTableDataTransaksiPembayaran.getColumnModel().getColumn(11).setResizable(false);
            jTableDataTransaksiPembayaran.getColumnModel().getColumn(12).setResizable(false);
            jTableDataTransaksiPembayaran.getColumnModel().getColumn(13).setResizable(false);
            jTableDataTransaksiPembayaran.getColumnModel().getColumn(14).setResizable(false);
        }

        jScrollPane2.setViewportView(jScrollPane1);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(35, 35, 35)
                            .addComponent(jDateChooser2, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(50, 50, 50)
                            .addComponent(TampilkanBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(35, 35, 35)
                            .addComponent(PrintBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(35, 35, 35)
                            .addComponent(ResetBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(15, 15, 15))
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 965, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(laporantransaksipembayaran, javax.swing.GroupLayout.PREFERRED_SIZE, 450, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(140, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(laporantransaksipembayaran, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(100, 100, 100)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jDateChooser2, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
                        .addComponent(jDateChooser1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(PrintBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TampilkanBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(ResetBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(50, 50, 50)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(300, Short.MAX_VALUE))
        );

        add(jPanel1, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void PrintBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PrintBtnMouseEntered
    PrintBtn.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_PrintBtnMouseEntered

    private void PrintBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PrintBtnMouseExited
    PrintBtn.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_PrintBtnMouseExited

    private void PrintBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PrintBtnActionPerformed
    Date tanggalMulai = jDateChooser1.getDate();
    Date tanggalAkhir = jDateChooser2.getDate();
    
    if (tanggalMulai == null || tanggalAkhir == null) {
        JOptionPane.showMessageDialog(this, "Silakan pilih tanggal mulai dan tanggal akhir!", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
    }
    
    try {
        String reportPath = "src/loginandsignup/LaporanMenuTransaksiPembayaran.jasper";
        HashMap<String, Object> hash = new HashMap<>();

        // Kirim tanggal ke parameter laporan
        hash.put("tanggalMulai", tanggalMulai);
        hash.put("tanggalAkhir", tanggalAkhir);

        JasperPrint jasperPrint = JasperFillManager.fillReport(reportPath, hash, cn);
        JasperViewer viewer = new JasperViewer(jasperPrint, false);
        viewer.setExtendedState(JFrame.MAXIMIZED_BOTH); // Maksimalkan jendela

        JRViewer jrv = new JRViewer(jasperPrint);
        jrv.setZoomRatio(0.5f); // 👈 Set zoom ke 50%

        viewer.getContentPane().removeAll();
        viewer.getContentPane().add(jrv);
        viewer.revalidate();
        viewer.repaint();
        viewer.setVisible(true);
        
        int confirmPrint = JOptionPane.showConfirmDialog(this, "Apakah Anda ingin langsung simpan file laporan?", "Cetak", JOptionPane.YES_NO_OPTION);
            if (confirmPrint == JOptionPane.YES_OPTION) {
            JasperPrintManager.printReport(jasperPrint, true); // true = muncul dialog print
        }
        
    } catch (Exception e) {
        e.printStackTrace();
    }
    }//GEN-LAST:event_PrintBtnActionPerformed

    private void TampilkanBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TampilkanBtnMouseEntered
        TampilkanBtn.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_TampilkanBtnMouseEntered

    private void TampilkanBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TampilkanBtnMouseExited
        TampilkanBtn.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_TampilkanBtnMouseExited

    private void TampilkanBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TampilkanBtnActionPerformed
    Date tanggalMulai = jDateChooser1.getDate();
    Date tanggalAkhir = jDateChooser2.getDate();

    if (tanggalMulai == null || tanggalAkhir == null) {
        JOptionPane.showMessageDialog(this, "Silakan pilih periode tanggal terlebih dahulu!");
        return;
    }

    // Validasi: tanggal mulai tidak boleh setelah tanggal akhir
    if (tanggalMulai.after(tanggalAkhir)) {
        JOptionPane.showMessageDialog(this, "Tanggal mulai tidak boleh setelah tanggal akhir.");
        return;
    }

    TampilData(tanggalMulai, tanggalAkhir);
    }//GEN-LAST:event_TampilkanBtnActionPerformed

    private void ResetBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ResetBtnMouseEntered
        ResetBtn.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_ResetBtnMouseEntered

    private void ResetBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ResetBtnMouseExited
        ResetBtn.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_ResetBtnMouseExited

    private void ResetBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ResetBtnActionPerformed
    jDateChooser1.setDate(null);
    jDateChooser2.setDate(null);
    
    // Tampilkan semua data tanpa filter tanggal
    TampilData(null, null);
    }//GEN-LAST:event_ResetBtnActionPerformed
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private swing.Button PrintBtn;
    private swing.Button ResetBtn;
    private swing.Button TampilkanBtn;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private com.toedter.calendar.JDateChooser jDateChooser2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTableDataTransaksiPembayaran;
    private javax.swing.JLabel laporantransaksipembayaran;
    // End of variables declaration//GEN-END:variables

}