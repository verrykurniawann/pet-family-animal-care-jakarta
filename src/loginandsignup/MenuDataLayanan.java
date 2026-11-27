package loginandsignup;

import java.sql.*;
import Config.koneksi;
import java.util.logging.Logger;
import java.awt.Color;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.logging.Level;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperPrintManager;
import net.sf.jasperreports.view.JasperViewer;


/**
 *
 * @author najwan mursyidan
 */


public class MenuDataLayanan extends javax.swing.JPanel {
    
    public Statement st;
    public ResultSet rs;
    Connection cn = Config.koneksi.bukakoneksi();
            
         
    /**
     * Creates new form MenuDataHewan
     */
    public MenuDataLayanan() {
        initComponents();
        TampilData(null);
    }
    
    private void Bersih()  {
    tf_idlayanan.setText("");
    cmbnamalayanan.setSelectedItem("Pilih Layanan");
    tf_detaillayanan.setText("");
    tf_harga.setText("");
    tf_keterangan.setText("");
    tf_search.setText("");
    
    SaveBtn.setText("SIMPAN");
    tf_idlayanan.setEditable(true);
    }
    
    private void TampilData(String cari) {
        DefaultTableModel model = new DefaultTableModel();
         model.addColumn("No.");
                model.addColumn("ID Layanan");
                model.addColumn("Nama Layanan");
                model.addColumn("Detail Layanan");
                model.addColumn("Harga");
                model.addColumn("Keterangan");

        model.setRowCount(0); // Bersihkan isi tabel
        int no = 1;

        String sql;
        if (cari == null || cari.trim().isEmpty()) {
            sql = "SELECT * FROM db_layanan ";
        } else {
            sql = "SELECT * FROM db_layanan "
                + "WHERE id_layanan LIKE '%" + cari + "%' "
                + "OR nama_layanan LIKE '%" + cari + "%' "
                + "OR detail_layanan LIKE '%" + cari + "%' ";
        }

        try {
             st = cn.createStatement();
             rs = st.executeQuery(sql);

           while (rs.next()) {
                    Object[] data = {
                        no ++,
                        rs.getString("id_layanan"),
                        rs.getString("nama_layanan"),
                        rs.getString("detail_layanan"),
                        rs.getString("harga"),
                        rs.getString("keterangan")
                    };
                model.addRow(data);
            }


            jTableDataLayanan.setModel(model);
        } catch (Exception e) {
            e.printStackTrace(); // tampilkan error agar mudah debug
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        layanan = new javax.swing.JLabel();
        idlayanan = new javax.swing.JLabel();
        namalayanan = new javax.swing.JLabel();
        detaillayanan = new javax.swing.JLabel();
        harga = new javax.swing.JLabel();
        keterangan = new javax.swing.JLabel();
        tf_idlayanan = new javax.swing.JTextField();
        cmbnamalayanan = new javax.swing.JComboBox<>();
        tf_detaillayanan = new javax.swing.JTextField();
        tf_harga = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        tf_keterangan = new javax.swing.JTextArea();
        search = new javax.swing.JLabel();
        tf_search = new javax.swing.JTextField();
        SaveBtn = new swing.Button();
        UpdateBtn = new swing.Button();
        DeleteBtn = new swing.Button();
        ResetBtn = new swing.Button();
        PrintBtn = new swing.Button();
        jScrollPane4 = new javax.swing.JScrollPane();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTableDataLayanan = new javax.swing.JTable();

        setLayout(new java.awt.CardLayout());

        jPanel1.setPreferredSize(new java.awt.Dimension(1135, 900));

        layanan.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 28)); // NOI18N
        layanan.setText("Layanan");
        layanan.setPreferredSize(new java.awt.Dimension(150, 30));

        idlayanan.setBackground(new java.awt.Color(0, 0, 0));
        idlayanan.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        idlayanan.setText("ID Layanan");
        idlayanan.setPreferredSize(new java.awt.Dimension(120, 27));

        namalayanan.setBackground(new java.awt.Color(0, 0, 0));
        namalayanan.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        namalayanan.setText("Nama Layanan");
        namalayanan.setPreferredSize(new java.awt.Dimension(120, 27));

        detaillayanan.setBackground(new java.awt.Color(0, 0, 0));
        detaillayanan.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        detaillayanan.setText("Detail Layanan");
        detaillayanan.setPreferredSize(new java.awt.Dimension(120, 27));

        harga.setBackground(new java.awt.Color(0, 0, 0));
        harga.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        harga.setText("Harga");
        harga.setPreferredSize(new java.awt.Dimension(120, 27));

        keterangan.setBackground(new java.awt.Color(0, 0, 0));
        keterangan.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        keterangan.setText("Keterangan");
        keterangan.setPreferredSize(new java.awt.Dimension(120, 27));

        tf_idlayanan.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_idlayanan.setPreferredSize(new java.awt.Dimension(200, 30));
        tf_idlayanan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_idlayananActionPerformed(evt);
            }
        });

        cmbnamalayanan.setFont(new java.awt.Font("TradeGothic", 0, 16)); // NOI18N
        cmbnamalayanan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pilih Layanan", "Pendaftaran Pasien", "Layanan Poli", "Tindakan", "Tindakan Operasi Kucing", "Grooming Kucing", "Grooming Anjing", "Pemeriksaan Laboratorium", "Rawat Inap" }));
        cmbnamalayanan.setPreferredSize(new java.awt.Dimension(200, 30));
        cmbnamalayanan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbnamalayananActionPerformed(evt);
            }
        });

        tf_detaillayanan.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_detaillayanan.setPreferredSize(new java.awt.Dimension(200, 30));
        tf_detaillayanan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_detaillayananActionPerformed(evt);
            }
        });

        tf_harga.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_harga.setPreferredSize(new java.awt.Dimension(200, 30));
        tf_harga.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_hargaActionPerformed(evt);
            }
        });

        jScrollPane2.setPreferredSize(new java.awt.Dimension(253, 96));

        tf_keterangan.setColumns(20);
        tf_keterangan.setFont(new java.awt.Font("TradeGothic", 0, 14)); // NOI18N
        tf_keterangan.setRows(5);
        tf_keterangan.setPreferredSize(new java.awt.Dimension(200, 60));
        jScrollPane2.setViewportView(tf_keterangan);

        search.setBackground(new java.awt.Color(0, 0, 0));
        search.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        search.setText("Cari");
        search.setPreferredSize(new java.awt.Dimension(60, 30));

        tf_search.setPreferredSize(new java.awt.Dimension(200, 30));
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

        jScrollPane3.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
        jScrollPane3.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        jTableDataLayanan.setFont(new java.awt.Font("TradeGothic", 0, 12)); // NOI18N
        jTableDataLayanan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID Layanan", "Nama Layanan", "Detail Layanan", "Harga", "Keterangan"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableDataLayanan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableDataLayananMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(jTableDataLayanan);
        if (jTableDataLayanan.getColumnModel().getColumnCount() > 0) {
            jTableDataLayanan.getColumnModel().getColumn(0).setResizable(false);
            jTableDataLayanan.getColumnModel().getColumn(1).setResizable(false);
            jTableDataLayanan.getColumnModel().getColumn(2).setResizable(false);
            jTableDataLayanan.getColumnModel().getColumn(3).setResizable(false);
            jTableDataLayanan.getColumnModel().getColumn(4).setResizable(false);
        }

        jScrollPane4.setViewportView(jScrollPane3);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(layanan, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(SaveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(35, 35, 35)
                                .addComponent(UpdateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(35, 35, 35)
                                .addComponent(DeleteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(35, 35, 35)
                                .addComponent(ResetBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(35, 35, 35)
                                .addComponent(PrintBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(namalayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(idlayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(detaillayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(30, 30, 30)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cmbnamalayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(tf_detaillayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(tf_idlayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(50, 50, 50)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(harga, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(keterangan, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(30, 30, 30)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(tf_harga, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 950, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(355, 355, 355)
                        .addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(tf_search, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(165, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(layanan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tf_idlayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(idlayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(harga, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_harga, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(50, 50, 50)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(detaillayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_detaillayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(keterangan, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(cmbnamalayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(namalayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(50, 50, 50))
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(6, 6, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_search, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SaveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(UpdateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(DeleteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ResetBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PrintBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(1253, 1253, 1253))
        );

        add(jPanel1, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void tf_idlayananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_idlayananActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_idlayananActionPerformed

    private void tf_hargaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_hargaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_hargaActionPerformed

    private void SaveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SaveBtnActionPerformed
        try {
           st = cn.createStatement();
            if (tf_idlayanan.getText().equals("") || cmbnamalayanan.getSelectedItem().equals("")||
                tf_detaillayanan.getText().equals("") || tf_harga.getText().equals("")||
                tf_keterangan.getText().equals("")){
                JOptionPane.showMessageDialog(null, "Data Tidak Boleh Kosong","Validasi Data",JOptionPane.INFORMATION_MESSAGE);
                return;
            } 
            if ("SIMPAN".equals(SaveBtn.getText())) {
                String cek = "SELECT * FROM db_layanan WHERE id_layanan ='"+ tf_idlayanan.getText()+"'";
                rs = st.executeQuery(cek);
                if(rs.next()) {
                    JOptionPane.showMessageDialog(null, "Maaf data Anda sudah ada");
                }else{
                    String sql ="INSERT INTO db_layanan VALUES ('"+ tf_idlayanan.getText()+
                    "','"+cmbnamalayanan.getSelectedItem()+
                    "','"+tf_detaillayanan.getText()+ 
                    "','"+tf_harga.getText()+
                    "','"+tf_keterangan.getText()+ "')";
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
    String Update = "UPDATE db_layanan SET nama_layanan = '"+cmbnamalayanan.getSelectedItem()+
                "', detail_layanan = '"+tf_detaillayanan.getText()+
                "', harga = '"+tf_harga.getText() +       
                "', keterangan = '"+tf_keterangan.getText() +
                "' WHERE id_layanan = '" + tf_idlayanan.getText() + "'";

        try {
            st.executeUpdate(Update);
        } catch (SQLException ex) {
            Logger.getLogger(MenuDataLayanan.class.getName()).log(Level.SEVERE, null, ex);
        }
                JOptionPane.showMessageDialog(null, "Data berhasil diubah");
                Bersih();
                TampilData(null);
    }//GEN-LAST:event_UpdateBtnActionPerformed

    private void DeleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteBtnActionPerformed
    if (tf_idlayanan.getText().equals("")){
        JOptionPane.showMessageDialog(null, "Silahkan pilih data yang akan dihapus");
    }else{
        int jawab = JOptionPane.showConfirmDialog(null, "Data ini akan dihapus, Yakin?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (jawab == 0) {
            try {
                st = cn.createStatement();
                String sql="DELETE FROM db_layanan WHERE id_layanan ='"+ tf_idlayanan.getText()+"'"; 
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

    private void cmbnamalayananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbnamalayananActionPerformed
    
    }//GEN-LAST:event_cmbnamalayananActionPerformed

    private void jTableDataLayananMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableDataLayananMouseClicked
        tf_idlayanan.setText(jTableDataLayanan.getValueAt(jTableDataLayanan.getSelectedRow(), 1).toString());
        cmbnamalayanan.setSelectedItem(jTableDataLayanan.getValueAt(jTableDataLayanan.getSelectedRow(), 2).toString());
        tf_detaillayanan.setText(jTableDataLayanan.getValueAt(jTableDataLayanan.getSelectedRow(), 3).toString());
        tf_harga.setText(jTableDataLayanan.getValueAt(jTableDataLayanan.getSelectedRow(), 4).toString());
        tf_keterangan.setText(jTableDataLayanan.getValueAt(jTableDataLayanan.getSelectedRow(), 5).toString());
    }//GEN-LAST:event_jTableDataLayananMouseClicked

    private void PrintBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PrintBtnMouseEntered
    PrintBtn.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_PrintBtnMouseEntered

    private void PrintBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PrintBtnMouseExited
    PrintBtn.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_PrintBtnMouseExited

    private void PrintBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PrintBtnActionPerformed
        String search = tf_search.getText();
        
        
        try {
            String reportPath ="src/loginandsignup/LaporanDataLayanan.jasper";
            HashMap<String, Object> hash = new HashMap<>();

            hash.put("pidlayanan", search);
            hash.put("pnamalayanan", search);
            hash.put("pdetaillayanan", search);
            
            JasperPrint print = JasperFillManager.fillReport(reportPath, hash, cn);
            JasperViewer viewer = new JasperViewer(print, false);
            viewer.setExtendedState(JasperViewer.MAXIMIZED_BOTH);
            viewer.setVisible(true);
            
            int confirmPrint = JOptionPane.showConfirmDialog(this, "Apakah Anda ingin langsung simpan file laporan?", "Cetak", JOptionPane.YES_NO_OPTION);
            if (confirmPrint == JOptionPane.YES_OPTION) {
            JasperPrintManager.printReport(print, true); // true = muncul dialog print
        }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal mencetak laporan: " + e.getMessage());
        }
    }//GEN-LAST:event_PrintBtnActionPerformed

    private void tf_detaillayananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_detaillayananActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_detaillayananActionPerformed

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
    private javax.swing.JComboBox<String> cmbnamalayanan;
    private javax.swing.JLabel detaillayanan;
    private javax.swing.JLabel harga;
    private javax.swing.JLabel idlayanan;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTable jTableDataLayanan;
    private javax.swing.JLabel keterangan;
    private javax.swing.JLabel layanan;
    private javax.swing.JLabel namalayanan;
    private javax.swing.JLabel search;
    private javax.swing.JTextField tf_detaillayanan;
    private javax.swing.JTextField tf_harga;
    private javax.swing.JTextField tf_idlayanan;
    private javax.swing.JTextArea tf_keterangan;
    private javax.swing.JTextField tf_search;
    // End of variables declaration//GEN-END:variables

}