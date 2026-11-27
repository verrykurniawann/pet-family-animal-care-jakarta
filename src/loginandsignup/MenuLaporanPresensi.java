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


public class MenuLaporanPresensi extends javax.swing.JPanel {
    
    public Statement st;
    public ResultSet rs;
    Connection cn = Config.koneksi.bukakoneksi();
    String sql;
            
         
    /**
     * Creates new form MenuDataHewan
     */
    public MenuLaporanPresensi() {
        initComponents();
        TampilData(null, null);
        
    }
    
    private void TampilData(Date tanggalMulai, Date tanggalAkhir) {
        String sql = "SELECT tanggal, profesi, nama_dokter, nama_karyawan, presensi, keterangan"
                + " FROM db_presensi";

        // Jika filter tanggal digunakan
        if (tanggalMulai != null && tanggalAkhir != null) {
            sql += " WHERE tanggal BETWEEN ? AND ?";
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
            model.addColumn("Tanggal");
            model.addColumn("Profesi");
            model.addColumn("Nama Dokter");
            model.addColumn("Nama Karyawan");
            model.addColumn("Presensi");
            model.addColumn("Keterangan");

            int no = 1;
            while (rs.next()) {
                Object[] data = {
                    no++,
                    rs.getDate("tanggal"),
                    rs.getString("profesi"),
                    rs.getString("nama_dokter"),
                    rs.getString("nama_karyawan"),
                    rs.getString("presensi"),
                    rs.getString("keterangan")
                };
                model.addRow(data);
            }

            jTableKehadiran.setModel(model);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal mengambil data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        laporanpresensi = new javax.swing.JLabel();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        jDateChooser2 = new com.toedter.calendar.JDateChooser();
        TampilkanBtn = new swing.Button();
        PrintBtn = new swing.Button();
        ResetBtn = new swing.Button();
        jScrollPane2 = new javax.swing.JScrollPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableKehadiran = new javax.swing.JTable();

        setLayout(new java.awt.CardLayout());

        jPanel1.setPreferredSize(new java.awt.Dimension(1135, 900));

        laporanpresensi.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 24)); // NOI18N
        laporanpresensi.setText("Laporan Presensi Dokter dan Karyawan");
        laporanpresensi.setPreferredSize(new java.awt.Dimension(450, 30));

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

        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
        jScrollPane2.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane2.setPreferredSize(new java.awt.Dimension(452, 402));

        jScrollPane1.setPreferredSize(new java.awt.Dimension(462, 402));

        jTableKehadiran.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Tanggal", "Profesi", "Nama Dokter", "Nama Karyawan", "Presensi", "Keterangan"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, true, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableKehadiran.setPreferredSize(new java.awt.Dimension(900, 500));
        jScrollPane1.setViewportView(jTableKehadiran);
        if (jTableKehadiran.getColumnModel().getColumnCount() > 0) {
            jTableKehadiran.getColumnModel().getColumn(0).setResizable(false);
            jTableKehadiran.getColumnModel().getColumn(1).setResizable(false);
            jTableKehadiran.getColumnModel().getColumn(2).setResizable(false);
            jTableKehadiran.getColumnModel().getColumn(3).setResizable(false);
            jTableKehadiran.getColumnModel().getColumn(4).setResizable(false);
            jTableKehadiran.getColumnModel().getColumn(5).setResizable(false);
        }

        jScrollPane2.setViewportView(jScrollPane1);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 965, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(laporanpresensi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
                        .addGap(194, 194, 194))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(laporanpresensi, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 370, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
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
        String reportPath = "src/loginandsignup/LaporanPresensi.jasper";
        HashMap<String, Object> hash = new HashMap<>();

        // Kirim tanggal ke parameter laporan
        hash.put("tanggalMulai", tanggalMulai);
        hash.put("tanggalAkhir", tanggalAkhir);

        JasperPrint jasperPrint = JasperFillManager.fillReport(reportPath, hash, cn);
        JasperViewer viewer = new JasperViewer(jasperPrint, false);
        viewer.setExtendedState(JFrame.MAXIMIZED_BOTH); // Maksimalkan jendela

        JRViewer jrv = new JRViewer(jasperPrint);
        jrv.setZoomRatio(0.75f); 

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
    private javax.swing.JTable jTableKehadiran;
    private javax.swing.JLabel laporanpresensi;
    // End of variables declaration//GEN-END:variables
 }