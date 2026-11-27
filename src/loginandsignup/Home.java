package loginandsignup;

import java.awt.Color;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.Timer;


/**
 *
 * @author najwan mursyidan
 */


public class Home extends javax.swing.JFrame {

    private Timer timer;
    private int currentSize = 80;
    private final int minSize = 80;
    private final int maxSize = 90;
    private final int centerX = 10;
    private final int centerY = 20;
    private Image imgAsli;

    
    public Home() {
        initComponents();
        ImageIcon logoIcon = new ImageIcon("src/icon/logo3.png");
        imgAsli = logoIcon.getImage();

        // Set gambar awal
        logo.setIcon(new ImageIcon(imgAsli.getScaledInstance(currentSize, currentSize, Image.SCALE_SMOOTH)));
        logo.setBounds(centerX, centerY, currentSize, currentSize);
        
        logo.addMouseListener(new java.awt.event.MouseAdapter() {
    @Override
    public void mouseEntered(java.awt.event.MouseEvent evt) {
        if (timer != null && timer.isRunning()) timer.stop();

        timer = new Timer(10, e -> {
            if (currentSize < maxSize) {
                currentSize += 2;

                logo.setIcon(new ImageIcon(imgAsli.getScaledInstance(currentSize, currentSize, Image.SCALE_SMOOTH)));

                // Agar tetap di tengah posisi semula (menyesuaikan ukuran)
                int newX = centerX - (currentSize - minSize) / 2;
                int newY = centerY - (currentSize - minSize) / 2;
                logo.setBounds(newX, newY, currentSize, currentSize);
            } else {
                ((Timer) e.getSource()).stop();
            }
        });
        timer.start();
    }

    @Override
    public void mouseExited(java.awt.event.MouseEvent evt) {
        if (timer != null && timer.isRunning()) timer.stop();

        timer = new Timer(10, e -> {
            if (currentSize > minSize) {
                currentSize -= 2;

                logo.setIcon(new ImageIcon(imgAsli.getScaledInstance(currentSize, currentSize, Image.SCALE_SMOOTH)));

                int newX = centerX - (currentSize - minSize) / 2;
                int newY = centerY - (currentSize - minSize) / 2;
                logo.setBounds(newX, newY, currentSize, currentSize);
            } else {
                ((Timer) e.getSource()).stop();
            }
        });
        timer.start();
    }
});


        fullscreen.setVisible(false);
        pn_menu.setLocation(-250, 130);
        pn_menu.setVisible(true);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pn_kiri = new javax.swing.JPanel();
        pn_kiri1 = new loginandsignup.Menu();
        logo = new javax.swing.JLabel();
        nama_logo = new javax.swing.JLabel();
        namalogo2 = new javax.swing.JLabel();
        menuBtn = new javax.swing.JButton();
        pn_menu = new loginandsignup.Menu2();
        pn_beranda = new javax.swing.JPanel();
        berandaBtn = new javax.swing.JLabel();
        pn_presensi = new javax.swing.JPanel();
        presensiBtn = new javax.swing.JLabel();
        masterdata = new javax.swing.JLabel();
        pn_pmlkhewan = new javax.swing.JPanel();
        pemilikhewanBtn = new javax.swing.JLabel();
        pn_hewan = new javax.swing.JPanel();
        hewanBtn = new javax.swing.JLabel();
        pn_dokterhewan = new javax.swing.JPanel();
        dokter_hewanBtn = new javax.swing.JLabel();
        pn_karyawan = new javax.swing.JPanel();
        karyawanBtn = new javax.swing.JLabel();
        pn_layanan = new javax.swing.JPanel();
        layananBtn = new javax.swing.JLabel();
        mastertransaksi = new javax.swing.JLabel();
        pn_diagnosa = new javax.swing.JPanel();
        diagnosaBtn = new javax.swing.JLabel();
        pn_pembayaran = new javax.swing.JPanel();
        pembayaranBtn = new javax.swing.JLabel();
        laporan = new javax.swing.JLabel();
        pn_laporan1 = new javax.swing.JPanel();
        laporan1Btn = new javax.swing.JLabel();
        pn_laporan2 = new javax.swing.JPanel();
        laporan2Btn = new javax.swing.JLabel();
        pn_laporan3 = new javax.swing.JPanel();
        laporan3Btn = new javax.swing.JLabel();
        pn_laporan4 = new javax.swing.JPanel();
        laporan4Btn = new javax.swing.JLabel();
        pn_laporan5 = new javax.swing.JPanel();
        laporan5Btn = new javax.swing.JLabel();
        pn_kanan = new javax.swing.JPanel();
        pn_dasar = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        pn_utama = new javax.swing.JPanel();
        pn_minimize = new javax.swing.JPanel();
        minimize = new javax.swing.JLabel();
        pn_restore = new javax.swing.JPanel();
        restore = new javax.swing.JLabel();
        fullscreen = new javax.swing.JLabel();
        pn_close = new javax.swing.JPanel();
        close = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Home");
        setBackground(new java.awt.Color(255, 255, 255));

        pn_kiri.setPreferredSize(new java.awt.Dimension(270, 900));

        pn_kiri1.setAlignmentX(0.0F);
        pn_kiri1.setAlignmentY(0.0F);
        pn_kiri1.setPreferredSize(new java.awt.Dimension(250, 900));
        pn_kiri1.setLayout(null);

        logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/logo3.png"))); // NOI18N
        logo.setMaximumSize(new java.awt.Dimension(90, 90));
        pn_kiri1.add(logo);
        logo.setBounds(20, 10, 80, 80);

        nama_logo.setFont(new java.awt.Font("TradeGothic LH Extended", 1, 12)); // NOI18N
        nama_logo.setForeground(new java.awt.Color(255, 255, 255));
        nama_logo.setText("PET FAMILY ");
        nama_logo.setPreferredSize(new java.awt.Dimension(110, 20));
        pn_kiri1.add(nama_logo);
        nama_logo.setBounds(110, 20, 110, 20);

        namalogo2.setFont(new java.awt.Font("TradeGothic LH Extended", 1, 12)); // NOI18N
        namalogo2.setForeground(new java.awt.Color(255, 255, 255));
        namalogo2.setText("ANIMAL CARE");
        namalogo2.setPreferredSize(new java.awt.Dimension(110, 20));
        pn_kiri1.add(namalogo2);
        namalogo2.setBounds(110, 40, 110, 20);

        menuBtn.setBackground(new java.awt.Color(47, 88, 74));
        menuBtn.setForeground(new java.awt.Color(255, 255, 255));
        menuBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/Menu.png"))); // NOI18N
        menuBtn.setBorder(null);
        menuBtn.setBorderPainted(false);
        menuBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuBtnActionPerformed(evt);
            }
        });
        pn_kiri1.add(menuBtn);
        menuBtn.setBounds(10, 105, 30, 30);

        pn_menu.setPreferredSize(new java.awt.Dimension(250, 510));

        pn_beranda.setBackground(new java.awt.Color(0, 102, 102));
        pn_beranda.setPreferredSize(new java.awt.Dimension(200, 27));
        pn_beranda.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pn_berandaMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                pn_berandaMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pn_berandaMouseExited(evt);
            }
        });

        berandaBtn.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 14)); // NOI18N
        berandaBtn.setForeground(new java.awt.Color(255, 255, 255));
        berandaBtn.setText("Beranda");
        berandaBtn.setMaximumSize(new java.awt.Dimension(142, 19));
        berandaBtn.setMinimumSize(new java.awt.Dimension(142, 19));
        berandaBtn.setPreferredSize(new java.awt.Dimension(150, 22));
        berandaBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                berandaBtnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                berandaBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                berandaBtnMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pn_berandaLayout = new javax.swing.GroupLayout(pn_beranda);
        pn_beranda.setLayout(pn_berandaLayout);
        pn_berandaLayout.setHorizontalGroup(
            pn_berandaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_berandaLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(berandaBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pn_berandaLayout.setVerticalGroup(
            pn_berandaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pn_berandaLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(berandaBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pn_presensi.setBackground(new java.awt.Color(0, 102, 102));
        pn_presensi.setPreferredSize(new java.awt.Dimension(200, 27));
        pn_presensi.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pn_presensiMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                pn_presensiMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pn_presensiMouseExited(evt);
            }
        });

        presensiBtn.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 14)); // NOI18N
        presensiBtn.setForeground(new java.awt.Color(255, 255, 255));
        presensiBtn.setText("Presensi");
        presensiBtn.setMaximumSize(new java.awt.Dimension(142, 19));
        presensiBtn.setMinimumSize(new java.awt.Dimension(142, 19));
        presensiBtn.setPreferredSize(new java.awt.Dimension(150, 22));
        presensiBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                presensiBtnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                presensiBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                presensiBtnMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pn_presensiLayout = new javax.swing.GroupLayout(pn_presensi);
        pn_presensi.setLayout(pn_presensiLayout);
        pn_presensiLayout.setHorizontalGroup(
            pn_presensiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_presensiLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(presensiBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );
        pn_presensiLayout.setVerticalGroup(
            pn_presensiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pn_presensiLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(presensiBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        masterdata.setFont(new java.awt.Font("TradeGothic", 0, 14)); // NOI18N
        masterdata.setForeground(new java.awt.Color(255, 255, 255));
        masterdata.setText("Master Data");
        masterdata.setPreferredSize(new java.awt.Dimension(100, 20));

        pn_pmlkhewan.setBackground(new java.awt.Color(0, 102, 102));
        pn_pmlkhewan.setPreferredSize(new java.awt.Dimension(200, 25));
        pn_pmlkhewan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pn_pmlkhewanMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                pn_pmlkhewanMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pn_pmlkhewanMouseExited(evt);
            }
        });

        pemilikhewanBtn.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 14)); // NOI18N
        pemilikhewanBtn.setForeground(new java.awt.Color(255, 255, 255));
        pemilikhewanBtn.setText("Pemilik Hewan");
        pemilikhewanBtn.setMaximumSize(new java.awt.Dimension(142, 19));
        pemilikhewanBtn.setMinimumSize(new java.awt.Dimension(142, 19));
        pemilikhewanBtn.setPreferredSize(new java.awt.Dimension(150, 20));
        pemilikhewanBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pemilikhewanBtnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                pemilikhewanBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pemilikhewanBtnMouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                pemilikhewanBtnMousePressed(evt);
            }
        });

        javax.swing.GroupLayout pn_pmlkhewanLayout = new javax.swing.GroupLayout(pn_pmlkhewan);
        pn_pmlkhewan.setLayout(pn_pmlkhewanLayout);
        pn_pmlkhewanLayout.setHorizontalGroup(
            pn_pmlkhewanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pn_pmlkhewanLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pemilikhewanBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19))
        );
        pn_pmlkhewanLayout.setVerticalGroup(
            pn_pmlkhewanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pn_pmlkhewanLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(pemilikhewanBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pn_hewan.setBackground(new java.awt.Color(0, 102, 102));
        pn_hewan.setPreferredSize(new java.awt.Dimension(200, 25));
        pn_hewan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pn_hewanMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                pn_hewanMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pn_hewanMouseExited(evt);
            }
        });

        hewanBtn.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 14)); // NOI18N
        hewanBtn.setForeground(new java.awt.Color(255, 255, 255));
        hewanBtn.setText("Hewan Peliharaan");
        hewanBtn.setPreferredSize(new java.awt.Dimension(150, 20));
        hewanBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                hewanBtnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                hewanBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                hewanBtnMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pn_hewanLayout = new javax.swing.GroupLayout(pn_hewan);
        pn_hewan.setLayout(pn_hewanLayout);
        pn_hewanLayout.setHorizontalGroup(
            pn_hewanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_hewanLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(hewanBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pn_hewanLayout.setVerticalGroup(
            pn_hewanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pn_hewanLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(hewanBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pn_dokterhewan.setBackground(new java.awt.Color(0, 102, 102));
        pn_dokterhewan.setPreferredSize(new java.awt.Dimension(200, 25));
        pn_dokterhewan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                pn_dokterhewanMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pn_dokterhewanMouseExited(evt);
            }
        });

        dokter_hewanBtn.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 14)); // NOI18N
        dokter_hewanBtn.setForeground(new java.awt.Color(255, 255, 255));
        dokter_hewanBtn.setText("Dokter Hewan");
        dokter_hewanBtn.setMaximumSize(new java.awt.Dimension(142, 19));
        dokter_hewanBtn.setMinimumSize(new java.awt.Dimension(142, 19));
        dokter_hewanBtn.setPreferredSize(new java.awt.Dimension(150, 20));
        dokter_hewanBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                dokter_hewanBtnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                dokter_hewanBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                dokter_hewanBtnMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pn_dokterhewanLayout = new javax.swing.GroupLayout(pn_dokterhewan);
        pn_dokterhewan.setLayout(pn_dokterhewanLayout);
        pn_dokterhewanLayout.setHorizontalGroup(
            pn_dokterhewanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_dokterhewanLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(dokter_hewanBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );
        pn_dokterhewanLayout.setVerticalGroup(
            pn_dokterhewanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pn_dokterhewanLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(dokter_hewanBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pn_karyawan.setBackground(new java.awt.Color(0, 102, 102));
        pn_karyawan.setPreferredSize(new java.awt.Dimension(200, 25));
        pn_karyawan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                pn_karyawanMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pn_karyawanMouseExited(evt);
            }
        });

        karyawanBtn.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 14)); // NOI18N
        karyawanBtn.setForeground(new java.awt.Color(255, 255, 255));
        karyawanBtn.setText("Karyawan");
        karyawanBtn.setMaximumSize(new java.awt.Dimension(142, 19));
        karyawanBtn.setMinimumSize(new java.awt.Dimension(142, 19));
        karyawanBtn.setPreferredSize(new java.awt.Dimension(150, 20));
        karyawanBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                karyawanBtnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                karyawanBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                karyawanBtnMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pn_karyawanLayout = new javax.swing.GroupLayout(pn_karyawan);
        pn_karyawan.setLayout(pn_karyawanLayout);
        pn_karyawanLayout.setHorizontalGroup(
            pn_karyawanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_karyawanLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(karyawanBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );
        pn_karyawanLayout.setVerticalGroup(
            pn_karyawanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pn_karyawanLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(karyawanBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pn_layanan.setBackground(new java.awt.Color(0, 102, 102));
        pn_layanan.setPreferredSize(new java.awt.Dimension(200, 25));
        pn_layanan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pn_layananMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                pn_layananMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pn_layananMouseExited(evt);
            }
        });

        layananBtn.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 14)); // NOI18N
        layananBtn.setForeground(new java.awt.Color(255, 255, 255));
        layananBtn.setText("Layanan");
        layananBtn.setMaximumSize(new java.awt.Dimension(142, 19));
        layananBtn.setMinimumSize(new java.awt.Dimension(142, 19));
        layananBtn.setPreferredSize(new java.awt.Dimension(150, 20));
        layananBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                layananBtnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                layananBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                layananBtnMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pn_layananLayout = new javax.swing.GroupLayout(pn_layanan);
        pn_layanan.setLayout(pn_layananLayout);
        pn_layananLayout.setHorizontalGroup(
            pn_layananLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_layananLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(layananBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );
        pn_layananLayout.setVerticalGroup(
            pn_layananLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_layananLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(layananBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        mastertransaksi.setFont(new java.awt.Font("TradeGothic", 0, 14)); // NOI18N
        mastertransaksi.setForeground(new java.awt.Color(255, 255, 255));
        mastertransaksi.setText("Master Transaksi");
        mastertransaksi.setPreferredSize(new java.awt.Dimension(110, 20));

        pn_diagnosa.setBackground(new java.awt.Color(0, 102, 102));
        pn_diagnosa.setPreferredSize(new java.awt.Dimension(200, 25));
        pn_diagnosa.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pn_diagnosaMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                pn_diagnosaMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pn_diagnosaMouseExited(evt);
            }
        });

        diagnosaBtn.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 14)); // NOI18N
        diagnosaBtn.setForeground(new java.awt.Color(255, 255, 255));
        diagnosaBtn.setText("Diagnosis");
        diagnosaBtn.setMaximumSize(new java.awt.Dimension(142, 19));
        diagnosaBtn.setMinimumSize(new java.awt.Dimension(142, 19));
        diagnosaBtn.setPreferredSize(new java.awt.Dimension(150, 20));
        diagnosaBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                diagnosaBtnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                diagnosaBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                diagnosaBtnMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pn_diagnosaLayout = new javax.swing.GroupLayout(pn_diagnosa);
        pn_diagnosa.setLayout(pn_diagnosaLayout);
        pn_diagnosaLayout.setHorizontalGroup(
            pn_diagnosaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_diagnosaLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(diagnosaBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );
        pn_diagnosaLayout.setVerticalGroup(
            pn_diagnosaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_diagnosaLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(diagnosaBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pn_pembayaran.setBackground(new java.awt.Color(0, 102, 102));
        pn_pembayaran.setPreferredSize(new java.awt.Dimension(200, 25));
        pn_pembayaran.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                pn_pembayaranMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pn_pembayaranMouseExited(evt);
            }
        });

        pembayaranBtn.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 14)); // NOI18N
        pembayaranBtn.setForeground(new java.awt.Color(255, 255, 255));
        pembayaranBtn.setText("Pembayaran");
        pembayaranBtn.setMaximumSize(new java.awt.Dimension(142, 19));
        pembayaranBtn.setMinimumSize(new java.awt.Dimension(142, 19));
        pembayaranBtn.setPreferredSize(new java.awt.Dimension(150, 20));
        pembayaranBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pembayaranBtnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                pembayaranBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pembayaranBtnMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pn_pembayaranLayout = new javax.swing.GroupLayout(pn_pembayaran);
        pn_pembayaran.setLayout(pn_pembayaranLayout);
        pn_pembayaranLayout.setHorizontalGroup(
            pn_pembayaranLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_pembayaranLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pembayaranBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );
        pn_pembayaranLayout.setVerticalGroup(
            pn_pembayaranLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_pembayaranLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(pembayaranBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        laporan.setFont(new java.awt.Font("TradeGothic", 0, 14)); // NOI18N
        laporan.setForeground(new java.awt.Color(255, 255, 255));
        laporan.setText("Laporan");
        laporan.setPreferredSize(new java.awt.Dimension(110, 20));

        pn_laporan1.setBackground(new java.awt.Color(0, 102, 102));
        pn_laporan1.setPreferredSize(new java.awt.Dimension(235, 30));
        pn_laporan1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pn_laporan1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                pn_laporan1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pn_laporan1MouseExited(evt);
            }
        });

        laporan1Btn.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 12)); // NOI18N
        laporan1Btn.setForeground(new java.awt.Color(255, 255, 255));
        laporan1Btn.setText("Laporan Data Hewan & Pemilik");
        laporan1Btn.setMaximumSize(new java.awt.Dimension(212, 19));
        laporan1Btn.setMinimumSize(new java.awt.Dimension(212, 19));
        laporan1Btn.setPreferredSize(new java.awt.Dimension(215, 25));
        laporan1Btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                laporan1BtnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                laporan1BtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                laporan1BtnMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pn_laporan1Layout = new javax.swing.GroupLayout(pn_laporan1);
        pn_laporan1.setLayout(pn_laporan1Layout);
        pn_laporan1Layout.setHorizontalGroup(
            pn_laporan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_laporan1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(laporan1Btn, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(19, Short.MAX_VALUE))
        );
        pn_laporan1Layout.setVerticalGroup(
            pn_laporan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_laporan1Layout.createSequentialGroup()
                .addGap(7, 7, 7)
                .addComponent(laporan1Btn, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pn_laporan2.setBackground(new java.awt.Color(0, 102, 102));
        pn_laporan2.setPreferredSize(new java.awt.Dimension(235, 30));

        laporan2Btn.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 12)); // NOI18N
        laporan2Btn.setForeground(new java.awt.Color(255, 255, 255));
        laporan2Btn.setText("Laporan Data Hewan & Dokter ");
        laporan2Btn.setMaximumSize(new java.awt.Dimension(212, 19));
        laporan2Btn.setMinimumSize(new java.awt.Dimension(212, 19));
        laporan2Btn.setPreferredSize(new java.awt.Dimension(215, 20));
        laporan2Btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                laporan2BtnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                laporan2BtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                laporan2BtnMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pn_laporan2Layout = new javax.swing.GroupLayout(pn_laporan2);
        pn_laporan2.setLayout(pn_laporan2Layout);
        pn_laporan2Layout.setHorizontalGroup(
            pn_laporan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_laporan2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(laporan2Btn, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(19, Short.MAX_VALUE))
        );
        pn_laporan2Layout.setVerticalGroup(
            pn_laporan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_laporan2Layout.createSequentialGroup()
                .addGap(7, 7, 7)
                .addComponent(laporan2Btn, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5))
        );

        pn_laporan3.setBackground(new java.awt.Color(0, 102, 102));
        pn_laporan3.setPreferredSize(new java.awt.Dimension(235, 30));

        laporan3Btn.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 12)); // NOI18N
        laporan3Btn.setForeground(new java.awt.Color(255, 255, 255));
        laporan3Btn.setText("Laporan Data Dokter & Layanan ");
        laporan3Btn.setMaximumSize(new java.awt.Dimension(225, 19));
        laporan3Btn.setMinimumSize(new java.awt.Dimension(225, 19));
        laporan3Btn.setPreferredSize(new java.awt.Dimension(215, 20));
        laporan3Btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                laporan3BtnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                laporan3BtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                laporan3BtnMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pn_laporan3Layout = new javax.swing.GroupLayout(pn_laporan3);
        pn_laporan3.setLayout(pn_laporan3Layout);
        pn_laporan3Layout.setHorizontalGroup(
            pn_laporan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_laporan3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(laporan3Btn, javax.swing.GroupLayout.DEFAULT_SIZE, 228, Short.MAX_VALUE)
                .addContainerGap())
        );
        pn_laporan3Layout.setVerticalGroup(
            pn_laporan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_laporan3Layout.createSequentialGroup()
                .addGap(7, 7, 7)
                .addComponent(laporan3Btn, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5))
        );

        pn_laporan4.setBackground(new java.awt.Color(0, 102, 102));
        pn_laporan4.setPreferredSize(new java.awt.Dimension(230, 30));

        laporan4Btn.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 12)); // NOI18N
        laporan4Btn.setForeground(new java.awt.Color(255, 255, 255));
        laporan4Btn.setText("Laporan Transaksi Keuangan");
        laporan4Btn.setInheritsPopupMenu(false);
        laporan4Btn.setMaximumSize(new java.awt.Dimension(212, 19));
        laporan4Btn.setMinimumSize(new java.awt.Dimension(212, 19));
        laporan4Btn.setPreferredSize(new java.awt.Dimension(215, 20));
        laporan4Btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                laporan4BtnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                laporan4BtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                laporan4BtnMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pn_laporan4Layout = new javax.swing.GroupLayout(pn_laporan4);
        pn_laporan4.setLayout(pn_laporan4Layout);
        pn_laporan4Layout.setHorizontalGroup(
            pn_laporan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_laporan4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(laporan4Btn, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(19, Short.MAX_VALUE))
        );
        pn_laporan4Layout.setVerticalGroup(
            pn_laporan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_laporan4Layout.createSequentialGroup()
                .addGap(7, 7, 7)
                .addComponent(laporan4Btn, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5))
        );

        pn_laporan5.setBackground(new java.awt.Color(0, 102, 102));
        pn_laporan5.setPreferredSize(new java.awt.Dimension(230, 30));
        pn_laporan5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                pn_laporan5MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pn_laporan5MouseExited(evt);
            }
        });

        laporan5Btn.setFont(new java.awt.Font("TradeGothic LH Extended", 0, 12)); // NOI18N
        laporan5Btn.setForeground(new java.awt.Color(255, 255, 255));
        laporan5Btn.setText("Laporan Presensi ");
        laporan5Btn.setInheritsPopupMenu(false);
        laporan5Btn.setMaximumSize(new java.awt.Dimension(212, 19));
        laporan5Btn.setMinimumSize(new java.awt.Dimension(212, 19));
        laporan5Btn.setPreferredSize(new java.awt.Dimension(215, 20));
        laporan5Btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                laporan5BtnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                laporan5BtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                laporan5BtnMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pn_laporan5Layout = new javax.swing.GroupLayout(pn_laporan5);
        pn_laporan5.setLayout(pn_laporan5Layout);
        pn_laporan5Layout.setHorizontalGroup(
            pn_laporan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_laporan5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(laporan5Btn, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(19, Short.MAX_VALUE))
        );
        pn_laporan5Layout.setVerticalGroup(
            pn_laporan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_laporan5Layout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addComponent(laporan5Btn, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5))
        );

        javax.swing.GroupLayout pn_menuLayout = new javax.swing.GroupLayout(pn_menu);
        pn_menu.setLayout(pn_menuLayout);
        pn_menuLayout.setHorizontalGroup(
            pn_menuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_menuLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pn_menuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pn_menuLayout.createSequentialGroup()
                        .addGroup(pn_menuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pn_menuLayout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(pn_laporan1, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(pn_menuLayout.createSequentialGroup()
                                .addGroup(pn_menuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(pn_laporan2, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(pn_laporan3, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addContainerGap())
                    .addGroup(pn_menuLayout.createSequentialGroup()
                        .addGroup(pn_menuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(pn_laporan4, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pn_pembayaran, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pn_diagnosa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pn_layanan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pn_dokterhewan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(masterdata, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(laporan, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(mastertransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pn_menuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(pn_pmlkhewan, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(pn_hewan, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(pn_karyawan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pn_laporan5, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pn_menuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(pn_presensi, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(pn_beranda, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        pn_menuLayout.setVerticalGroup(
            pn_menuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_menuLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(pn_beranda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(pn_presensi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(masterdata, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(pn_pmlkhewan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(pn_hewan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(pn_dokterhewan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(pn_karyawan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(pn_layanan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(mastertransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(pn_diagnosa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(pn_pembayaran, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(laporan, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(pn_laporan1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(pn_laporan2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(pn_laporan3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(pn_laporan4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addComponent(pn_laporan5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(58, 58, 58))
        );

        pn_kiri1.add(pn_menu);
        pn_menu.setBounds(10, 160, 248, 550);

        javax.swing.GroupLayout pn_kiriLayout = new javax.swing.GroupLayout(pn_kiri);
        pn_kiri.setLayout(pn_kiriLayout);
        pn_kiriLayout.setHorizontalGroup(
            pn_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_kiriLayout.createSequentialGroup()
                .addComponent(pn_kiri1, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 12, Short.MAX_VALUE))
        );
        pn_kiriLayout.setVerticalGroup(
            pn_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_kiriLayout.createSequentialGroup()
                .addComponent(pn_kiri1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
        );

        getContentPane().add(pn_kiri, java.awt.BorderLayout.LINE_START);

        pn_kanan.setPreferredSize(new java.awt.Dimension(1135, 900));
        pn_kanan.setLayout(new java.awt.BorderLayout());

        pn_dasar.setBackground(new java.awt.Color(211, 211, 211));
        pn_dasar.setPreferredSize(new java.awt.Dimension(1135, 900));

        jScrollPane1.setPreferredSize(new java.awt.Dimension(1135, 870));

        pn_utama.setBackground(new java.awt.Color(220, 220, 220));
        pn_utama.setDoubleBuffered(false);
        pn_utama.setPreferredSize(new java.awt.Dimension(1135, 900));
        pn_utama.setRequestFocusEnabled(false);
        pn_utama.setVerifyInputWhenFocusTarget(false);
        pn_utama.setLayout(new java.awt.BorderLayout());
        jScrollPane1.setViewportView(pn_utama);

        pn_minimize.setBackground(new java.awt.Color(211, 211, 211));
        pn_minimize.setPreferredSize(new java.awt.Dimension(35, 22));
        pn_minimize.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        minimize.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/Subtract.png"))); // NOI18N
        minimize.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                minimizeMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                minimizeMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                minimizeMouseExited(evt);
            }
        });
        pn_minimize.add(minimize, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 0, -1, -1));

        pn_restore.setBackground(new java.awt.Color(211, 211, 211));
        pn_restore.setPreferredSize(new java.awt.Dimension(35, 22));
        pn_restore.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        restore.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/Restore Down.png"))); // NOI18N
        restore.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                restoreMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                restoreMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                restoreMouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                restoreMousePressed(evt);
            }
        });
        pn_restore.add(restore, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 0, -1, -1));

        fullscreen.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/Maximize Button.png"))); // NOI18N
        fullscreen.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                fullscreenMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                fullscreenMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                fullscreenMouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                fullscreenMousePressed(evt);
            }
        });
        pn_restore.add(fullscreen, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 0, -1, -1));

        pn_close.setBackground(new java.awt.Color(211, 211, 211));
        pn_close.setPreferredSize(new java.awt.Dimension(35, 22));
        pn_close.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        close.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/Close.png"))); // NOI18N
        close.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                closeMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                closeMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                closeMouseExited(evt);
            }
        });
        pn_close.add(close, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 0, -1, -1));

        javax.swing.GroupLayout pn_dasarLayout = new javax.swing.GroupLayout(pn_dasar);
        pn_dasar.setLayout(pn_dasarLayout);
        pn_dasarLayout.setHorizontalGroup(
            pn_dasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_dasarLayout.createSequentialGroup()
                .addGroup(pn_dasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pn_dasarLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(pn_minimize, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(pn_restore, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(pn_close, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pn_dasarLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1113, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pn_dasarLayout.setVerticalGroup(
            pn_dasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_dasarLayout.createSequentialGroup()
                .addGroup(pn_dasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pn_restore, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pn_close, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pn_minimize, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 870, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pn_kanan.add(pn_dasar, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(pn_kanan, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void closeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeMouseClicked
    System.exit(0);
    }//GEN-LAST:event_closeMouseClicked

    private void restoreMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_restoreMouseClicked
        
    }//GEN-LAST:event_restoreMouseClicked

    private void minimizeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimizeMouseClicked
        this.setState(Home.ICONIFIED);
    }//GEN-LAST:event_minimizeMouseClicked

    private void restoreMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_restoreMousePressed
    if(this.getExtendedState()!=Home.MAXIMIZED_BOTH){
            this.setExtendedState(Home.MAXIMIZED_BOTH);
        }else{
            this.setExtendedState(Home.NORMAL);
        }
        
    restore.setVisible(false);
    fullscreen.setVisible(true);
    }//GEN-LAST:event_restoreMousePressed

    private void fullscreenMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_fullscreenMouseClicked
    
    }//GEN-LAST:event_fullscreenMouseClicked

    private void fullscreenMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_fullscreenMousePressed
    if(this.getExtendedState()!=Home.MAXIMIZED_BOTH){
            this.setExtendedState(Home.MAXIMIZED_BOTH);
        }else{
            this.setExtendedState(Home.NORMAL);
        }
        
    fullscreen.setVisible(false);
    restore.setVisible(true);
    }//GEN-LAST:event_fullscreenMousePressed

    private void closeMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeMouseEntered
    pn_close.setBackground(new Color(220,20,60));
    }//GEN-LAST:event_closeMouseEntered

    private void closeMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeMouseExited
    pn_close.setBackground(new Color(211,211,211));
    }//GEN-LAST:event_closeMouseExited

    private void restoreMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_restoreMouseEntered
    pn_restore.setBackground(new Color(182,182,182));

    }//GEN-LAST:event_restoreMouseEntered

    private void restoreMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_restoreMouseExited
    pn_restore.setBackground(new Color(211,211,211));
    }//GEN-LAST:event_restoreMouseExited

    private void fullscreenMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_fullscreenMouseEntered
    pn_restore.setBackground(new Color(182,182,182));

    }//GEN-LAST:event_fullscreenMouseEntered

    private void fullscreenMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_fullscreenMouseExited
    pn_restore.setBackground(new Color(211,211,211));

    }//GEN-LAST:event_fullscreenMouseExited

    private void minimizeMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimizeMouseEntered
    pn_minimize.setBackground(new Color(182,182,182));
    }//GEN-LAST:event_minimizeMouseEntered

    private void minimizeMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimizeMouseExited
    pn_minimize.setBackground(new Color(211,211,211));
    }//GEN-LAST:event_minimizeMouseExited

    private void laporan4BtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_laporan4BtnMouseExited
        pn_laporan4.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_laporan4BtnMouseExited

    private void laporan4BtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_laporan4BtnMouseEntered
        pn_laporan4.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_laporan4BtnMouseEntered

    private void laporan4BtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_laporan4BtnMouseClicked
        pn_laporan4.setBackground(new Color(143,188,144));

        pn_utama.removeAll();
        pn_utama.add(new MenuLaporanTransaksiPembayaran());
        pn_utama.repaint();
        pn_utama.revalidate();
    }//GEN-LAST:event_laporan4BtnMouseClicked

    private void laporan3BtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_laporan3BtnMouseExited
        pn_laporan3.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_laporan3BtnMouseExited

    private void laporan3BtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_laporan3BtnMouseEntered
        pn_laporan3.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_laporan3BtnMouseEntered

    private void laporan3BtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_laporan3BtnMouseClicked
        pn_laporan3.setBackground(new Color(143,188,144));

        pn_utama.removeAll();
        pn_utama.add(new MenuLaporanDokterdanLayanan());
        pn_utama.repaint();
        pn_utama.revalidate();
    }//GEN-LAST:event_laporan3BtnMouseClicked

    private void laporan2BtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_laporan2BtnMouseExited
        pn_laporan2.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_laporan2BtnMouseExited

    private void laporan2BtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_laporan2BtnMouseEntered
        pn_laporan2.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_laporan2BtnMouseEntered

    private void laporan2BtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_laporan2BtnMouseClicked
        pn_laporan2.setBackground(new Color(143,188,144));

        pn_utama.removeAll();
        pn_utama.add(new MenuLaporanHewandanDokter());
        pn_utama.repaint();
        pn_utama.revalidate();
    }//GEN-LAST:event_laporan2BtnMouseClicked

    private void pn_laporan1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_laporan1MouseExited
        pn_laporan1.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_pn_laporan1MouseExited

    private void pn_laporan1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_laporan1MouseEntered
        pn_laporan1.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_pn_laporan1MouseEntered

    private void pn_laporan1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_laporan1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_pn_laporan1MouseClicked

    private void laporan1BtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_laporan1BtnMouseExited
        pn_laporan1.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_laporan1BtnMouseExited

    private void laporan1BtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_laporan1BtnMouseEntered
        pn_laporan1.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_laporan1BtnMouseEntered

    private void laporan1BtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_laporan1BtnMouseClicked
        pn_laporan1.setBackground(new Color(143,188,144));

        pn_utama.removeAll();
        pn_utama.add(new MenuLaporanHewandanPemilik());
        pn_utama.repaint();
        pn_utama.revalidate();
    }//GEN-LAST:event_laporan1BtnMouseClicked

    private void pn_pembayaranMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_pembayaranMouseExited
        pn_pembayaran.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_pn_pembayaranMouseExited

    private void pn_pembayaranMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_pembayaranMouseEntered
        pn_pembayaran.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_pn_pembayaranMouseEntered

    private void pembayaranBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pembayaranBtnMouseExited
        pn_pembayaran.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_pembayaranBtnMouseExited

    private void pembayaranBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pembayaranBtnMouseEntered
        pn_pembayaran.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_pembayaranBtnMouseEntered

    private void pembayaranBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pembayaranBtnMouseClicked
        pn_pembayaran.setBackground(new Color(143,188,144));

        pn_utama.removeAll();
        pn_utama.add(new MenuTransaksiPembayaran());
        pn_utama.repaint();
        pn_utama.revalidate();
    }//GEN-LAST:event_pembayaranBtnMouseClicked

    private void pn_diagnosaMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_diagnosaMouseExited
        pn_diagnosa.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_pn_diagnosaMouseExited

    private void pn_diagnosaMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_diagnosaMouseEntered
        pn_diagnosa.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_pn_diagnosaMouseEntered

    private void pn_diagnosaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_diagnosaMouseClicked
        pn_layanan.setBackground(new Color(143,188,144));

        pn_utama.removeAll();
        pn_utama.add(new MenuTransaksiMedis());
        pn_utama.repaint();
        pn_utama.revalidate();
    }//GEN-LAST:event_pn_diagnosaMouseClicked

    private void diagnosaBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_diagnosaBtnMouseExited
        pn_diagnosa.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_diagnosaBtnMouseExited

    private void diagnosaBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_diagnosaBtnMouseEntered
        pn_diagnosa.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_diagnosaBtnMouseEntered

    private void diagnosaBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_diagnosaBtnMouseClicked
        pn_diagnosa.setBackground(new Color(143,188,144));

        pn_utama.removeAll();
        pn_utama.add(new MenuTransaksiMedis());
        pn_utama.repaint();
        pn_utama.revalidate();
    }//GEN-LAST:event_diagnosaBtnMouseClicked

    private void pn_layananMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_layananMouseExited
        pn_layanan.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_pn_layananMouseExited

    private void pn_layananMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_layananMouseEntered
        pn_layanan.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_pn_layananMouseEntered

    private void pn_layananMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_layananMouseClicked
        pn_layanan.setBackground(new Color(143,188,144));

        pn_utama.removeAll();
        pn_utama.add(new MenuDataLayanan());
        pn_utama.repaint();
        pn_utama.revalidate();
    }//GEN-LAST:event_pn_layananMouseClicked

    private void layananBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_layananBtnMouseExited
        pn_layanan.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_layananBtnMouseExited

    private void layananBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_layananBtnMouseEntered
        pn_layanan.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_layananBtnMouseEntered

    private void layananBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_layananBtnMouseClicked
        pn_layanan.setBackground(new Color(143,188,144));

        pn_utama.removeAll();
        pn_utama.add(new MenuDataLayanan());
        pn_utama.repaint();
        pn_utama.revalidate();
    }//GEN-LAST:event_layananBtnMouseClicked

    private void pn_dokterhewanMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_dokterhewanMouseExited
        pn_dokterhewan.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_pn_dokterhewanMouseExited

    private void pn_dokterhewanMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_dokterhewanMouseEntered
        pn_dokterhewan.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_pn_dokterhewanMouseEntered

    private void dokter_hewanBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dokter_hewanBtnMouseExited
        pn_dokterhewan.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_dokter_hewanBtnMouseExited

    private void dokter_hewanBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dokter_hewanBtnMouseEntered
        pn_dokterhewan.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_dokter_hewanBtnMouseEntered

    private void dokter_hewanBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dokter_hewanBtnMouseClicked
        pn_dokterhewan.setBackground(new Color(143,188,144));

        pn_utama.removeAll();
        pn_utama.add(new MenuDataDokter());
        pn_utama.repaint();
        pn_utama.revalidate();
    }//GEN-LAST:event_dokter_hewanBtnMouseClicked

    private void pn_hewanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_hewanMouseClicked
        pn_hewan.setBackground(new Color(143,188,144));

        pn_utama.removeAll();
        pn_utama.add(new MenuDataHewan());
        pn_utama.repaint();
        pn_utama.revalidate();
    }//GEN-LAST:event_pn_hewanMouseClicked

    private void hewanBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_hewanBtnMouseExited
        pn_hewan.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_hewanBtnMouseExited

    private void hewanBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_hewanBtnMouseEntered
        pn_hewan.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_hewanBtnMouseEntered

    private void hewanBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_hewanBtnMouseClicked
        pn_hewan.setBackground(new Color(143,188,144));

        pn_utama.removeAll();
        pn_utama.add(new MenuDataHewan());
        pn_utama.repaint();
        pn_utama.revalidate();
    }//GEN-LAST:event_hewanBtnMouseClicked

    private void pn_pmlkhewanMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_pmlkhewanMouseExited
        pn_pmlkhewan.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_pn_pmlkhewanMouseExited

    private void pn_pmlkhewanMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_pmlkhewanMouseEntered
        pn_pmlkhewan.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_pn_pmlkhewanMouseEntered

    private void pn_pmlkhewanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_pmlkhewanMouseClicked
        pn_pmlkhewan.setBackground(new Color(143,188,144));

        pn_utama.removeAll();
        pn_utama.add(new MenuDataPemilik());
        pn_utama.repaint();
        pn_utama.revalidate();
    }//GEN-LAST:event_pn_pmlkhewanMouseClicked

    private void pemilikhewanBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pemilikhewanBtnMouseExited
        pn_pmlkhewan.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_pemilikhewanBtnMouseExited

    private void pemilikhewanBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pemilikhewanBtnMouseEntered
        pn_pmlkhewan.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_pemilikhewanBtnMouseEntered

    private void pemilikhewanBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pemilikhewanBtnMouseClicked
        pn_pmlkhewan.setBackground(new Color(143,188,144));

        pn_utama.removeAll();
        pn_utama.add(new MenuDataPemilik());
        pn_utama.repaint();
        pn_utama.revalidate();
    }//GEN-LAST:event_pemilikhewanBtnMouseClicked

    private void pemilikhewanBtnMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pemilikhewanBtnMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_pemilikhewanBtnMousePressed

    private void menuBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuBtnActionPerformed
    int position = this.pn_menu.getX();

    if (position < 0) {
        // Panel sedang tersembunyi → geser ke kanan untuk tampil
        Animacion.Animacion.mover_derecha(-250, 0, 1, 1, pn_menu);
    } else {
        // Panel sedang terlihat → geser ke kiri untuk sembunyikan
        Animacion.Animacion.mover_izquierda(0, -250, 1, 1, pn_menu);
    }
    }//GEN-LAST:event_menuBtnActionPerformed

    private void berandaBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_berandaBtnMouseClicked
    pn_beranda.setBackground(new Color(143,188,144));

    pn_utama.removeAll();
    pn_utama.add(new Beranda());
    pn_utama.repaint();
    pn_utama.revalidate();
    }//GEN-LAST:event_berandaBtnMouseClicked

    private void berandaBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_berandaBtnMouseEntered
    pn_beranda.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_berandaBtnMouseEntered

    private void berandaBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_berandaBtnMouseExited
    pn_beranda.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_berandaBtnMouseExited

    private void pn_berandaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_berandaMouseClicked
    pn_beranda.setBackground(new Color(143,188,144));

    pn_utama.removeAll();
    pn_utama.add(new Beranda());
    pn_utama.repaint();
    pn_utama.revalidate();
    }//GEN-LAST:event_pn_berandaMouseClicked

    private void pn_berandaMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_berandaMouseEntered
    pn_beranda.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_pn_berandaMouseEntered

    private void pn_berandaMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_berandaMouseExited
    pn_beranda.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_pn_berandaMouseExited

    private void pn_hewanMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_hewanMouseEntered
    pn_hewan.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_pn_hewanMouseEntered

    private void pn_hewanMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_hewanMouseExited
    pn_hewan.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_pn_hewanMouseExited

    private void karyawanBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_karyawanBtnMouseClicked
    pn_karyawan.setBackground(new Color(143,188,144));

    pn_utama.removeAll();
    pn_utama.add(new MenuDataKaryawan());
    pn_utama.repaint();
    pn_utama.revalidate();
    }//GEN-LAST:event_karyawanBtnMouseClicked

    private void karyawanBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_karyawanBtnMouseEntered
    pn_karyawan.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_karyawanBtnMouseEntered

    private void karyawanBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_karyawanBtnMouseExited
    pn_karyawan.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_karyawanBtnMouseExited

    private void pn_karyawanMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_karyawanMouseEntered
    pn_karyawan.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_pn_karyawanMouseEntered

    private void pn_karyawanMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_karyawanMouseExited
    pn_karyawan.setBackground(new Color(0,102,102));    
    }//GEN-LAST:event_pn_karyawanMouseExited

    private void laporan5BtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_laporan5BtnMouseClicked
    pn_laporan5.setBackground(new Color(143,188,144));

    pn_utama.removeAll();
    pn_utama.add(new MenuLaporanPresensi());
    pn_utama.repaint();
    pn_utama.revalidate();
    }//GEN-LAST:event_laporan5BtnMouseClicked

    private void laporan5BtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_laporan5BtnMouseEntered
    pn_laporan5.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_laporan5BtnMouseEntered

    private void laporan5BtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_laporan5BtnMouseExited
    pn_laporan5.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_laporan5BtnMouseExited

    private void pn_laporan5MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_laporan5MouseEntered
    pn_laporan5.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_pn_laporan5MouseEntered

    private void pn_laporan5MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_laporan5MouseExited
    pn_laporan5.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_pn_laporan5MouseExited

    private void presensiBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_presensiBtnMouseClicked
    pn_presensi.setBackground(new Color(143,188,144));

    pn_utama.removeAll();
    pn_utama.add(new MenuPresensi());
    pn_utama.repaint();
    pn_utama.revalidate();
    }//GEN-LAST:event_presensiBtnMouseClicked

    private void presensiBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_presensiBtnMouseEntered
    pn_presensi.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_presensiBtnMouseEntered

    private void presensiBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_presensiBtnMouseExited
    pn_presensi.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_presensiBtnMouseExited

    private void pn_presensiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_presensiMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_pn_presensiMouseClicked

    private void pn_presensiMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_presensiMouseEntered
    pn_presensi.setBackground(new Color(153,242,200));
    }//GEN-LAST:event_pn_presensiMouseEntered

    private void pn_presensiMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_presensiMouseExited
    pn_presensi.setBackground(new Color(0,102,102));
    }//GEN-LAST:event_pn_presensiMouseExited

    

    public static void main(String args[]) {


        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Home().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel berandaBtn;
    private javax.swing.JLabel close;
    private javax.swing.JLabel diagnosaBtn;
    private javax.swing.JLabel dokter_hewanBtn;
    private javax.swing.JLabel fullscreen;
    private javax.swing.JLabel hewanBtn;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel karyawanBtn;
    private javax.swing.JLabel laporan;
    private javax.swing.JLabel laporan1Btn;
    private javax.swing.JLabel laporan2Btn;
    private javax.swing.JLabel laporan3Btn;
    private javax.swing.JLabel laporan4Btn;
    private javax.swing.JLabel laporan5Btn;
    private javax.swing.JLabel layananBtn;
    private javax.swing.JLabel logo;
    private javax.swing.JLabel masterdata;
    private javax.swing.JLabel mastertransaksi;
    private javax.swing.JButton menuBtn;
    private javax.swing.JLabel minimize;
    private javax.swing.JLabel nama_logo;
    private javax.swing.JLabel namalogo2;
    private javax.swing.JLabel pembayaranBtn;
    private javax.swing.JLabel pemilikhewanBtn;
    private javax.swing.JPanel pn_beranda;
    private javax.swing.JPanel pn_close;
    private javax.swing.JPanel pn_dasar;
    private javax.swing.JPanel pn_diagnosa;
    private javax.swing.JPanel pn_dokterhewan;
    private javax.swing.JPanel pn_hewan;
    private javax.swing.JPanel pn_kanan;
    private javax.swing.JPanel pn_karyawan;
    private javax.swing.JPanel pn_kiri;
    private loginandsignup.Menu pn_kiri1;
    private javax.swing.JPanel pn_laporan1;
    private javax.swing.JPanel pn_laporan2;
    private javax.swing.JPanel pn_laporan3;
    private javax.swing.JPanel pn_laporan4;
    private javax.swing.JPanel pn_laporan5;
    private javax.swing.JPanel pn_layanan;
    private loginandsignup.Menu2 pn_menu;
    private javax.swing.JPanel pn_minimize;
    private javax.swing.JPanel pn_pembayaran;
    private javax.swing.JPanel pn_pmlkhewan;
    private javax.swing.JPanel pn_presensi;
    private javax.swing.JPanel pn_restore;
    private javax.swing.JPanel pn_utama;
    private javax.swing.JLabel presensiBtn;
    private javax.swing.JLabel restore;
    // End of variables declaration//GEN-END:variables
}