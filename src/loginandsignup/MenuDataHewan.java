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
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperPrintManager;
import net.sf.jasperreports.view.JasperViewer;

/**
 *
 * @author najwan
 */


public class MenuDataHewan extends javax.swing.JPanel {
    
    public Statement st;
    public ResultSet rs;
    Connection cn = Config.koneksi.bukakoneksi();
    
            
         
    /**
     * Creates new form MenuDataHewan
     */
    public MenuDataHewan() {
        initComponents();
        TampilData(null);
        ComboBox();
    }
    
     

    
    private void Bersih()  {
    tf_idhewan.setText("");
    tf_namahewan.setText("");
    tf_jenishewan.setText("");
    cmbidpemilik.setSelectedItem("ID Pemilik");
    tf_ras.setText("");
    tf_usia.setText("");
    cmbjeniskelamin.setSelectedItem("Pilih");
    tf_search.setText("");
    
    SaveBtn.setText("SIMPAN");
    tf_idhewan.setEditable(true);
    }
    
    public void ComboBox() {
        try {
            String queryPemilik = "SELECT * FROM db_pemilik";
            ResultSet rs = st.executeQuery(queryPemilik);
            
            while (rs.next())  {
                String a = rs.getString("id_pemilik");
                cmbidpemilik.addItem(a);
            }
                    
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal load data pemilik: " + e.getMessage());

        }
    }
    
    private void TampilData(String cari) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("No");
        model.addColumn("ID Hewan");
        model.addColumn("Nama Hewan");
        model.addColumn("Jenis Hewan");
        model.addColumn("Id Pemilik");
        model.addColumn("Ras");
        model.addColumn("Usia");
        model.addColumn("Jenis Kelamin");

        model.setRowCount(0); // Bersihkan isi tabel
        int no = 1;

        String sql;
        if (cari == null || cari.trim().isEmpty()) {
            sql = "SELECT * FROM data_hewan_peliharaan ";
        } else {
            sql = "SELECT * FROM data_hewan_peliharaan "
                + "WHERE id_hewan LIKE '%" + cari + "%' "
                + "OR nama_hewan LIKE '%" + cari + "%' "
                + "OR jenis_hewan LIKE '%" + cari + "%' "
                + "OR jenis_kelamin LIKE '%" + cari + "%' "
                + "OR id_pemilik LIKE '%" + cari + "%' ";
        }

        try {
             st = cn.createStatement();
             rs = st.executeQuery(sql);

            while (rs.next()) {
                Object[] data = new Object[] {
                    no++,
                        rs.getString("id_hewan"),
                        rs.getString("nama_hewan"),
                        rs.getString("jenis_hewan"),
                        rs.getString("id_pemilik"),
                        rs.getString("ras"),
                        rs.getString("usia"),
                        rs.getString("jenis_kelamin")
                };
                model.addRow(data);
            }


            jTableDataHewan.setModel(model);
        } catch (Exception e) {
            e.printStackTrace(); // tampilkan error agar mudah debug
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        hewanpeliharaan = new javax.swing.JLabel();
        idhewan = new javax.swing.JLabel();
        namahewan = new javax.swing.JLabel();
        jenishewan = new javax.swing.JLabel();
        id_pemilik = new javax.swing.JLabel();
        ras = new javax.swing.JLabel();
        usia = new javax.swing.JLabel();
        jeniskelamin = new javax.swing.JLabel();
        search = new javax.swing.JLabel();
        tf_idhewan = new javax.swing.JTextField();
        tf_namahewan = new javax.swing.JTextField();
        tf_jenishewan = new javax.swing.JTextField();
        cmbidpemilik = new javax.swing.JComboBox<>();
        tf_ras = new javax.swing.JTextField();
        tf_usia = new javax.swing.JTextField();
        cmbjeniskelamin = new javax.swing.JComboBox<>();
        tf_search = new javax.swing.JTextField();
        SaveBtn = new swing.Button();
        UpdateBtn = new swing.Button();
        DeleteBtn = new swing.Button();
        ResetBtn = new swing.Button();
        PrintBtn = new swing.Button();
        jScrollPane2 = new javax.swing.JScrollPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableDataHewan = new javax.swing.JTable();

        setPreferredSize(new java.awt.Dimension(1000, 900));
        setLayout(new java.awt.CardLayout());

        jPanel1.setPreferredSize(new java.awt.Dimension(1135, 900));

        hewanpeliharaan.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 24)); // NOI18N
        hewanpeliharaan.setText("Hewan Peliharaan");
        hewanpeliharaan.setPreferredSize(new java.awt.Dimension(270, 30));

        idhewan.setBackground(new java.awt.Color(0, 0, 0));
        idhewan.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        idhewan.setText("ID Hewan");
        idhewan.setPreferredSize(new java.awt.Dimension(110, 27));

        namahewan.setBackground(new java.awt.Color(0, 0, 0));
        namahewan.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        namahewan.setText("Nama Hewan");
        namahewan.setPreferredSize(new java.awt.Dimension(110, 27));

        jenishewan.setBackground(new java.awt.Color(0, 0, 0));
        jenishewan.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        jenishewan.setText("Jenis Hewan");
        jenishewan.setPreferredSize(new java.awt.Dimension(110, 27));

        id_pemilik.setBackground(new java.awt.Color(0, 0, 0));
        id_pemilik.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        id_pemilik.setText("ID Pemilik");
        id_pemilik.setPreferredSize(new java.awt.Dimension(110, 27));

        ras.setBackground(new java.awt.Color(0, 0, 0));
        ras.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        ras.setText("Ras");
        ras.setPreferredSize(new java.awt.Dimension(120, 27));

        usia.setBackground(new java.awt.Color(0, 0, 0));
        usia.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        usia.setText("Usia");
        usia.setPreferredSize(new java.awt.Dimension(120, 27));

        jeniskelamin.setBackground(new java.awt.Color(0, 0, 0));
        jeniskelamin.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        jeniskelamin.setText("Jenis Kelamin");
        jeniskelamin.setPreferredSize(new java.awt.Dimension(120, 27));

        search.setBackground(new java.awt.Color(0, 0, 0));
        search.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        search.setText("Cari");
        search.setPreferredSize(new java.awt.Dimension(60, 30));

        tf_idhewan.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_idhewan.setPreferredSize(new java.awt.Dimension(200, 30));
        tf_idhewan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_idhewanActionPerformed(evt);
            }
        });

        tf_namahewan.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_namahewan.setPreferredSize(new java.awt.Dimension(200, 30));
        tf_namahewan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_namahewanActionPerformed(evt);
            }
        });

        tf_jenishewan.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_jenishewan.setPreferredSize(new java.awt.Dimension(200, 30));
        tf_jenishewan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_jenishewanActionPerformed(evt);
            }
        });

        cmbidpemilik.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        cmbidpemilik.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ID Pemilik" }));
        cmbidpemilik.setPreferredSize(new java.awt.Dimension(200, 30));
        cmbidpemilik.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbidpemilikActionPerformed(evt);
            }
        });

        tf_ras.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_ras.setPreferredSize(new java.awt.Dimension(200, 30));
        tf_ras.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_rasActionPerformed(evt);
            }
        });

        tf_usia.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_usia.setPreferredSize(new java.awt.Dimension(200, 30));
        tf_usia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_usiaActionPerformed(evt);
            }
        });

        cmbjeniskelamin.setFont(new java.awt.Font("TradeGothic", 0, 16)); // NOI18N
        cmbjeniskelamin.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pilih", "Jantan", "Betina" }));
        cmbjeniskelamin.setPreferredSize(new java.awt.Dimension(200, 30));
        cmbjeniskelamin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbjeniskelaminActionPerformed(evt);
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
        UpdateBtn.setToolTipText("");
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

        jTableDataHewan.setModel(new javax.swing.table.DefaultTableModel(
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
                "ID Hewan", "Nama Hewan", "Jenis Hewan", "ID Pemilik", "Ras", "Usia", "Jenis Kelamin"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableDataHewan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableDataHewanMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTableDataHewan);
        if (jTableDataHewan.getColumnModel().getColumnCount() > 0) {
            jTableDataHewan.getColumnModel().getColumn(0).setResizable(false);
            jTableDataHewan.getColumnModel().getColumn(1).setResizable(false);
            jTableDataHewan.getColumnModel().getColumn(2).setResizable(false);
            jTableDataHewan.getColumnModel().getColumn(3).setResizable(false);
            jTableDataHewan.getColumnModel().getColumn(4).setResizable(false);
            jTableDataHewan.getColumnModel().getColumn(5).setResizable(false);
            jTableDataHewan.getColumnModel().getColumn(6).setResizable(false);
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
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(id_pemilik, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jenishewan, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(idhewan, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(namahewan, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(50, 50, 50)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(tf_idhewan, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(tf_namahewan, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(tf_jenishewan, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cmbidpemilik, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(50, 50, 50)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(usia, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(ras, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jeniskelamin, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(50, 50, 50)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(cmbjeniskelamin, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(tf_usia, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(tf_ras, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                                .addComponent(PrintBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(hewanpeliharaan, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(355, 355, 355)
                        .addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(tf_search, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(hewanpeliharaan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tf_idhewan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_ras, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ras, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(idhewan, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tf_namahewan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_usia, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(namahewan, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(usia, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tf_jenishewan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jeniskelamin, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jenishewan, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbjeniskelamin, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(id_pemilik, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbidpemilik, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_search, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SaveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(UpdateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(DeleteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ResetBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PrintBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(397, 397, 397))
        );

        add(jPanel1, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void tf_idhewanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_idhewanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_idhewanActionPerformed

    private void tf_namahewanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_namahewanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_namahewanActionPerformed

    private void tf_jenishewanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_jenishewanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_jenishewanActionPerformed

    private void tf_rasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_rasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_rasActionPerformed

    private void tf_usiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_usiaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_usiaActionPerformed

    private void SaveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SaveBtnActionPerformed
        try {
           st = cn.createStatement();
            if (tf_idhewan.getText().equals("") || tf_namahewan.getText().equals("")||
                tf_jenishewan.getText().equals("") || cmbidpemilik.getSelectedItem().equals("") ||
                tf_ras.getText().equals("") || tf_usia.getText().equals("") ||
                cmbjeniskelamin.getSelectedItem().equals("")){
                JOptionPane.showMessageDialog(null, "Data Tidak Boleh Kosong","Validasi Data",JOptionPane.INFORMATION_MESSAGE);
                return;
            } 
            if ("SIMPAN".equals(SaveBtn.getText())) {
                String cek = "SELECT * FROM data_hewan_peliharaan WHERE id_hewan ='"+ tf_idhewan.getText()+"'";
                rs = st.executeQuery(cek);
                if(rs.next()) {
                    JOptionPane.showMessageDialog(null, "Maaf data Anda sudah ada");
                }else{
                    String sql ="INSERT INTO data_hewan_peliharaan VALUES ('"+ tf_idhewan.getText()+
                    "','"+tf_namahewan.getText()+
                    "','"+tf_jenishewan.getText()+
                    "','"+cmbidpemilik.getSelectedItem()+
                    "','"+tf_ras.getText()+
                    "','"+tf_usia.getText()+
                    "','"+cmbjeniskelamin.getSelectedItem()+"')";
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
    String Update = "UPDATE data_hewan_peliharaan SET nama_hewan = '"+tf_namahewan.getText() +
                "', jenis_hewan = '"+ tf_jenishewan.getText() +
                "', id_pemilik = '"+cmbidpemilik.getSelectedItem()+        
                "', ras = '"+tf_ras.getText() +  
                "', usia = '"+tf_usia.getText() +     
                "', jenis_kelamin = '"+cmbjeniskelamin.getSelectedItem()+
                "' WHERE id_hewan = '" + tf_idhewan.getText() + "'";

        try {
            st.executeUpdate(Update);
        } catch (SQLException ex) {
            Logger.getLogger(MenuDataHewan.class.getName()).log(Level.SEVERE, null, ex);
        }
                JOptionPane.showMessageDialog(null, "Data berhasil diubah");
                Bersih();
                TampilData(null);
    }//GEN-LAST:event_UpdateBtnActionPerformed

    private void DeleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteBtnActionPerformed
    if (tf_idhewan.getText().equals("")){
        JOptionPane.showMessageDialog(null, "Silahkan pilih data yang akan dihapus");
    }else{
        int jawab = JOptionPane.showConfirmDialog(null, "Data ini akan dihapus, Yakin?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (jawab == 0) {
            try {
                st = cn.createStatement();
                String sql="DELETE FROM data_hewan_peliharaan WHERE id_hewan ='"+ tf_idhewan.getText()+"'"; 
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

    private void jTableDataHewanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableDataHewanMouseClicked
    tf_idhewan.setText(jTableDataHewan.getValueAt(jTableDataHewan.getSelectedRow(), 1).toString());
    tf_namahewan.setText(jTableDataHewan.getValueAt(jTableDataHewan.getSelectedRow(), 2).toString());
    tf_jenishewan.setText(jTableDataHewan.getValueAt(jTableDataHewan.getSelectedRow(), 3).toString());
    cmbidpemilik.setSelectedItem(jTableDataHewan.getValueAt(jTableDataHewan.getSelectedRow(), 4).toString());
    tf_ras.setText(jTableDataHewan.getValueAt(jTableDataHewan.getSelectedRow(), 5).toString());
    tf_usia.setText(jTableDataHewan.getValueAt(jTableDataHewan.getSelectedRow(), 6).toString());
    cmbjeniskelamin.setSelectedItem(jTableDataHewan.getValueAt(jTableDataHewan.getSelectedRow(), 7).toString());
    }//GEN-LAST:event_jTableDataHewanMouseClicked

    private void cmbidpemilikActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbidpemilikActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbidpemilikActionPerformed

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
            String reportPath ="src/loginandsignup/LaporanDataHewan.jasper";
            HashMap<String, Object> hash = new HashMap<>();
            
            hash.put("pidhewan", search);
            hash.put("pnamahewan", search);
            hash.put("pjenishewan", search);
            
            JasperPrint print = JasperFillManager.fillReport(reportPath, hash, cn);
            JasperViewer viewer = new JasperViewer(print, false);
            viewer.setExtendedState(JasperViewer.MAXIMIZED_BOTH);
            viewer.setVisible(true);
            
            int confirmPrint = JOptionPane.showConfirmDialog(this, "Apakah Anda ingin langsung simpan file laporan?", "Cetak", JOptionPane.YES_NO_OPTION);
            if (confirmPrint == JOptionPane.YES_OPTION) {
            JasperPrintManager.printReport(print, true); // true = muncul dialog print
        }
            
        } catch (JRException e) {
        }
    }//GEN-LAST:event_PrintBtnActionPerformed

    private void tf_searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_searchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_searchActionPerformed

    private void tf_searchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tf_searchKeyReleased
    TampilData(tf_search.getText().trim() );

    }//GEN-LAST:event_tf_searchKeyReleased

    private void cmbjeniskelaminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbjeniskelaminActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbjeniskelaminActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private swing.Button DeleteBtn;
    private swing.Button PrintBtn;
    private swing.Button ResetBtn;
    private swing.Button SaveBtn;
    private swing.Button UpdateBtn;
    private javax.swing.JComboBox<String> cmbidpemilik;
    private javax.swing.JComboBox<String> cmbjeniskelamin;
    private javax.swing.JLabel hewanpeliharaan;
    private javax.swing.JLabel id_pemilik;
    private javax.swing.JLabel idhewan;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTableDataHewan;
    private javax.swing.JLabel jenishewan;
    private javax.swing.JLabel jeniskelamin;
    private javax.swing.JLabel namahewan;
    private javax.swing.JLabel ras;
    private javax.swing.JLabel search;
    private javax.swing.JTextField tf_idhewan;
    private javax.swing.JTextField tf_jenishewan;
    private javax.swing.JTextField tf_namahewan;
    private javax.swing.JTextField tf_ras;
    private javax.swing.JTextField tf_search;
    private javax.swing.JTextField tf_usia;
    private javax.swing.JLabel usia;
    // End of variables declaration//GEN-END:variables
}