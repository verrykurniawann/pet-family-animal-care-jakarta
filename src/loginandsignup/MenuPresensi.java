package loginandsignup;

import java.sql.*;
import Config.koneksi;
import java.awt.Color;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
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


public final class MenuPresensi extends javax.swing.JPanel {
    
    public Statement st;
    public ResultSet rs;
    Connection cn = Config.koneksi.bukakoneksi();
    
    
    /**
     * Creates new form MenuDataHewan
     */
    public MenuPresensi() {
        initComponents();
        
        ButtonGroup bgPilihProfesi = new ButtonGroup();
        bgPilihProfesi.add(rbDokter);
        bgPilihProfesi.add(rbKaryawan);
        
        namadokter.setVisible(false);
        cmbnamadokter.setVisible(false);
        namakaryawan.setVisible(false);
        cmbnamakaryawan.setVisible(false);
        
        
        TampilData(null);
        loadNamaKaryawan();
        loadNamaDokter();
        keterangan.setVisible(false);
        tf_keterangan.setVisible(false);
        
        cmbpresensi.addActionListener(new java.awt.event.ActionListener() {
    @Override
    public void actionPerformed(java.awt.event.ActionEvent evt) {
        Object selectedItem = cmbpresensi.getSelectedItem();
        if (selectedItem != null) {
            String selected = selectedItem.toString();
            if (selected.equalsIgnoreCase("Hadir") || selected.equalsIgnoreCase("Tidak Hadir")) {
                tf_keterangan.setText("-");
            } else {
                tf_keterangan.setText("");
            }
        } else {
            tf_keterangan.setText("");
        }
    }
});

    }
    
    private void Bersih()  {
    jDateChooser1.setDate(null);
     rbDokter.setSelected(false);
    rbKaryawan.setSelected(false);
    cmbnamadokter.setSelectedItem("-- Pilih Nama Dokter --");
    cmbnamakaryawan.setSelectedItem("-- Pilih Nama Karyawan --");
    cmbpresensi.setSelectedItem("Pilih");
    tf_keterangan.setText("");
    tf_search.setText("");
    
    SaveBtn.setText("SIMPAN");
    }
    
    public void loadNamaKaryawan() {
    try {
        cmbnamakaryawan.removeAllItems(); // Clear isi sebelumnya
        cmbnamakaryawan.addItem("-- Pilih Nama Karyawan --"); // Tambahkan placeholder
        
        String sql = "SELECT nama_karyawan FROM db_karyawan ORDER BY nama_karyawan ASC";
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            String namaKaryawan = rs.getString("nama_karyawan");
            cmbnamakaryawan.addItem(namaKaryawan);
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal memuat nama karyawan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}

public void loadNamaDokter() {
    try {
        cmbnamadokter.removeAllItems(); // Clear isi sebelumnya
        cmbnamadokter.addItem("-- Pilih Nama Dokter --"); // Tambahkan placeholder

        String sql = "SELECT nama_dokter FROM db_dokter ORDER BY nama_dokter ASC";
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            String namaDokter = rs.getString("nama_dokter");
            cmbnamadokter.addItem(namaDokter);
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal memuat nama dokter: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}

    private void TampilData(String cari) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("No.");
        model.addColumn("Tanggal");
        model.addColumn("Profesi");
        model.addColumn("Nama Dokter");
        model.addColumn("Nama Karyawan");
        model.addColumn("Presensi");
        model.addColumn("Keterangan");

        model.setRowCount(0); // Bersihkan isi tabel
        int no = 1;

        String sql;
        if (cari == null || cari.trim().isEmpty()) {
            sql = "SELECT * FROM db_presensi ORDER BY tanggal ASC";
        } else {
            sql = "SELECT * FROM db_presensi "
                + "WHERE nama_dokter LIKE '%" + cari + "%' "
                + "OR nama_karyawan LIKE '%" + cari + "%'"
                + "OR profesi LIKE '%" + cari + "%'"
                + "ORDER BY tanggal ASC";
        }

        try {
             st = cn.createStatement();
             rs = st.executeQuery(sql);

            while (rs.next()) {
                Object[] data = new Object[] {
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
    }
    }
    
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bgdokterataukaryawan = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        presensiutama = new javax.swing.JLabel();
        tanggal = new javax.swing.JLabel();
        dokterataukaryawan = new javax.swing.JLabel();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        rbDokter = new javax.swing.JRadioButton();
        rbKaryawan = new javax.swing.JRadioButton();
        namadokter = new javax.swing.JLabel();
        cmbnamadokter = new javax.swing.JComboBox<>();
        namakaryawan = new javax.swing.JLabel();
        cmbnamakaryawan = new javax.swing.JComboBox<>();
        presensi = new javax.swing.JLabel();
        cmbpresensi = new javax.swing.JComboBox<>();
        keterangan = new javax.swing.JLabel();
        tf_keterangan = new javax.swing.JTextField();
        search = new javax.swing.JLabel();
        tf_search = new javax.swing.JTextField();
        SaveBtn = new swing.Button();
        UpdateBtn = new swing.Button();
        DeleteBtn = new swing.Button();
        PrintBtn = new swing.Button();
        ResetBtn = new swing.Button();
        jScrollPane2 = new javax.swing.JScrollPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableKehadiran = new javax.swing.JTable();

        setLayout(new java.awt.CardLayout());

        jPanel1.setPreferredSize(new java.awt.Dimension(1135, 900));

        presensiutama.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 24)); // NOI18N
        presensiutama.setText("Presensi");
        presensiutama.setPreferredSize(new java.awt.Dimension(220, 30));

        tanggal.setBackground(new java.awt.Color(0, 0, 0));
        tanggal.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        tanggal.setText("Tanggal");
        tanggal.setPreferredSize(new java.awt.Dimension(100, 27));

        dokterataukaryawan.setBackground(new java.awt.Color(0, 0, 0));
        dokterataukaryawan.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        dokterataukaryawan.setText("Dokter atau Karyawan?");
        dokterataukaryawan.setPreferredSize(new java.awt.Dimension(190, 27));

        jDateChooser1.setPreferredSize(new java.awt.Dimension(171, 30));

        bgdokterataukaryawan.add(rbDokter);
        rbDokter.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        rbDokter.setText("Dokter");
        rbDokter.setPreferredSize(new java.awt.Dimension(80, 30));
        rbDokter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbDokterActionPerformed(evt);
            }
        });

        bgdokterataukaryawan.add(rbKaryawan);
        rbKaryawan.setFont(new java.awt.Font("Times New Roman", 0, 16)); // NOI18N
        rbKaryawan.setText("Karyawan");
        rbKaryawan.setPreferredSize(new java.awt.Dimension(90, 30));
        rbKaryawan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbKaryawanActionPerformed(evt);
            }
        });

        namadokter.setBackground(new java.awt.Color(0, 0, 0));
        namadokter.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        namadokter.setText("Nama Dokter");
        namadokter.setPreferredSize(new java.awt.Dimension(135, 27));

        cmbnamadokter.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        cmbnamadokter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Pilih Nama Dokter --" }));
        cmbnamadokter.setPreferredSize(new java.awt.Dimension(240, 30));
        cmbnamadokter.setRequestFocusEnabled(false);
        cmbnamadokter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbnamadokterActionPerformed(evt);
            }
        });

        namakaryawan.setBackground(new java.awt.Color(0, 0, 0));
        namakaryawan.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        namakaryawan.setText("Nama Karyawan");
        namakaryawan.setPreferredSize(new java.awt.Dimension(135, 27));

        cmbnamakaryawan.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        cmbnamakaryawan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Pilih Nama Karyawan --" }));
        cmbnamakaryawan.setPreferredSize(new java.awt.Dimension(240, 30));
        cmbnamakaryawan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbnamakaryawanActionPerformed(evt);
            }
        });

        presensi.setBackground(new java.awt.Color(0, 0, 0));
        presensi.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        presensi.setText("Presensi");
        presensi.setPreferredSize(new java.awt.Dimension(100, 27));

        cmbpresensi.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        cmbpresensi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pilih", "Hadir", "Tidak Hadir", "Izin" }));
        cmbpresensi.setPreferredSize(new java.awt.Dimension(171, 30));
        cmbpresensi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbpresensiActionPerformed(evt);
            }
        });

        keterangan.setBackground(new java.awt.Color(0, 0, 0));
        keterangan.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        keterangan.setText("Keterangan");
        keterangan.setPreferredSize(new java.awt.Dimension(100, 27));

        tf_keterangan.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_keterangan.setPreferredSize(new java.awt.Dimension(171, 30));
        tf_keterangan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_keteranganActionPerformed(evt);
            }
        });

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

        PrintBtn.setBackground(new java.awt.Color(0, 102, 102));
        PrintBtn.setForeground(new java.awt.Color(255, 255, 255));
        PrintBtn.setText("CETAK");
        PrintBtn.setFont(new java.awt.Font("TradeGothic", 0, 24)); // NOI18N
        PrintBtn.setPreferredSize(new java.awt.Dimension(150, 40));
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

        jScrollPane2.setPreferredSize(new java.awt.Dimension(452, 402));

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
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableKehadiran.setPreferredSize(new java.awt.Dimension(900, 500));
        jTableKehadiran.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableKehadiranMouseClicked(evt);
            }
        });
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
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(presensiutama, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(namadokter, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(50, 50, 50)
                                        .addComponent(cmbnamadokter, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(dokterataukaryawan, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(rbDokter, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(rbKaryawan, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(namakaryawan, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(50, 50, 50)
                                        .addComponent(cmbnamakaryawan, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(50, 50, 50)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(presensi, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(keterangan, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(20, 20, 20)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(cmbpresensi, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(tf_keterangan, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                        .addComponent(tanggal, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(20, 20, 20)
                                        .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 965, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(SaveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(35, 35, 35)
                                .addComponent(UpdateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(35, 35, 35)
                                .addComponent(DeleteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(35, 35, 35)
                                .addComponent(ResetBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(35, 35, 35)
                                .addComponent(PrintBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(355, 355, 355)
                        .addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(tf_search, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(150, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(presensiutama, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(rbDokter, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(rbKaryawan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dokterataukaryawan, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(namadokter, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbnamadokter, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(50, 50, 50)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(namakaryawan, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbnamakaryawan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(40, 40, 40)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tf_search, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(tanggal, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cmbpresensi, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(presensi, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tf_keterangan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(keterangan, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SaveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(UpdateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(DeleteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ResetBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PrintBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(50, 50, 50)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 290, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        add(jPanel1, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void SaveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SaveBtnActionPerformed
    try {
        st = cn.createStatement();

        // Ambil presensi terlebih dahulu
        String presensi = (cmbpresensi.getSelectedItem() != null) ? cmbpresensi.getSelectedItem().toString() : "";

        // Set otomatis keterangan jika "Hadir" atau "Tidak Hadir"
        if (presensi.equalsIgnoreCase("Hadir") || presensi.equalsIgnoreCase("Tidak Hadir")) {
            tf_keterangan.setText("-");
        }

       // Validasi tanggal
        if (jDateChooser1.getDate() == null) {
            JOptionPane.showMessageDialog(null, "Tanggal harus diisi", "Validasi Data", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Validasi profesi
        if (!rbDokter.isSelected() && !rbKaryawan.isSelected()) {
            JOptionPane.showMessageDialog(null, "Pilih salah satu profesi", "Validasi Data", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Validasi nama dokter
        if (rbDokter.isSelected() && cmbnamadokter.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(null, "Pilih nama dokter yang valid", "Validasi Data", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Validasi nama karyawan
        if (rbKaryawan.isSelected() && cmbnamakaryawan.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(null, "Pilih nama karyawan yang valid", "Validasi Data", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Validasi presensi
        if (cmbpresensi.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(null, "Pilih jenis presensi", "Validasi Data", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Validasi keterangan
        if (tf_keterangan.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Keterangan tidak boleh kosong", "Validasi Data", JOptionPane.INFORMATION_MESSAGE);
            return;
        }


        // Ambil data lengkap
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String tanggal = sdf.format(jDateChooser1.getDate());
        String profesi = rbDokter.isSelected() ? "Dokter" : "Karyawan";
        String nama_dokter = rbDokter.isSelected() ? cmbnamadokter.getSelectedItem().toString() : "";
        String nama_karyawan = rbKaryawan.isSelected() ? cmbnamakaryawan.getSelectedItem().toString() : "";
        String keterangan = tf_keterangan.getText();

        String sql = "INSERT INTO db_presensi (tanggal, profesi, nama_dokter, nama_karyawan, presensi, keterangan) VALUES ('" +
                     tanggal + "', '" + profesi + "', '" + nama_dokter + "', '" + nama_karyawan + "', '" + presensi + "', '" + keterangan + "')";

        st.executeUpdate(sql);
        JOptionPane.showMessageDialog(null, "Data berhasil disimpan");
        TampilData(null);
        Bersih();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_SaveBtnActionPerformed

    private void UpdateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdateBtnActionPerformed
    try {
        int row = jTableKehadiran.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(null, "Pilih data yang akan diupdate");
            return;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        // Ambil data lama (untuk kondisi WHERE)
        String oldTanggal = jTableKehadiran.getValueAt(row, 1).toString();
        String oldProfesi = jTableKehadiran.getValueAt(row, 2).toString();
        String oldNamaDokter = jTableKehadiran.getValueAt(row, 3).toString();
        String oldNamaKaryawan = jTableKehadiran.getValueAt(row, 4).toString();

        // Ambil data baru dari form (untuk SET)
        String newTanggal = sdf.format(jDateChooser1.getDate());
        String newProfesi = rbDokter.isSelected() ? "Dokter" : "Karyawan";
        String newNamaDokter = rbDokter.isSelected() ? cmbnamadokter.getSelectedItem().toString() : "";
        String newNamaKaryawan = rbKaryawan.isSelected() ? cmbnamakaryawan.getSelectedItem().toString() : "";
        String newPresensi = cmbpresensi.getSelectedItem().toString();
        String newKeterangan = tf_keterangan.getText();

        st = cn.createStatement();

        String sql = "UPDATE db_presensi SET " +
                     "tanggal = '" + newTanggal + "', " +
                     "profesi = '" + newProfesi + "', " +
                     "nama_dokter = '" + newNamaDokter + "', " +
                     "nama_karyawan = '" + newNamaKaryawan + "', " +
                     "presensi = '" + newPresensi + "', " +
                     "keterangan = '" + newKeterangan + "' " +
                     "WHERE tanggal = '" + oldTanggal + "' " +
                     "AND profesi = '" + oldProfesi + "' " +
                     "AND nama_dokter = '" + oldNamaDokter + "' " +
                     "AND nama_karyawan = '" + oldNamaKaryawan + "'";

        st.executeUpdate(sql);

        JOptionPane.showMessageDialog(null, "Data berhasil diperbarui");
        TampilData(null);
        Bersih();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_UpdateBtnActionPerformed

    private void DeleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteBtnActionPerformed
    try {
        int row = jTableKehadiran.getSelectedRow();
        if (row < 0) {  // ubah cek row, karena indeks -1 jika tidak ada baris yang dipilih
            JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus!");
            return;
        }

        // Ambil data dari kolom sesuai model TampilData
        Object tanggalObj = jTableKehadiran.getValueAt(row, 1);      // Tanggal
        Object profesiObj = jTableKehadiran.getValueAt(row, 2);      // Profesi
        Object namaDokterObj = jTableKehadiran.getValueAt(row, 3);   // Nama Dokter
        Object namaKaryawanObj = jTableKehadiran.getValueAt(row, 4); // Nama Karyawan

        String tanggal = tanggalObj != null ? tanggalObj.toString() : "";
        String profesi = profesiObj != null ? profesiObj.toString() : "";
        String namaDokter = namaDokterObj != null ? namaDokterObj.toString() : "";
        String namaKaryawan = namaKaryawanObj != null ? namaKaryawanObj.toString() : "";

        int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin menghapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            st = cn.createStatement();

            // Query hapus berdasarkan kombinasi kolom yang unik
            String sql = "DELETE FROM db_presensi WHERE tanggal = '" + tanggal + "' "
                       + "AND profesi = '" + profesi + "' "
                       + "AND nama_dokter = '" + namaDokter + "' "
                       + "AND nama_karyawan = '" + namaKaryawan + "'";
            st.executeUpdate(sql);

            JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
            TampilData(null);
            Bersih();
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal menghapus data! \n" + e.getMessage());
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

    private void tf_keteranganActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_keteranganActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_keteranganActionPerformed

    private void jTableKehadiranMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableKehadiranMouseClicked
     int row = jTableKehadiran.getSelectedRow();

    if (row < 0) return; // Hindari error jika tidak ada baris yang dipilih

    // Ambil data dari kolom sesuai urutan tabel
    java.util.Date tanggal = (java.util.Date) jTableKehadiran.getValueAt(row, 1);
    String profesi = jTableKehadiran.getValueAt(row, 2).toString();
    String namaDokter = jTableKehadiran.getValueAt(row, 3).toString();
    String namaKaryawan = jTableKehadiran.getValueAt(row, 4).toString();
    String presensi = jTableKehadiran.getValueAt(row, 5).toString();
    String keterangan = jTableKehadiran.getValueAt(row, 6).toString();

    // Tampilkan ke komponen GUI
    jDateChooser1.setDate(tanggal);
    cmbpresensi.setSelectedItem(presensi);
    tf_keterangan.setText(keterangan);

    // Atur radio button dan combo box berdasarkan profesi
    if ("Dokter".equalsIgnoreCase(profesi)) {
        rbDokter.setSelected(true);
        rbKaryawan.setSelected(false);
        cmbnamadokter.setSelectedItem(namaDokter);
        cmbnamakaryawan.setSelectedIndex(0); // reset
    } else if ("Karyawan".equalsIgnoreCase(profesi)) {
        rbKaryawan.setSelected(true);
        rbDokter.setSelected(false);
        cmbnamakaryawan.setSelectedItem(namaKaryawan);
        cmbnamadokter.setSelectedIndex(0); // reset
    } else {
        // Jika profesi tidak dikenali
        rbDokter.setSelected(false);
        rbKaryawan.setSelected(false);
        cmbnamadokter.setSelectedIndex(0);
        cmbnamakaryawan.setSelectedIndex(0);
    }
    }//GEN-LAST:event_jTableKehadiranMouseClicked

    private void cmbnamakaryawanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbnamakaryawanActionPerformed
       
    }//GEN-LAST:event_cmbnamakaryawanActionPerformed
    
    private void cmbnamadokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbnamadokterActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbnamadokterActionPerformed

    private void cmbpresensiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbpresensiActionPerformed
    String selectedPresensi = cmbpresensi.getSelectedItem().toString();
    
    if ("Izin".equalsIgnoreCase(selectedPresensi)) {
        keterangan.setVisible(true);
        tf_keterangan.setVisible(true);
    } else {
        keterangan.setVisible(false);
        tf_keterangan.setVisible(false);
        tf_keterangan.setText(""); // reset jika tidak diperlukan
    }
    }//GEN-LAST:event_cmbpresensiActionPerformed

    private void rbDokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbDokterActionPerformed
    namadokter.setVisible(true);
    cmbnamadokter.setVisible(true);
    namakaryawan.setVisible(false);
    cmbnamakaryawan.setVisible(false);
    }//GEN-LAST:event_rbDokterActionPerformed

    private void rbKaryawanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbKaryawanActionPerformed
    namakaryawan.setVisible(true);
    cmbnamakaryawan.setVisible(true);
    namadokter.setVisible(false);
    cmbnamadokter.setVisible(false);
    }//GEN-LAST:event_rbKaryawanActionPerformed

    private void tf_searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_searchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_searchActionPerformed

    private void tf_searchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tf_searchKeyReleased
    TampilData(tf_search.getText().trim() );
    }//GEN-LAST:event_tf_searchKeyReleased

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
            String reportPath ="src/loginandsignup/LaporanPresensi.jasper";
            HashMap<String, Object> hash = new HashMap<>();

            hash.put("pnamadokter", search);
            hash.put("pnamakaryawan", search);
            hash.put("pprofesi", search);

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


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private swing.Button DeleteBtn;
    private swing.Button PrintBtn;
    private swing.Button ResetBtn;
    private swing.Button SaveBtn;
    private swing.Button UpdateBtn;
    private javax.swing.ButtonGroup bgdokterataukaryawan;
    private javax.swing.JComboBox<String> cmbnamadokter;
    private javax.swing.JComboBox<String> cmbnamakaryawan;
    private javax.swing.JComboBox<String> cmbpresensi;
    private javax.swing.JLabel dokterataukaryawan;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTableKehadiran;
    private javax.swing.JLabel keterangan;
    private javax.swing.JLabel namadokter;
    private javax.swing.JLabel namakaryawan;
    private javax.swing.JLabel presensi;
    private javax.swing.JLabel presensiutama;
    private javax.swing.JRadioButton rbDokter;
    private javax.swing.JRadioButton rbKaryawan;
    private javax.swing.JLabel search;
    private javax.swing.JLabel tanggal;
    private javax.swing.JTextField tf_keterangan;
    private javax.swing.JTextField tf_search;
    // End of variables declaration//GEN-END:variables
}