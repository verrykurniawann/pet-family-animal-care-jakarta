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
import net.sf.jasperreports.view.JasperViewer;


/**
 *
 * @author najwan
 */


public class MenuDataKaryawan extends javax.swing.JPanel {

    public Statement st;
    public ResultSet rs;
    Connection cn = Config.koneksi.bukakoneksi();
    
    /**
     * Creates new form MenuDataPemilik
     */
    public MenuDataKaryawan() {
        initComponents();
        TampilData(null);
    }
    
    private void Bersih()  {
    tf_idkaryawan.setText("");
    tf_namakaryawan.setText("");
    tf_jabatan.setText("");
    tf_notelp.setText("");
    tf_email.setText("");
    tf_status.setText("");
    tf_alamat.setText("");
    tf_search.setText("");
    
    SaveBtn.setText("SIMPAN");
    tf_idkaryawan.setEditable(true);
    }
    
    private void TampilData(String cari) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("No");
        model.addColumn("ID Karyawan");
        model.addColumn("Nama Karyawan");
        model.addColumn("Jabatan");
        model.addColumn("No Telepon");
        model.addColumn("Email");
        model.addColumn("Status");
        model.addColumn("Alamat");

        model.setRowCount(0); // Bersihkan isi tabel
        int no = 1;

        String sql;
        if (cari == null || cari.trim().isEmpty()) {
            sql = "SELECT * FROM db_karyawan";
        } else {
            sql = "SELECT * FROM db_karyawan "
                + "WHERE id_karyawan LIKE '%" + cari + "%' "
                + "OR nama_karyawan LIKE '%" + cari + "%'"
                + "OR jabatan LIKE '%" + cari + "%'";
        }

        try {
             st = cn.createStatement();
             rs = st.executeQuery(sql);

            while (rs.next()) {
                Object[] data = new Object[] {
                    no++,
                    rs.getString("id_karyawan"),
                    rs.getString("nama_karyawan"),
                    rs.getString("jabatan"),
                    rs.getString("no_telepon"),
                    rs.getString("email"),
                    rs.getString("status"),
                    rs.getString("alamat")
                };
                model.addRow(data);
            }


        jTableDataKaryawan.setModel(model);
    } catch (Exception e) {
        e.printStackTrace(); // tampilkan error agar mudah debug
    }
}
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        karyawan = new javax.swing.JLabel();
        tf_idkaryawan = new javax.swing.JTextField();
        tf_namakaryawan = new javax.swing.JTextField();
        tf_jabatan = new javax.swing.JTextField();
        tf_alamat = new javax.swing.JTextField();
        tf_notelp = new javax.swing.JTextField();
        tf_email = new javax.swing.JTextField();
        tf_status = new javax.swing.JTextField();
        tf_search = new javax.swing.JTextField();
        idkaryawan = new javax.swing.JLabel();
        namakaryawan = new javax.swing.JLabel();
        jabatan = new javax.swing.JLabel();
        alamat = new javax.swing.JLabel();
        no_telp = new javax.swing.JLabel();
        email = new javax.swing.JLabel();
        status = new javax.swing.JLabel();
        search = new javax.swing.JLabel();
        SaveBtn = new swing.Button();
        UpdateBtn = new swing.Button();
        DeleteBtn = new swing.Button();
        ResetBtn = new swing.Button();
        PrintBtn = new swing.Button();
        jScrollPane2 = new javax.swing.JScrollPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableDataKaryawan = new javax.swing.JTable();

        setPreferredSize(new java.awt.Dimension(1000, 900));
        setLayout(new java.awt.CardLayout());

        jPanel1.setPreferredSize(new java.awt.Dimension(1135, 900));

        karyawan.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 24)); // NOI18N
        karyawan.setText("Karyawan");
        karyawan.setPreferredSize(new java.awt.Dimension(200, 30));

        tf_idkaryawan.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_idkaryawan.setPreferredSize(new java.awt.Dimension(200, 30));
        tf_idkaryawan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_idkaryawanActionPerformed(evt);
            }
        });

        tf_namakaryawan.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_namakaryawan.setPreferredSize(new java.awt.Dimension(200, 30));
        tf_namakaryawan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_namakaryawanActionPerformed(evt);
            }
        });

        tf_jabatan.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_jabatan.setPreferredSize(new java.awt.Dimension(200, 30));
        tf_jabatan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_jabatanActionPerformed(evt);
            }
        });

        tf_alamat.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_alamat.setPreferredSize(new java.awt.Dimension(200, 30));
        tf_alamat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_alamatActionPerformed(evt);
            }
        });

        tf_notelp.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_notelp.setPreferredSize(new java.awt.Dimension(200, 30));
        tf_notelp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_notelpActionPerformed(evt);
            }
        });

        tf_email.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_email.setPreferredSize(new java.awt.Dimension(200, 30));
        tf_email.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_emailActionPerformed(evt);
            }
        });

        tf_status.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_status.setPreferredSize(new java.awt.Dimension(200, 30));
        tf_status.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_statusActionPerformed(evt);
            }
        });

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

        idkaryawan.setBackground(new java.awt.Color(0, 0, 0));
        idkaryawan.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        idkaryawan.setText("ID Karyawan");
        idkaryawan.setPreferredSize(new java.awt.Dimension(110, 27));

        namakaryawan.setBackground(new java.awt.Color(0, 0, 0));
        namakaryawan.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        namakaryawan.setText("Nama Karyawan");
        namakaryawan.setPreferredSize(new java.awt.Dimension(110, 27));

        jabatan.setBackground(new java.awt.Color(0, 0, 0));
        jabatan.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        jabatan.setText("Jabatan");
        jabatan.setPreferredSize(new java.awt.Dimension(110, 27));

        alamat.setBackground(new java.awt.Color(0, 0, 0));
        alamat.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        alamat.setText("Alamat");
        alamat.setPreferredSize(new java.awt.Dimension(110, 27));

        no_telp.setBackground(new java.awt.Color(0, 0, 0));
        no_telp.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        no_telp.setText("No. Telepon");
        no_telp.setPreferredSize(new java.awt.Dimension(120, 27));

        email.setBackground(new java.awt.Color(0, 0, 0));
        email.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        email.setText("Email");
        email.setPreferredSize(new java.awt.Dimension(120, 27));

        status.setBackground(new java.awt.Color(0, 0, 0));
        status.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        status.setText("Status");
        status.setPreferredSize(new java.awt.Dimension(120, 27));

        search.setBackground(new java.awt.Color(0, 0, 0));
        search.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        search.setText("Cari");
        search.setPreferredSize(new java.awt.Dimension(60, 30));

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

        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
        jScrollPane2.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        jTableDataKaryawan.setModel(new javax.swing.table.DefaultTableModel(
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
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID Karyawan ", "Nama Karyawan", "Jabatan", "No Telepon", "Email", "Status", "Alamat"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableDataKaryawan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableDataKaryawanMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTableDataKaryawan);
        if (jTableDataKaryawan.getColumnModel().getColumnCount() > 0) {
            jTableDataKaryawan.getColumnModel().getColumn(0).setResizable(false);
            jTableDataKaryawan.getColumnModel().getColumn(1).setResizable(false);
            jTableDataKaryawan.getColumnModel().getColumn(2).setResizable(false);
            jTableDataKaryawan.getColumnModel().getColumn(3).setResizable(false);
            jTableDataKaryawan.getColumnModel().getColumn(4).setResizable(false);
            jTableDataKaryawan.getColumnModel().getColumn(5).setResizable(false);
            jTableDataKaryawan.getColumnModel().getColumn(6).setResizable(false);
        }

        jScrollPane2.setViewportView(jScrollPane1);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(355, 355, 355)
                .addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(tf_search, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(karyawan, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(idkaryawan, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addGap(160, 160, 160)
                                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(tf_namakaryawan, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(tf_idkaryawan, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jabatan, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(alamat, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(50, 50, 50)
                                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(tf_jabatan, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(tf_alamat, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                        .addGap(50, 50, 50)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(no_telp, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(email, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(status, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(50, 50, 50)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(tf_notelp, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(tf_email, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(tf_status, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                                    .addComponent(namakaryawan, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(130, 130, 130))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(karyawan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tf_idkaryawan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_notelp, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(no_telp, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(idkaryawan, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tf_namakaryawan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_email, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(namakaryawan, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(email, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(tf_status, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(status, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tf_jabatan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jabatan, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tf_alamat, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(alamat, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tf_search, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(ResetBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(PrintBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(SaveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(UpdateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(DeleteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(50, 50, 50)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(224, Short.MAX_VALUE))
        );

        add(jPanel1, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void jTableDataKaryawanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableDataKaryawanMouseClicked
        tf_idkaryawan.setText(jTableDataKaryawan.getValueAt(jTableDataKaryawan.getSelectedRow(), 1).toString());
        tf_namakaryawan.setText(jTableDataKaryawan.getValueAt(jTableDataKaryawan.getSelectedRow(), 2).toString());
        tf_jabatan.setText(jTableDataKaryawan.getValueAt(jTableDataKaryawan.getSelectedRow(), 3).toString());
        tf_notelp.setText(jTableDataKaryawan.getValueAt(jTableDataKaryawan.getSelectedRow(), 4).toString());
        tf_email.setText(jTableDataKaryawan.getValueAt(jTableDataKaryawan.getSelectedRow(), 5).toString());
        tf_status.setText(jTableDataKaryawan.getValueAt(jTableDataKaryawan.getSelectedRow(), 6).toString());
        tf_alamat.setText(jTableDataKaryawan.getValueAt(jTableDataKaryawan.getSelectedRow(), 7).toString());
    }//GEN-LAST:event_jTableDataKaryawanMouseClicked

    private void tf_namakaryawanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_namakaryawanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_namakaryawanActionPerformed

    private void tf_notelpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_notelpActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_notelpActionPerformed

    private void tf_emailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_emailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_emailActionPerformed

    private void SaveBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SaveBtnMouseEntered
        SaveBtn.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_SaveBtnMouseEntered

    private void SaveBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SaveBtnMouseExited
        SaveBtn.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_SaveBtnMouseExited

    private void SaveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SaveBtnActionPerformed
        try {
            st = cn.createStatement();
            if (tf_idkaryawan.getText().equals("") || tf_namakaryawan.getText().equals("")||
                tf_jabatan.getText().equals("")|| tf_notelp.getText().equals("") ||
                tf_email.getText().equals("")|| tf_status.getText().equals("")|| 
                tf_alamat.getText().equals("")){
                JOptionPane.showMessageDialog(null, "Data Tidak Boleh Kosong","Validasi Data",JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            if ("SIMPAN".equals(SaveBtn.getText())) {
                String cek = "SELECT * FROM db_karyawan WHERE nama_karyawan ='"+ tf_namakaryawan.getText()+"'";
                rs = st.executeQuery(cek);
                if(rs.next()) {
                    JOptionPane.showMessageDialog(null, "Maaf data Anda sudah ada");
                }else{
                    String sql ="INSERT INTO db_karyawan VALUES ('"+ tf_idkaryawan.getText()+
                    "','"+tf_namakaryawan.getText()+
                    "','"+tf_jabatan.getText()+
                    "','"+tf_notelp.getText()+
                    "','"+tf_email.getText()+
                    "','"+tf_status.getText()+
                    "','"+tf_alamat.getText()+"')";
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

    private void UpdateBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_UpdateBtnMouseEntered
        UpdateBtn.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_UpdateBtnMouseEntered

    private void UpdateBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_UpdateBtnMouseExited
        UpdateBtn.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_UpdateBtnMouseExited

    private void UpdateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdateBtnActionPerformed
        String Update = "UPDATE db_karyawan SET nama_karyawan = '"+tf_namakaryawan.getText() +
        "', jabatan = '"+ tf_jabatan.getText() +
        "', no_telepon = '"+tf_notelp.getText() +
        "', email = '"+tf_email.getText() +
        "', status = '"+tf_status.getText() +
        "', alamat = '"+tf_alamat.getText() +
        "' WHERE id_karyawan = '" + tf_idkaryawan.getText() + "'";

        try {
            st.executeUpdate(Update);
        } catch (SQLException ex) {
            Logger.getLogger(MenuDataKaryawan.class.getName()).log(Level.SEVERE, null, ex);
        }
        JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        Bersih();
        TampilData(null);
    }//GEN-LAST:event_UpdateBtnActionPerformed

    private void DeleteBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DeleteBtnMouseEntered
    DeleteBtn.setBackground(new Color(246,193,204));
    }//GEN-LAST:event_DeleteBtnMouseEntered

    private void DeleteBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DeleteBtnMouseExited
    DeleteBtn.setBackground(new Color(220,20,60));
    }//GEN-LAST:event_DeleteBtnMouseExited

    private void DeleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteBtnActionPerformed
        if (tf_idkaryawan.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Silahkan pilih data yang akan dihapus");
        }else{
            int jawab = JOptionPane.showConfirmDialog(null, "Data ini akan dihapus, Yakin?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (jawab == 0) {
                try {
                    st = cn.createStatement();
                    String sql="DELETE FROM db_karyawan WHERE id_karyawan ='"+ tf_idkaryawan.getText()+"'";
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

    private void tf_idkaryawanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_idkaryawanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_idkaryawanActionPerformed

    private void ResetBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ResetBtnMouseEntered
    ResetBtn.setBackground(new Color(180,204,225    ));
    }//GEN-LAST:event_ResetBtnMouseEntered

    private void ResetBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ResetBtnMouseExited
    ResetBtn.setBackground(new Color(70,130,180));
    }//GEN-LAST:event_ResetBtnMouseExited

    private void ResetBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ResetBtnActionPerformed
        Bersih();
    }//GEN-LAST:event_ResetBtnActionPerformed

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
            String reportPath ="src/loginandsignup/KartuKaryawan.jasper";
            HashMap<String, Object> hash = new HashMap<>();

            hash.put("pidkaryawan", search);
            hash.put("pnamakaryawan", search);
            
            JasperPrint jasperPrint = JasperFillManager.fillReport(reportPath, hash, cn);
            JasperViewer viewer = new JasperViewer(jasperPrint, false);
            viewer.setExtendedState(JasperViewer.MAXIMIZED_BOTH);
            viewer.setVisible(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_PrintBtnActionPerformed

    private void tf_jabatanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_jabatanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_jabatanActionPerformed

    private void tf_searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_searchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_searchActionPerformed

    private void tf_searchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tf_searchKeyReleased
    TampilData(tf_search.getText().trim() );
    }//GEN-LAST:event_tf_searchKeyReleased

    private void tf_alamatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_alamatActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_alamatActionPerformed

    private void tf_statusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_statusActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_statusActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private swing.Button DeleteBtn;
    private swing.Button PrintBtn;
    private swing.Button ResetBtn;
    private swing.Button SaveBtn;
    private swing.Button UpdateBtn;
    private javax.swing.JLabel alamat;
    private javax.swing.JLabel email;
    private javax.swing.JLabel idkaryawan;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTableDataKaryawan;
    private javax.swing.JLabel jabatan;
    private javax.swing.JLabel karyawan;
    private javax.swing.JLabel namakaryawan;
    private javax.swing.JLabel no_telp;
    private javax.swing.JLabel search;
    private javax.swing.JLabel status;
    private javax.swing.JTextField tf_alamat;
    private javax.swing.JTextField tf_email;
    private javax.swing.JTextField tf_idkaryawan;
    private javax.swing.JTextField tf_jabatan;
    private javax.swing.JTextField tf_namakaryawan;
    private javax.swing.JTextField tf_notelp;
    private javax.swing.JTextField tf_search;
    private javax.swing.JTextField tf_status;
    // End of variables declaration//GEN-END:variables
}
