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
 * @author najwan
 */


public class MenuDataPemilik extends javax.swing.JPanel {

    public Statement st;
    public ResultSet rs;
    Connection cn = Config.koneksi.bukakoneksi();
    
    /**
     * Creates new form MenuDataPemilik
     */
    public MenuDataPemilik() {
        initComponents();
        TampilData(null);
    }
    
    private void Bersih()  {
    tf_idpemilik.setText("");
    tf_namapemilik.setText("");
    tf_alamat.setText("");
    tf_notelp.setText("");
    tf_email.setText("");
    tf_search.setText("");
    
    SaveBtn.setText("SIMPAN");
    tf_idpemilik.setEditable(true);
    }
    
    private void TampilData(String cari) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("No.");
                model.addColumn("ID Pemilik");
                model.addColumn("Nama Pemilik");
                model.addColumn("Alamat");
                model.addColumn("No Telepon");
                model.addColumn("Email");

        model.setRowCount(0); // Bersihkan isi tabel
        int no = 1;

        String sql;
        if (cari == null || cari.trim().isEmpty()) {
            sql = "SELECT * FROM db_pemilik ";
        } else {
            sql = "SELECT * FROM db_pemilik "
                + "WHERE id_pemilik LIKE '%" + cari + "%' "
                + "OR nama_pemilik LIKE '%" + cari + "%' ";
        }

        try {
             st = cn.createStatement();
            rs = st.executeQuery(sql);

            while (rs.next()) {
                Object[] data = new Object[] {
                    no++,
                        rs.getString("id_pemilik"),
                        rs.getString("nama_pemilik"),
                        rs.getString("alamat"),
                        rs.getString("no_telepon"),
                        rs.getString("email")
                    };
                model.addRow(data);
            }


            jTableDataPemilik.setModel(model);
        } catch (Exception e) {
            e.printStackTrace(); // tampilkan error agar mudah debug
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        pemilik = new javax.swing.JLabel();
        tf_idpemilik = new javax.swing.JTextField();
        tf_namapemilik = new javax.swing.JTextField();
        tf_alamat = new javax.swing.JTextField();
        tf_notelp = new javax.swing.JTextField();
        tf_email = new javax.swing.JTextField();
        idpemilik = new javax.swing.JLabel();
        namapemilik = new javax.swing.JLabel();
        alamat = new javax.swing.JLabel();
        no_telp = new javax.swing.JLabel();
        email = new javax.swing.JLabel();
        search = new javax.swing.JLabel();
        tf_search = new javax.swing.JTextField();
        SaveBtn = new swing.Button();
        UpdateBtn = new swing.Button();
        DeleteBtn = new swing.Button();
        ResetBtn = new swing.Button();
        PrintBtn = new swing.Button();
        jScrollPane2 = new javax.swing.JScrollPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableDataPemilik = new javax.swing.JTable();

        setPreferredSize(new java.awt.Dimension(1135, 900));
        setLayout(new java.awt.CardLayout());

        jPanel1.setPreferredSize(new java.awt.Dimension(1135, 900));

        pemilik.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 24)); // NOI18N
        pemilik.setText("Pemilik Hewan");
        pemilik.setPreferredSize(new java.awt.Dimension(250, 30));

        tf_idpemilik.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_idpemilik.setPreferredSize(new java.awt.Dimension(200, 30));
        tf_idpemilik.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_idpemilikActionPerformed(evt);
            }
        });

        tf_namapemilik.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        tf_namapemilik.setPreferredSize(new java.awt.Dimension(200, 30));
        tf_namapemilik.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tf_namapemilikActionPerformed(evt);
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

        idpemilik.setBackground(new java.awt.Color(0, 0, 0));
        idpemilik.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        idpemilik.setText("ID Pemilik");
        idpemilik.setPreferredSize(new java.awt.Dimension(120, 27));

        namapemilik.setBackground(new java.awt.Color(0, 0, 0));
        namapemilik.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        namapemilik.setText("Nama Pemilik");
        namapemilik.setPreferredSize(new java.awt.Dimension(120, 27));

        alamat.setBackground(new java.awt.Color(0, 0, 0));
        alamat.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        alamat.setText("Alamat");
        alamat.setPreferredSize(new java.awt.Dimension(120, 27));

        no_telp.setBackground(new java.awt.Color(0, 0, 0));
        no_telp.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        no_telp.setText("No. Telepon");
        no_telp.setPreferredSize(new java.awt.Dimension(100, 27));

        email.setBackground(new java.awt.Color(0, 0, 0));
        email.setFont(new java.awt.Font("TradeGothic", 0, 18)); // NOI18N
        email.setText("Email");
        email.setPreferredSize(new java.awt.Dimension(120, 27));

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

        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
        jScrollPane2.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        jTableDataPemilik.setModel(new javax.swing.table.DefaultTableModel(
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
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID Pemilik", "Nama Pemilik", "Alamat", "No. Telepon", "Email"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableDataPemilik.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableDataPemilikMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTableDataPemilik);
        if (jTableDataPemilik.getColumnModel().getColumnCount() > 0) {
            jTableDataPemilik.getColumnModel().getColumn(0).setResizable(false);
            jTableDataPemilik.getColumnModel().getColumn(1).setResizable(false);
            jTableDataPemilik.getColumnModel().getColumn(2).setResizable(false);
            jTableDataPemilik.getColumnModel().getColumn(3).setResizable(false);
            jTableDataPemilik.getColumnModel().getColumn(4).setResizable(false);
        }

        jScrollPane2.setViewportView(jScrollPane1);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(SaveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35)
                        .addComponent(UpdateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35)
                        .addComponent(DeleteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35)
                        .addComponent(ResetBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35)
                        .addComponent(PrintBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 965, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pemilik, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(alamat, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(idpemilik, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(namapemilik, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(50, 50, 50)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(tf_idpemilik, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(tf_namapemilik, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(tf_alamat, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(50, 50, 50)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(email, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(no_telp, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(50, 50, 50)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(tf_notelp, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(tf_email, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 150, Short.MAX_VALUE))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(355, 355, 355)
                .addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(tf_search, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pemilik, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tf_idpemilik, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_notelp, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(idpemilik, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(no_telp, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tf_namapemilik, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_email, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(namapemilik, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(email, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tf_alamat, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(alamat, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tf_search, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                .addContainerGap(268, Short.MAX_VALUE))
        );

        add(jPanel1, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void jTableDataPemilikMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableDataPemilikMouseClicked
        tf_idpemilik.setText(jTableDataPemilik.getValueAt(jTableDataPemilik.getSelectedRow(), 1).toString());
        tf_namapemilik.setText(jTableDataPemilik.getValueAt(jTableDataPemilik.getSelectedRow(), 2).toString());
        tf_alamat.setText(jTableDataPemilik.getValueAt(jTableDataPemilik.getSelectedRow(), 3).toString());
        tf_notelp.setText(jTableDataPemilik.getValueAt(jTableDataPemilik.getSelectedRow(), 4).toString());
        tf_email.setText(jTableDataPemilik.getValueAt(jTableDataPemilik.getSelectedRow(), 5).toString());
    }//GEN-LAST:event_jTableDataPemilikMouseClicked

    private void tf_namapemilikActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_namapemilikActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_namapemilikActionPerformed

    private void tf_alamatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_alamatActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_alamatActionPerformed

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
            if (tf_idpemilik.getText().equals("") || tf_namapemilik.getText().equals("")||
                tf_alamat.getText().equals("") || tf_notelp.getText().equals("") || tf_email.getText().equals("")){
                JOptionPane.showMessageDialog(null, "Data Tidak Boleh Kosong","Validasi Data",JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            if ("SIMPAN".equals(SaveBtn.getText())) {
                String cek = "SELECT * FROM db_pemilik WHERE id_pemilik ='"+ tf_idpemilik.getText()+"'";
                rs = st.executeQuery(cek);
                if(rs.next()) {
                    JOptionPane.showMessageDialog(null, "Maaf data Anda sudah ada");
                }else{
                    String sql ="INSERT INTO db_pemilik VALUES ('"+ tf_idpemilik.getText()+
                    "','"+tf_namapemilik.getText()+
                    "','"+tf_alamat.getText()+
                    "','"+tf_notelp.getText()+
                    "','"+tf_email.getText()+"')";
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
        String Update = "UPDATE db_pemilik SET nama_pemilik = '"+tf_namapemilik.getText() +
        "', alamat = '"+ tf_alamat.getText() +
        "', no_telepon = '"+tf_notelp.getText() +
        "', email = '"+tf_email.getText() +
        "' WHERE id_pemilik = '" + tf_idpemilik.getText() + "'";

        try {
            st.executeUpdate(Update);
        } catch (SQLException ex) {
            Logger.getLogger(MenuDataPemilik.class.getName()).log(Level.SEVERE, null, ex);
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
        if (tf_idpemilik.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Silahkan pilih data yang akan dihapus");
        }else{
            int jawab = JOptionPane.showConfirmDialog(null, "Data ini akan dihapus, Yakin?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (jawab == 0) {
                try {
                    st = cn.createStatement();
                    String sql="DELETE FROM db_pemilik WHERE id_pemilik ='"+ tf_idpemilik.getText()+"'";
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

    private void tf_idpemilikActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tf_idpemilikActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tf_idpemilikActionPerformed

    private void ResetBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ResetBtnMouseEntered
    ResetBtn.setBackground(new Color(180,204,225));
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
        
        try {
            String reportPath ="src/loginandsignup/KartuAnggota.jasper";
            HashMap<String, Object> hash = new HashMap<>();

            hash.put("pidpemilik", search);
            hash.put("pnamapemilik", search);
            
            JasperPrint jasperPrint = JasperFillManager.fillReport(reportPath, hash, cn);
            JasperViewer viewer = new JasperViewer(jasperPrint, false);
            viewer.setExtendedState(JasperViewer.MAXIMIZED_BOTH);
            viewer.setVisible(true);
            
        int confirmPrint = JOptionPane.showConfirmDialog(this, "Apakah Anda ingin langsung simpan file laporan?", "Cetak", JOptionPane.YES_NO_OPTION);
            if (confirmPrint == JOptionPane.YES_OPTION) {
            JasperPrintManager.printReport(jasperPrint, true); // true = muncul dialog print
        }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_PrintBtnActionPerformed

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
    private javax.swing.JLabel alamat;
    private javax.swing.JLabel email;
    private javax.swing.JLabel idpemilik;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTableDataPemilik;
    private javax.swing.JLabel namapemilik;
    private javax.swing.JLabel no_telp;
    private javax.swing.JLabel pemilik;
    private javax.swing.JLabel search;
    private javax.swing.JTextField tf_alamat;
    private javax.swing.JTextField tf_email;
    private javax.swing.JTextField tf_idpemilik;
    private javax.swing.JTextField tf_namapemilik;
    private javax.swing.JTextField tf_notelp;
    private javax.swing.JTextField tf_search;
    // End of variables declaration//GEN-END:variables
}
