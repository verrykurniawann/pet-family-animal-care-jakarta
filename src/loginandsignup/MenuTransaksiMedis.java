package loginandsignup;

import java.sql.*;
import Config.koneksi;
import java.util.logging.Logger;
import java.awt.Color;
import java.sql.SQLException;
import java.util.logging.Level;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;


/**
 *
 * @author najwan
 */


public final class MenuTransaksiMedis extends javax.swing.JPanel {
    
    public Statement st;
    public ResultSet rs;
    Connection cn = Config.koneksi.bukakoneksi();
    
    
    /**
     * Creates new form MenuDataHewan
     */
    public MenuTransaksiMedis() {
        initComponents();
        
        ButtonGroup bgRawatInap = new ButtonGroup();
        bgRawatInap.add(rbYa);
        bgRawatInap.add(rbTidak);
        
        hargakamar.setVisible(false);
        tf_hargakamar.setVisible(false);
        jumlahhari.setVisible(false);
        tf_jumlahhari.setVisible(false);
        
        
        TampilData();
        loadNamaPemilik();
        loadNamaDokter();
        loadDetailLayanan();
    }
    
    private void Bersih()  {
    tf_idtransaksi.setText("");
    cmbnamapemilik.setSelectedItem("Nama Pemilik");
    cmbnamahewan.setSelectedItem("Nama Hewan");
    cmbnamadokter.setSelectedItem("Nama Dokter");
    cmbdetaillayanan.setSelectedItem("Pilih");
    tf_hargalayanan.setText("");
    tf_hargakamar.setText("");
    tf_jumlahhari.setText("");
    tf_totalharga.setText("");
    tf_diagnosa.setText(""); 
    
    SaveBtn.setText("SIMPAN");
    tf_idtransaksi.setEditable(true);
    }
    
    public void loadNamaPemilik() {
        try {
            String sql = "SELECT nama_pemilik FROM db_pemilik";
            ResultSet rs = st.executeQuery(sql);
            
            while (rs.next()) {
                String namaPemilik = rs.getString("nama_pemilik");
                cmbnamapemilik.addItem(namaPemilik);
            }

        } catch (SQLException e) {
            System.out.println("Gagal memuat nama pemilik: " + e.getMessage());
        }
    }
    
    
    public void loadNamaDokter() {
        try {
            String sql = "SELECT nama_dokter FROM db_dokter";
            ResultSet rs = st.executeQuery(sql);
            
            while (rs.next()) {
                String namaDokter = rs.getString("nama_dokter");
                cmbnamadokter.addItem(namaDokter);
            }

        } catch (SQLException e) {
            System.out.println("Gagal memuat nama dokter: " + e.getMessage());
        }
    }
    
    private void loadDetailLayanan() {
        try {
            String sql = "SELECT detail_layanan FROM db_layanan";
            ResultSet rs = st.executeQuery(sql);
            
            cmbdetaillayanan.removeAllItems();
            cmbdetaillayanan.addItem("Pilih");

            while (rs.next()) {
                String detailLayanan = rs.getString("detail_layanan");
                cmbdetaillayanan.addItem(detailLayanan);
            }

        } catch (SQLException e) {
            System.out.println("Gagal memuat nama layanan: " + e.getMessage());
        }
    }
    
    private void TampilData() {
        try {
            st = cn.createStatement();
            rs = st.executeQuery("SELECT * FROM db_transaksi_medis ");
            
            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("No.");
            model.addColumn("ID Transaksi");
            model.addColumn("Nama Pemilik");
            model.addColumn("Nama Hewan");
            model.addColumn("Nama Dokter");
            model.addColumn("Detail Layanan");
            model.addColumn("Harga");
            model.addColumn("Harga Kamar/hari");
            model.addColumn("Jumlah Hari");
            model.addColumn("Total Harga");
            model.addColumn("Diagnosis");
            
            int no = 1;
            model.getDataVector().removeAllElements();
            model.fireTableDataChanged();
            model.setRowCount(0);
            
            while (rs.next()) {
                Object[] data = {
                    no ++,
                    rs.getString("id_transaksi"),
                    rs.getString("nama_pemilik"),
                    rs.getString("nama_hewan"),
                    rs.getString("nama_dokter"),
                    rs.getString("detail_layanan"),
                    rs.getString("harga"),
                    rs.getString("harga_kamar"),
                    rs.getString("jumlah_hari"),
                    rs.getString("total_harga"),
                    rs.getString("diagnosa")
                };
                model.addRow(data);
                jTableTransaksiMedis.setModel(model);
            }
        } catch (Exception e) {
        }
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bgRawatInap = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        transaksimedis = new javax.swing.JLabel();
        idtransaksi = new javax.swing.JLabel();
        namapemilik = new javax.swing.JLabel();
        namahewan = new javax.swing.JLabel();
        namadokter = new javax.swing.JLabel();
        detailayanan = new javax.swing.JLabel();
        diagnosa = new javax.swing.JLabel();
        hargalayanan = new javax.swing.JLabel();
        apakahrawatinap = new javax.swing.JLabel();
        hargakamar = new javax.swing.JLabel();
        jumlahhari = new javax.swing.JLabel();
        tf_idtransaksi = new javax.swing.JTextField();
        cmbnamapemilik = new javax.swing.JComboBox<>();
        cmbnamahewan = new javax.swing.JComboBox<>();
        cmbnamadokter = new javax.swing.JComboBox<>();
        cmbdetaillayanan = new javax.swing.JComboBox<>();
        tf_diagnosa = new javax.swing.JTextField();
        tf_hargalayanan = new javax.swing.JTextField();
        rbYa = new javax.swing.JRadioButton();
        rbTidak = new javax.swing.JRadioButton();
        tf_hargakamar = new javax.swing.JTextField();
        tf_jumlahhari = new javax.swing.JTextField();
        SaveBtn = new swing.Button();
        UpdateBtn = new swing.Button();
        DeleteBtn = new swing.Button();
        ResetBtn = new swing.Button();
        menu1 = new loginandsignup.Menu();
        totalharga = new javax.swing.JLabel();
        tf_totalharga = new javax.swing.JTextField();
        rp2 = new javax.swing.JLabel();
        HitungBtn = new swing.Button();
        jScrollPane2 = new javax.swing.JScrollPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableTransaksiMedis = new javax.swing.JTable();

        setLayout(new java.awt.CardLayout());

        jPanel1.setPreferredSize(new java.awt.Dimension(1135, 900));

        transaksimedis.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 24)); // NOI18N
        transaksimedis.setText("Transaksi Diagnosis");
        transaksimedis.setPreferredSize(new java.awt.Dimension(220, 30));

        idtransaksi.setBackground(new java.awt.Color(0, 0, 0));
        idtransaksi.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        idtransaksi.setText("ID Transaksi");
        idtransaksi.setPreferredSize(new java.awt.Dimension(125, 27));

        namapemilik.setBackground(new java.awt.Color(0, 0, 0));
        namapemilik.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        namapemilik.setText("Nama Pemilik");
        namapemilik.setPreferredSize(new java.awt.Dimension(120, 27));

        namahewan.setBackground(new java.awt.Color(0, 0, 0));
        namahewan.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        namahewan.setText("Nama Hewan");
        namahewan.setPreferredSize(new java.awt.Dimension(125, 27));

        namadokter.setBackground(new java.awt.Color(0, 0, 0));
        namadokter.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        namadokter.setText("Nama Dokter");
        namadokter.setPreferredSize(new java.awt.Dimension(125, 27));

        detailayanan.setBackground(new java.awt.Color(0, 0, 0));
        detailayanan.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        detailayanan.setText("Detail Layanan");
        detailayanan.setPreferredSize(new java.awt.Dimension(125, 27));

        diagnosa.setBackground(new java.awt.Color(0, 0, 0));
        diagnosa.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        diagnosa.setText("Diagnosis");
        diagnosa.setPreferredSize(new java.awt.Dimension(155, 30));

        hargalayanan.setBackground(new java.awt.Color(0, 0, 0));
        hargalayanan.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        hargalayanan.setText("Harga Layanan");
        hargalayanan.setPreferredSize(new java.awt.Dimension(155, 30));

        apakahrawatinap.setBackground(new java.awt.Color(0, 0, 0));
        apakahrawatinap.setFont(new java.awt.Font("TradeGothic", 0, 17)); // NOI18N
        apakahrawatinap.setText("Apakah Rawat Inap?");
        apakahrawatinap.setPreferredSize(new java.awt.Dimension(155, 30));

        hargakamar.setBackground(new java.awt.Color(0, 0, 0));
        hargakamar.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        hargakamar.setText("Harga Kamar/ Hari");
        hargakamar.setPreferredSize(new java.awt.Dimension(155, 30));

        jumlahhari.setBackground(new java.awt.Color(0, 0, 0));
        jumlahhari.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        jumlahhari.setText("Jumlah Hari");
        jumlahhari.setPreferredSize(new java.awt.Dimension(155, 30));

        tf_idtransaksi.setBackground(new java.awt.Color(220, 220, 220));
        tf_idtransaksi.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_idtransaksi.setPreferredSize(new java.awt.Dimension(150, 30));
        tf_idtransaksi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_idtransaksiActionPerformed(evt);
            }
        });

        cmbnamapemilik.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        cmbnamapemilik.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nama Pemilik" }));
        cmbnamapemilik.setPreferredSize(new java.awt.Dimension(150, 30));
        cmbnamapemilik.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbnamapemilikActionPerformed(evt);
            }
        });

        cmbnamahewan.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        cmbnamahewan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nama Hewan" }));
        cmbnamahewan.setPreferredSize(new java.awt.Dimension(150, 30));
        cmbnamahewan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbnamahewanActionPerformed(evt);
            }
        });

        cmbnamadokter.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        cmbnamadokter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nama Dokter" }));
        cmbnamadokter.setPreferredSize(new java.awt.Dimension(150, 30));
        cmbnamadokter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbnamadokterActionPerformed(evt);
            }
        });

        cmbdetaillayanan.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        cmbdetaillayanan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pilih" }));
        cmbdetaillayanan.setPreferredSize(new java.awt.Dimension(150, 30));
        cmbdetaillayanan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbdetaillayananActionPerformed(evt);
            }
        });

        tf_diagnosa.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_diagnosa.setPreferredSize(new java.awt.Dimension(150, 30));
        tf_diagnosa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_diagnosaActionPerformed(evt);
            }
        });

        tf_hargalayanan.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_hargalayanan.setPreferredSize(new java.awt.Dimension(150, 30));
        tf_hargalayanan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_hargalayananActionPerformed(evt);
            }
        });

        bgRawatInap.add(rbYa);
        rbYa.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        rbYa.setText("Ya");
        rbYa.setPreferredSize(new java.awt.Dimension(50, 30));
        rbYa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbYaActionPerformed(evt);
            }
        });

        bgRawatInap.add(rbTidak);
        rbTidak.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        rbTidak.setText("Tidak");
        rbTidak.setPreferredSize(new java.awt.Dimension(50, 30));
        rbTidak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbTidakActionPerformed(evt);
            }
        });

        tf_hargakamar.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_hargakamar.setPreferredSize(new java.awt.Dimension(150, 30));
        tf_hargakamar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_hargakamarActionPerformed(evt);
            }
        });

        tf_jumlahhari.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_jumlahhari.setPreferredSize(new java.awt.Dimension(150, 30));
        tf_jumlahhari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_jumlahhariActionPerformed(evt);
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

        totalharga.setBackground(new java.awt.Color(255, 255, 255));
        totalharga.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 18)); // NOI18N
        totalharga.setForeground(new java.awt.Color(255, 255, 255));
        totalharga.setText("Total Harga");

        tf_totalharga.setEditable(false);
        tf_totalharga.setFont(new java.awt.Font("Times New Roman", 0, 20)); // NOI18N
        tf_totalharga.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_totalhargaActionPerformed(evt);
            }
        });

        rp2.setBackground(new java.awt.Color(0, 0, 0));
        rp2.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        rp2.setForeground(new java.awt.Color(255, 255, 255));
        rp2.setText("Rp.");
        rp2.setMinimumSize(new java.awt.Dimension(30, 27));
        rp2.setPreferredSize(new java.awt.Dimension(30, 27));

        javax.swing.GroupLayout menu1Layout = new javax.swing.GroupLayout(menu1);
        menu1.setLayout(menu1Layout);
        menu1Layout.setHorizontalGroup(
            menu1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(menu1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(totalharga, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(90, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, menu1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(rp2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tf_totalharga, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23))
        );
        menu1Layout.setVerticalGroup(
            menu1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(menu1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(totalharga)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(menu1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tf_totalharga, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rp2, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(26, Short.MAX_VALUE))
        );

        HitungBtn.setBackground(new java.awt.Color(153, 242, 200));
        HitungBtn.setForeground(new java.awt.Color(255, 255, 255));
        HitungBtn.setText("HITUNG");
        HitungBtn.setFont(new java.awt.Font("TradeGothic", 0, 20)); // NOI18N
        HitungBtn.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        HitungBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                HitungBtnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                HitungBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                HitungBtnMouseExited(evt);
            }
        });
        HitungBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                HitungBtnActionPerformed(evt);
            }
        });

        jTableTransaksiMedis.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID Transaksi", "Nama Pemilik", "Nama Hewan", "Nama Dokter", "Detail Layanan", "Harga", "Harga Kamar/hari", "Jumlah Hari", "Total Harga", "Diagnosis"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableTransaksiMedis.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableTransaksiMedisMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTableTransaksiMedis);
        if (jTableTransaksiMedis.getColumnModel().getColumnCount() > 0) {
            jTableTransaksiMedis.getColumnModel().getColumn(0).setResizable(false);
            jTableTransaksiMedis.getColumnModel().getColumn(1).setResizable(false);
            jTableTransaksiMedis.getColumnModel().getColumn(2).setResizable(false);
            jTableTransaksiMedis.getColumnModel().getColumn(3).setResizable(false);
            jTableTransaksiMedis.getColumnModel().getColumn(4).setResizable(false);
            jTableTransaksiMedis.getColumnModel().getColumn(5).setResizable(false);
            jTableTransaksiMedis.getColumnModel().getColumn(6).setResizable(false);
            jTableTransaksiMedis.getColumnModel().getColumn(7).setResizable(false);
            jTableTransaksiMedis.getColumnModel().getColumn(8).setResizable(false);
            jTableTransaksiMedis.getColumnModel().getColumn(9).setResizable(false);
        }

        jScrollPane2.setViewportView(jScrollPane1);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(detailayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(cmbdetaillayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(hargakamar, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jumlahhari, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(22, 22, 22)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(tf_hargakamar, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_jumlahhari, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(185, 185, 185)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(DeleteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(UpdateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(185, 185, 185)))
                        .addGap(35, 35, 35)
                        .addComponent(ResetBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 965, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(SaveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(namapemilik, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(namadokter, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(namahewan, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(idtransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(20, 20, 20)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(cmbnamahewan, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(cmbnamadokter, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(tf_idtransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(cmbnamapemilik, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGap(20, 20, 20)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(hargalayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(diagnosa, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(apakahrawatinap, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(20, 20, 20)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(tf_hargalayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(tf_diagnosa, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(2, 2, 2)
                                        .addComponent(rbYa, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(20, 20, 20)
                                        .addComponent(rbTidak, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addComponent(transaksimedis, javax.swing.GroupLayout.PREFERRED_SIZE, 267, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(17, 17, 17)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(menu1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(HitungBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(160, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(transaksimedis, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tf_idtransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(idtransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(HitungBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(menu1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(namapemilik, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbnamapemilik, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(diagnosa, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_diagnosa, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(namahewan, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(hargalayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tf_hargalayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbnamahewan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(namadokter, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbnamadokter, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(rbYa, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(rbTidak, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(apakahrawatinap, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(5, 5, 5)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(hargakamar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_hargakamar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(detailayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbdetaillayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tf_jumlahhari, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jumlahhari, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SaveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(UpdateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(DeleteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ResetBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(1588, 1588, 1588))
        );

        add(jPanel1, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void tf_idtransaksiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_idtransaksiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_idtransaksiActionPerformed

    private void SaveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SaveBtnActionPerformed
    try {
        // Validasi umum
        if (tf_idtransaksi.getText().trim().isEmpty() ||
            cmbnamapemilik.getSelectedItem() == null || cmbnamapemilik.getSelectedItem().toString().trim().isEmpty() ||
            cmbnamahewan.getSelectedItem() == null || cmbnamahewan.getSelectedItem().toString().trim().isEmpty() ||
            cmbnamadokter.getSelectedItem() == null || cmbnamadokter.getSelectedItem().toString().trim().isEmpty() ||
            cmbdetaillayanan.getSelectedItem() == null || cmbdetaillayanan.getSelectedItem().toString().trim().isEmpty() ||
            tf_hargalayanan.getText().trim().isEmpty() ||
            tf_totalharga.getText().trim().isEmpty() ||
            tf_diagnosa.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(null, "Data Tidak Boleh Kosong", "Validasi Data", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Validasi khusus Rawat Inap
        if (rbYa.isSelected()) {
            if (tf_hargakamar.getText().trim().isEmpty() || tf_jumlahhari.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Jika Rawat Inap dipilih YA, maka Harga Kamar dan Jumlah Hari wajib diisi", "Validasi Rawat Inap", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        st = cn.createStatement();

        if ("SIMPAN".equals(SaveBtn.getText())) {
            String cek = "SELECT * FROM db_transaksi_medis WHERE id_transaksi = '" + tf_idtransaksi.getText() + "'";
            rs = st.executeQuery(cek);

            if (rs.next()) {
                JOptionPane.showMessageDialog(null, "Maaf, data dengan ID tersebut sudah ada.");
            } else {
                // Set default 0 jika Tidak rawat inap
                String hargaKamar = rbTidak.isSelected() ? "100000" : tf_hargakamar.getText().trim();
                String jumlahHari = rbTidak.isSelected() ? "0" : tf_jumlahhari.getText().trim();

                String sql = "INSERT INTO db_transaksi_medis (id_transaksi, nama_pemilik, "
                            + "nama_hewan, nama_dokter, detail_layanan, harga, harga_kamar, "
                            + "jumlah_hari, total_harga, diagnosa) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

                PreparedStatement ps = cn.prepareStatement(sql);
                ps.setString(1, tf_idtransaksi.getText().trim());
                ps.setString(2, cmbnamapemilik.getSelectedItem().toString().trim());
                ps.setString(3, cmbnamahewan.getSelectedItem().toString().trim());
                ps.setString(4, cmbnamadokter.getSelectedItem().toString().trim());
                ps.setString(5, cmbdetaillayanan.getSelectedItem().toString().trim());
                ps.setString(6, tf_hargalayanan.getText().trim());
                ps.setString(7, hargaKamar);
                ps.setString(8, jumlahHari);
                ps.setString(9, tf_totalharga.getText().trim());
                ps.setString(10, tf_diagnosa.getText().trim());

                ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data berhasil disimpan");

                Bersih();
                TampilData();
            }
        } else {
            // Logika untuk update (jika diperlukan)
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Terjadi kesalahan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        e.printStackTrace(); // Untuk debugging
    }
    }//GEN-LAST:event_SaveBtnActionPerformed

    private void UpdateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdateBtnActionPerformed
    try {
        if (tf_idtransaksi.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "ID Transaksi tidak boleh kosong.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Validasi untuk kondisi YA (rawat inap)
        if (rbYa.isSelected()) {
            if (tf_hargakamar.getText().trim().isEmpty() || tf_jumlahhari.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Jika memilih YA untuk rawat inap, maka harga kamar dan jumlah hari wajib diisi.", "Validasi Rawat Inap", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        // Set default 0 jika rawat inap TIDAK dipilih
        String hargaKamar = rbTidak.isSelected() ? "100000" : tf_hargakamar.getText().trim();
        String jumlahHari = rbTidak.isSelected() ? "0" : tf_jumlahhari.getText().trim();

        String updateSql = "UPDATE db_transaksi_medis SET nama_pemilik = ?, nama_hewan = ?, nama_dokter = ?, " +
                           "detail_layanan = ?, harga = ?, harga_kamar = ?, jumlah_hari = ?, total_harga = ?, " +
                           "diagnosa = ? WHERE id_transaksi = ?";

        PreparedStatement ps = cn.prepareStatement(updateSql);
        ps.setString(1, cmbnamapemilik.getSelectedItem().toString().trim());
        ps.setString(2, cmbnamahewan.getSelectedItem().toString().trim());
        ps.setString(3, cmbnamadokter.getSelectedItem().toString().trim());
        ps.setString(4, cmbdetaillayanan.getSelectedItem().toString().trim());
        ps.setString(5, tf_hargalayanan.getText().trim());
        ps.setString(6, hargaKamar);
        ps.setString(7, jumlahHari);
        ps.setString(8, tf_totalharga.getText().trim());
        ps.setString(9, tf_diagnosa.getText().trim());
        ps.setString(10, tf_idtransaksi.getText().trim());

        ps.executeUpdate();

        JOptionPane.showMessageDialog(null, "Data berhasil diubah.");
        Bersih();
        TampilData();

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat mengubah data: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        Logger.getLogger(MenuTransaksiMedis.class.getName()).log(Level.SEVERE, null, ex);
    }
    }//GEN-LAST:event_UpdateBtnActionPerformed

    private void DeleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteBtnActionPerformed
    if (tf_idtransaksi.getText().equals("")){
        JOptionPane.showMessageDialog(null, "Silahkan pilih data yang akan dihapus");
    }else{
        int jawab = JOptionPane.showConfirmDialog(null, "Data ini akan dihapus, Yakin?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (jawab == 0) {
            try {
                st = cn.createStatement();
                String sql="DELETE FROM db_transaksi_medis WHERE id_transaksi ='"+ tf_idtransaksi.getText()+"'"; 
                st.executeUpdate(sql);
                JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
                TampilData();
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

    private void tf_diagnosaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_diagnosaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_diagnosaActionPerformed

    private void tf_jumlahhariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_jumlahhariActionPerformed
    
    }//GEN-LAST:event_tf_jumlahhariActionPerformed

    private void tf_totalhargaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_totalhargaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_totalhargaActionPerformed

    private void tf_hargalayananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_hargalayananActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_hargalayananActionPerformed

    private void HitungBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_HitungBtnMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_HitungBtnMouseEntered

    private void HitungBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_HitungBtnMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_HitungBtnMouseExited

    private void HitungBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_HitungBtnActionPerformed
     try {
        // Validasi tf_harga wajib diisi
        if (tf_hargalayanan.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Harga layanan belum diisi.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int Harga = Integer.parseInt(tf_hargalayanan.getText());
        int hasil;

        if (rbYa.isSelected()) {
            // Validasi jika rawat inap, kedua field wajib diisi
            if (tf_jumlahhari.getText().isEmpty() || tf_hargakamar.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Harap isi Jumlah Hari dan Harga Kamar untuk rawat inap.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int JumlahHari = Integer.parseInt(tf_jumlahhari.getText());
            int HargaKamar = Integer.parseInt(tf_hargakamar.getText());

            hasil = Harga + (JumlahHari * HargaKamar);
        } else {
            // Jika rawat inap tidak dipilih, cukup ambil harga
            hasil = Harga;
        }

        tf_totalharga.setText(String.valueOf(hasil));
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "Input harus berupa angka. Periksa kembali semua kolom.", "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_HitungBtnActionPerformed

    private void HitungBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_HitungBtnMouseClicked
    HitungBtn.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_HitungBtnMouseClicked

    private void jTableTransaksiMedisMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableTransaksiMedisMouseClicked
    int row = jTableTransaksiMedis.getSelectedRow();
    
    tf_idtransaksi.setText(jTableTransaksiMedis.getValueAt(row, 1).toString());
    cmbnamapemilik.setSelectedItem(jTableTransaksiMedis.getValueAt(row, 2).toString());
    cmbnamahewan.setSelectedItem(jTableTransaksiMedis.getValueAt(row, 3).toString());
    cmbnamadokter.setSelectedItem(jTableTransaksiMedis.getValueAt(row, 4).toString());
    cmbdetaillayanan.setSelectedItem(jTableTransaksiMedis.getValueAt(row, 5).toString());
    tf_hargalayanan.setText(jTableTransaksiMedis.getValueAt(row, 6).toString());
    tf_hargakamar.setText(jTableTransaksiMedis.getValueAt(row, 7).toString());
    tf_jumlahhari.setText(jTableTransaksiMedis.getValueAt(row, 8).toString());
    tf_totalharga.setText(jTableTransaksiMedis.getValueAt(row, 9).toString());
    tf_diagnosa.setText(jTableTransaksiMedis.getValueAt(row, 10).toString());
    }//GEN-LAST:event_jTableTransaksiMedisMouseClicked

    private void cmbnamapemilikActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbnamapemilikActionPerformed
       try {
        // Ambil nama pemilik yang dipilih di ComboBox
        String namaPemilik = cmbnamapemilik.getSelectedItem().toString().trim();

        // Kosongkan ComboBox nama hewan sebelum mengisi ulang
        cmbnamahewan.removeAllItems(); // <-- baris penting untuk reset isi ComboBox
        cmbnamahewan.addItem("Nama Hewan");
        
        // Cari ID pemilik berdasarkan nama
        String sqlGetId = "SELECT id_pemilik FROM db_pemilik WHERE TRIM(nama_pemilik) = ?";
        try (PreparedStatement pstGetId = cn.prepareStatement(sqlGetId)) {
            pstGetId.setString(1, namaPemilik);
            try (ResultSet rsId = pstGetId.executeQuery()) {
                if (rsId.next()) {
                    String idPemilik = rsId.getString("id_pemilik");

                    // Ambil daftar nama hewan berdasarkan ID pemilik
                    String sqlGetHewan = "SELECT nama_hewan FROM data_hewan_peliharaan WHERE id_pemilik = ?";
                    try (PreparedStatement pstGetHewan = cn.prepareStatement(sqlGetHewan)) {
                        pstGetHewan.setString(1, idPemilik);
                        try (ResultSet rsHewan = pstGetHewan.executeQuery()) {
                            boolean adaData = false;
                            while (rsHewan.next()) {
                                String namaHewan = rsHewan.getString("nama_hewan");
                                cmbnamahewan.addItem(namaHewan);
                                adaData = true;
                            }
                            if (!adaData) {
                                cmbnamahewan.addItem("(tidak ada hewan)");
                            }
                        }
                    }
                } else {
                    
                }
            }
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Terjadi kesalahan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_cmbnamapemilikActionPerformed

    private void cmbnamahewanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbnamahewanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbnamahewanActionPerformed
    
    private void cmbnamadokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbnamadokterActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbnamadokterActionPerformed

    private void cmbdetaillayananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbdetaillayananActionPerformed
    Object selectedItem = cmbdetaillayanan.getSelectedItem();
    if (selectedItem == null) {
        return;
    }

    String selectedTransaksi = selectedItem.toString();
    
    // Jika user belum memilih data (masih teks default), tidak perlu query
    if (selectedTransaksi.equals("Pilih")) {
        tf_hargalayanan.setText(""); // Kosongkan field harga
        return;
    }

    String sql = "SELECT harga FROM db_layanan WHERE detail_layanan = ?";

    try (PreparedStatement pst = cn.prepareStatement(sql)) {
        pst.setString(1, selectedTransaksi); 
        try (ResultSet rs = pst.executeQuery()) {
            if (rs.next()) {
                tf_hargalayanan.setText(rs.getString("harga"));
            } else {
                tf_hargalayanan.setText("");
                JOptionPane.showMessageDialog(null, "Data tidak ditemukan untuk layanan ini.");
            }
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Terjadi kesalahan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_cmbdetaillayananActionPerformed

    private void tf_hargakamarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_hargakamarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_hargakamarActionPerformed

    private void rbYaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbYaActionPerformed
    hargakamar.setVisible(true);
    tf_hargakamar.setVisible(true);
    jumlahhari.setVisible(true);
    tf_jumlahhari.setVisible(true);
    }//GEN-LAST:event_rbYaActionPerformed

    private void rbTidakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbTidakActionPerformed
    hargakamar.setVisible(false);
    tf_hargakamar.setVisible(false);
    jumlahhari.setVisible(false);
    tf_jumlahhari.setVisible(false);
    
    tf_hargakamar.setText("");
    tf_jumlahhari.setText("");
    }//GEN-LAST:event_rbTidakActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private swing.Button DeleteBtn;
    private swing.Button HitungBtn;
    private swing.Button ResetBtn;
    private swing.Button SaveBtn;
    private swing.Button UpdateBtn;
    private javax.swing.JLabel apakahrawatinap;
    private javax.swing.ButtonGroup bgRawatInap;
    private javax.swing.JComboBox<String> cmbdetaillayanan;
    private javax.swing.JComboBox<String> cmbnamadokter;
    private javax.swing.JComboBox<String> cmbnamahewan;
    private javax.swing.JComboBox<String> cmbnamapemilik;
    private javax.swing.JLabel detailayanan;
    private javax.swing.JLabel diagnosa;
    private javax.swing.JLabel hargakamar;
    private javax.swing.JLabel hargalayanan;
    private javax.swing.JLabel idtransaksi;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTableTransaksiMedis;
    private javax.swing.JLabel jumlahhari;
    private loginandsignup.Menu menu1;
    private javax.swing.JLabel namadokter;
    private javax.swing.JLabel namahewan;
    private javax.swing.JLabel namapemilik;
    private javax.swing.JRadioButton rbTidak;
    private javax.swing.JRadioButton rbYa;
    private javax.swing.JLabel rp2;
    private javax.swing.JTextField tf_diagnosa;
    private javax.swing.JTextField tf_hargakamar;
    private javax.swing.JTextField tf_hargalayanan;
    private javax.swing.JTextField tf_idtransaksi;
    private javax.swing.JTextField tf_jumlahhari;
    private javax.swing.JTextField tf_totalharga;
    private javax.swing.JLabel totalharga;
    private javax.swing.JLabel transaksimedis;
    // End of variables declaration//GEN-END:variables

}