package loginandsignup;

import java.sql.*;
import Config.koneksi;
import java.util.logging.Logger;
import java.awt.Color;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.logging.Level;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperPrintManager;
import net.sf.jasperreports.swing.JRViewer;
import net.sf.jasperreports.view.JasperViewer;


/**
 *
 * @author najwan
 */


public class MenuLaporanHewandanDokter extends javax.swing.JPanel {
    
    public Statement st;
    public ResultSet rs;
    Connection cn = Config.koneksi.bukakoneksi();
    String sql;
            
         
    /**
     * Creates new form MenuDataHewan
     */
    public MenuLaporanHewandanDokter() {
        initComponents();
        TampilData(null);
        
    }
    
    private void TampilData(String cari) {
    String sql;

    if (cari == null || cari.trim().isEmpty()) {
        sql = "SELECT h.id_hewan, h.nama_hewan, h.jenis_hewan, h.ras, d.id_dokter, "
            + "d.nama_dokter, d.jadwal_praktik "
            + "FROM db_transaksi_medis tm "
            + "INNER JOIN db_dokter d ON tm.nama_dokter = d.nama_dokter "
            + "INNER JOIN data_hewan_peliharaan h ON tm.nama_hewan = h.nama_hewan ";
    } else {
        sql = "SELECT h.id_hewan, h.nama_hewan, h.jenis_hewan, h.ras, d.id_dokter, "
            + "d.nama_dokter, d.jadwal_praktik "
            + "FROM db_transaksi_medis tm "
            + "INNER JOIN db_dokter d ON tm.nama_dokter = d.nama_dokter "
            + "INNER JOIN data_hewan_peliharaan h ON tm.nama_hewan = h.nama_hewan "
            + "WHERE h.id_hewan LIKE '%" + cari + "%' "
            + "OR h.nama_hewan LIKE '%" + cari + "%' "
            + "OR h.jenis_hewan LIKE '%" + cari + "%' "
            + "OR h.ras LIKE '%" + cari + "%' "
            + "OR d.id_dokter LIKE '%" + cari + "%'"
            + "OR d.nama_dokter LIKE '%" + cari + "%'"
            + "OR d.jadwal_praktik LIKE '%" + cari + "%'";
    }

    try {
        st = cn.createStatement();
        rs = st.executeQuery(sql);

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("No.");
        model.addColumn("Id Hewan");
        model.addColumn("Nama Hewan");
        model.addColumn("Jenis Hewan");
        model.addColumn("Ras");
        model.addColumn("ID Dokter");
        model.addColumn("Nama Dokter");
        model.addColumn("Jadwal Praktik");

        int no = 1;
        model.setRowCount(0); // cukup untuk menghapus semua data

        while (rs.next()) {
            Object[] data = {
                no++,
                rs.getString("id_hewan"),
                rs.getString("nama_hewan"),
                rs.getString("jenis_hewan"),
                rs.getString("ras"),
                rs.getString("id_dokter"),
                rs.getString("nama_dokter"),
                rs.getString("jadwal_praktik")
            };
            model.addRow(data);
        }

        jTableDataHewandanDokter.setModel(model);
    } catch (Exception e) {
        e.printStackTrace(); // tampilkan error agar mudah debug
    }
}


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        laporanhewandandokter = new javax.swing.JLabel();
        search = new javax.swing.JLabel();
        tf_search = new javax.swing.JTextField();
        PrintBtn = new swing.Button();
        jScrollPane2 = new javax.swing.JScrollPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableDataHewandanDokter = new javax.swing.JTable();

        setLayout(new java.awt.CardLayout());

        jPanel1.setPreferredSize(new java.awt.Dimension(1135, 900));

        laporanhewandandokter.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 24)); // NOI18N
        laporanhewandandokter.setText("Laporan Hewan dan Dokter");
        laporanhewandandokter.setPreferredSize(new java.awt.Dimension(400, 30));

        search.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        search.setText("Cari");
        search.setPreferredSize(new java.awt.Dimension(50, 30));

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

        jTableDataHewandanDokter.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID Hewan", "Nama Hewan", "Jenis Hewan", "Ras", "ID Dokter", "Nama Dokter", "Jadwal Praktik"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTableDataHewandanDokter);
        if (jTableDataHewandanDokter.getColumnModel().getColumnCount() > 0) {
            jTableDataHewandanDokter.getColumnModel().getColumn(0).setResizable(false);
            jTableDataHewandanDokter.getColumnModel().getColumn(1).setResizable(false);
            jTableDataHewandanDokter.getColumnModel().getColumn(2).setResizable(false);
            jTableDataHewandanDokter.getColumnModel().getColumn(3).setResizable(false);
            jTableDataHewandanDokter.getColumnModel().getColumn(4).setResizable(false);
            jTableDataHewandanDokter.getColumnModel().getColumn(5).setResizable(false);
            jTableDataHewandanDokter.getColumnModel().getColumn(6).setResizable(false);
        }

        jScrollPane2.setViewportView(jScrollPane1);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 965, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(laporanhewandandokter, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(tf_search, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(100, 100, 100)
                        .addComponent(PrintBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(140, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(laporanhewandandokter, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(100, 100, 100)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(PrintBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_search, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(50, 50, 50)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(397, 397, 397))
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
        String search = tf_search.getText();
        
        if (search.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Silahkan masukkan kolom pencarian!", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
        }
        
        try {
            String reportPath ="src/loginandsignup/LaporanMenuHewandanDokter.jasper";
            
            HashMap<String, Object> hash = new HashMap<>();
            hash.put("pidhewan", search);
            hash.put("pnamahewan", search);
            hash.put("pjenishewan", search);
            hash.put("pras", search);
            hash.put("piddokter", search);
            hash.put("pnamadokter", search);
            hash.put("pjadwalpraktik", search);
            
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
    
    private void tf_searchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tf_searchKeyReleased
    TampilData(tf_search.getText().trim() );
    }//GEN-LAST:event_tf_searchKeyReleased

    private void tf_searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_searchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_searchActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private swing.Button PrintBtn;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTableDataHewandanDokter;
    private javax.swing.JLabel laporanhewandandokter;
    private javax.swing.JLabel search;
    private javax.swing.JTextField tf_search;
    // End of variables declaration//GEN-END:variables

}