/*
 * MenuUtama.java - Versi kompatibel Netbeans Form Editor
 */
package view;

import view.FormPasien;
import view.FormDokter;
import view.FormKamar;
import view.FormRawatInap;
import java.awt.*;
import javax.swing.*;

public class MenuUtama extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger =
        java.util.logging.Logger.getLogger(MenuUtama.class.getName());

    public MenuUtama() {
        initComponents();
        styleComponents();
    }

    private void styleComponents() {
        // ── Header panel ──────────────────────────────────────────────────
        panelHeader.setBackground(new Color(26, 107, 181));

        // Load logo RSUD Cibinong dari resource
        try {
            java.net.URL logoUrl = getClass().getResource("/resource/logo rsud cibinong.jpg");
            if (logoUrl != null) {
                ImageIcon logoIcon = new ImageIcon(logoUrl);
                Image logoImg = logoIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
                lblPlus.setIcon(new ImageIcon(logoImg));
                lblPlus.setText("");
            } else {
                lblPlus.setFont(new Font("Segoe UI", Font.BOLD, 26));
                lblPlus.setForeground(new Color(26, 107, 181));
            }
        } catch (Exception e) {
            lblPlus.setFont(new Font("Segoe UI", Font.BOLD, 26));
            lblPlus.setForeground(new Color(26, 107, 181));
        }
        lblPlus.setBackground(Color.WHITE);
        lblPlus.setOpaque(true);

        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblJudul.setForeground(Color.WHITE);

        lblSubJudul.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblSubJudul.setForeground(new Color(200, 225, 255));

        // ── Panel body ────────────────────────────────────────────────────
        panelBody.setBackground(new Color(245, 247, 250));

        lblSambutan.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSambutan.setForeground(new Color(100, 110, 130));

        // ── Kartu-kartu menu ──────────────────────────────────────────────
        styleCard(panelPasien,    lblIkonPasien,    lblNamaPasien,    lblDescPasien,    new Color(230, 241, 251));
        styleCard(panelDokter,    lblIkonDokter,    lblNamaDokter,    lblDescDokter,    new Color(225, 245, 238));
        styleCard(panelKamar,     lblIkonKamar,     lblNamaKamar,     lblDescKamar,     new Color(238, 237, 254));
        styleCard(panelRawatInap, lblIkonRawatInap, lblNamaRawatInap, lblDescRawatInap, new Color(250, 238, 218));
        styleCard(panelPembayaran,lblIkonPembayaran,lblNamaPembayaran,lblDescPembayaran,new Color(234, 243, 222));

        // Nama & deskripsi label
        setLabelStyle(lblNamaPasien,     "Pasien",                     true);
        setLabelStyle(lblDescPasien,     "Kelola data pasien",         false);
        setLabelStyle(lblNamaDokter,     "Dokter",                     true);
        setLabelStyle(lblDescDokter,     "Kelola data dokter",         false);
        setLabelStyle(lblNamaKamar,      "Kamar",                      true);
        setLabelStyle(lblDescKamar,      "Kelola data kamar",          false);
        setLabelStyle(lblNamaRawatInap,  "Rawat Inap",                 true);
        setLabelStyle(lblDescRawatInap,  "Formulir rawat inap",        false);
        setLabelStyle(lblNamaPembayaran, "Pembayaran",                 true);
        setLabelStyle(lblDescPembayaran, "Proses transaksi pembayaran",false);

        // Ikon
        lblIkonPasien.setText("P");
        lblIkonDokter.setText("D");
        lblIkonKamar.setText("K");
        lblIkonRawatInap.setText("R");
        lblIkonPembayaran.setText("$");

        // Tombol styling
        styleButton(btnPasien,     new Color(26, 107, 181));
        styleButton(btnDokter,     new Color(15, 110, 86));
        styleButton(btnKamar,      new Color(83, 74, 183));
        styleButton(btnRawatInap,  new Color(133, 79, 11));
        styleButton(btnPembayaran, new Color(59, 109, 17));

        // ── Status bar ────────────────────────────────────────────────────
        panelStatus.setBackground(new Color(235, 239, 245));
        panelStatus.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(210, 215, 225)));
        lblStatus.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblStatus.setForeground(new Color(15, 110, 86));
        lblVersi.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblVersi.setForeground(new Color(130, 140, 160));
        lblUser.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblUser.setForeground(new Color(130, 140, 160));
    }

    private void styleCard(JPanel panel, JLabel ikon, JLabel nama, JLabel desc, Color ikonBg) {
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createLineBorder(new Color(221, 226, 236)));

        ikon.setBackground(ikonBg);
        ikon.setOpaque(true);
        ikon.setFont(new Font("Segoe UI", Font.BOLD, 14));
        ikon.setForeground(new Color(60, 70, 100));
        ikon.setHorizontalAlignment(SwingConstants.CENTER);

        // Hover effect
        panel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                panel.setBackground(new Color(248, 250, 255));
                panel.setBorder(BorderFactory.createLineBorder(new Color(26, 107, 181)));
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                panel.setBackground(Color.WHITE);
                panel.setBorder(BorderFactory.createLineBorder(new Color(221, 226, 236)));
            }
        });
    }

    private void setLabelStyle(JLabel lbl, String text, boolean isBold) {
        lbl.setText(text);
        lbl.setFont(new Font("Segoe UI", isBold ? Font.BOLD : Font.PLAIN, isBold ? 13 : 11));
        lbl.setForeground(isBold ? new Color(30, 40, 60) : new Color(120, 130, 150));
        lbl.setBackground(Color.WHITE);
    }

    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btn.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelHeader = new javax.swing.JPanel();
        lblPlus = new javax.swing.JLabel();
        lblJudul = new javax.swing.JLabel();
        lblSubJudul = new javax.swing.JLabel();
        panelBody = new javax.swing.JPanel();
        lblSambutan = new javax.swing.JLabel();
        panelPasien = new javax.swing.JPanel();
        lblIkonPasien = new javax.swing.JLabel();
        lblNamaPasien = new javax.swing.JLabel();
        lblDescPasien = new javax.swing.JLabel();
        btnPasien = new javax.swing.JButton();
        panelDokter = new javax.swing.JPanel();
        lblIkonDokter = new javax.swing.JLabel();
        lblNamaDokter = new javax.swing.JLabel();
        lblDescDokter = new javax.swing.JLabel();
        btnDokter = new javax.swing.JButton();
        panelKamar = new javax.swing.JPanel();
        lblIkonKamar = new javax.swing.JLabel();
        lblNamaKamar = new javax.swing.JLabel();
        lblDescKamar = new javax.swing.JLabel();
        btnKamar = new javax.swing.JButton();
        panelRawatInap = new javax.swing.JPanel();
        lblIkonRawatInap = new javax.swing.JLabel();
        lblNamaRawatInap = new javax.swing.JLabel();
        lblDescRawatInap = new javax.swing.JLabel();
        btnRawatInap = new javax.swing.JButton();
        panelPembayaran = new javax.swing.JPanel();
        lblIkonPembayaran = new javax.swing.JLabel();
        lblNamaPembayaran = new javax.swing.JLabel();
        lblDescPembayaran = new javax.swing.JLabel();
        btnPembayaran = new javax.swing.JButton();
        panelStatus = new javax.swing.JPanel();
        lblStatus = new javax.swing.JLabel();
        lblVersi = new javax.swing.JLabel();
        lblUser = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("RSUD Cibinong - Sistem Informasi");
        setResizable(false);

        // Header
        panelHeader.setPreferredSize(new java.awt.Dimension(700, 80));
        panelHeader.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 16, 14));

        lblPlus.setText("");
        lblPlus.setPreferredSize(new java.awt.Dimension(50, 50));
        lblPlus.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        panelHeader.add(lblPlus);

        javax.swing.JPanel pnlHeaderText = new javax.swing.JPanel();
        pnlHeaderText.setOpaque(false);
        pnlHeaderText.setLayout(new java.awt.GridLayout(2, 1));
        lblJudul.setText("RSUD Cibinong");
        lblSubJudul.setText("Sistem Informasi Manajemen Rumah Sakit");
        pnlHeaderText.add(lblJudul);
        pnlHeaderText.add(lblSubJudul);
        panelHeader.add(pnlHeaderText);

        // Body
        panelBody.setLayout(new javax.swing.BoxLayout(panelBody, javax.swing.BoxLayout.Y_AXIS));
        panelBody.setBorder(BorderFactory.createEmptyBorder(14, 20, 10, 20));

        lblSambutan.setText("Selamat datang, pilih menu di bawah ini");
        lblSambutan.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        panelBody.add(lblSambutan);

        // Grid 2 kolom
        javax.swing.JPanel gridPanel = new javax.swing.JPanel(new java.awt.GridLayout(3, 2, 12, 12));
        gridPanel.setOpaque(false);

        // Kartu Pasien
        panelPasien.setLayout(new java.awt.BorderLayout(8, 0));
        panelPasien.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelPasien.setPreferredSize(new java.awt.Dimension(310, 66));
        lblIkonPasien.setPreferredSize(new java.awt.Dimension(40, 40));
        javax.swing.JPanel txtPasien = new javax.swing.JPanel(new java.awt.GridLayout(2,1));
        txtPasien.setOpaque(false);
        txtPasien.add(lblNamaPasien);
        txtPasien.add(lblDescPasien);
        btnPasien.setText("Buka");
        btnPasien.setPreferredSize(new java.awt.Dimension(60, 30));
        btnPasien.addActionListener(this::btnPasienActionPerformed);
        panelPasien.add(lblIkonPasien, java.awt.BorderLayout.WEST);
        panelPasien.add(txtPasien, java.awt.BorderLayout.CENTER);
        panelPasien.add(btnPasien, java.awt.BorderLayout.EAST);
        gridPanel.add(panelPasien);

        // Kartu Dokter
        panelDokter.setLayout(new java.awt.BorderLayout(8, 0));
        panelDokter.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        lblIkonDokter.setPreferredSize(new java.awt.Dimension(40, 40));
        javax.swing.JPanel txtDokter = new javax.swing.JPanel(new java.awt.GridLayout(2,1));
        txtDokter.setOpaque(false);
        txtDokter.add(lblNamaDokter);
        txtDokter.add(lblDescDokter);
        btnDokter.setText("Buka");
        btnDokter.setPreferredSize(new java.awt.Dimension(60, 30));
        btnDokter.addActionListener(this::btnDokterActionPerformed);
        panelDokter.add(lblIkonDokter, java.awt.BorderLayout.WEST);
        panelDokter.add(txtDokter, java.awt.BorderLayout.CENTER);
        panelDokter.add(btnDokter, java.awt.BorderLayout.EAST);
        gridPanel.add(panelDokter);

        // Kartu Kamar
        panelKamar.setLayout(new java.awt.BorderLayout(8, 0));
        panelKamar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        lblIkonKamar.setPreferredSize(new java.awt.Dimension(40, 40));
        javax.swing.JPanel txtKamar = new javax.swing.JPanel(new java.awt.GridLayout(2,1));
        txtKamar.setOpaque(false);
        txtKamar.add(lblNamaKamar);
        txtKamar.add(lblDescKamar);
        btnKamar.setText("Buka");
        btnKamar.setPreferredSize(new java.awt.Dimension(60, 30));
        btnKamar.addActionListener(this::btnKamarActionPerformed);
        panelKamar.add(lblIkonKamar, java.awt.BorderLayout.WEST);
        panelKamar.add(txtKamar, java.awt.BorderLayout.CENTER);
        panelKamar.add(btnKamar, java.awt.BorderLayout.EAST);
        gridPanel.add(panelKamar);

        // Kartu Rawat Inap
        panelRawatInap.setLayout(new java.awt.BorderLayout(8, 0));
        panelRawatInap.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        lblIkonRawatInap.setPreferredSize(new java.awt.Dimension(40, 40));
        javax.swing.JPanel txtRawat = new javax.swing.JPanel(new java.awt.GridLayout(2,1));
        txtRawat.setOpaque(false);
        txtRawat.add(lblNamaRawatInap);
        txtRawat.add(lblDescRawatInap);
        btnRawatInap.setText("Buka");
        btnRawatInap.setPreferredSize(new java.awt.Dimension(60, 30));
        btnRawatInap.addActionListener(this::btnRawatInapActionPerformed);
        panelRawatInap.add(lblIkonRawatInap, java.awt.BorderLayout.WEST);
        panelRawatInap.add(txtRawat, java.awt.BorderLayout.CENTER);
        panelRawatInap.add(btnRawatInap, java.awt.BorderLayout.EAST);
        gridPanel.add(panelRawatInap);

        // Kartu Pembayaran (span 2 kolom — tambah panel wrapper)
        panelPembayaran.setLayout(new java.awt.BorderLayout(8, 0));
        panelPembayaran.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        lblIkonPembayaran.setPreferredSize(new java.awt.Dimension(40, 40));
        javax.swing.JPanel txtBayar = new javax.swing.JPanel(new java.awt.GridLayout(2,1));
        txtBayar.setOpaque(false);
        txtBayar.add(lblNamaPembayaran);
        txtBayar.add(lblDescPembayaran);
        btnPembayaran.setText("Buka");
        btnPembayaran.setPreferredSize(new java.awt.Dimension(60, 30));
        btnPembayaran.addActionListener(this::btnPembayaranActionPerformed);
        panelPembayaran.add(lblIkonPembayaran, java.awt.BorderLayout.WEST);
        panelPembayaran.add(txtBayar, java.awt.BorderLayout.CENTER);
        panelPembayaran.add(btnPembayaran, java.awt.BorderLayout.EAST);
        gridPanel.add(panelPembayaran);

        // Placeholder kosong untuk slot ke-6
        javax.swing.JPanel placeholder = new javax.swing.JPanel();
        placeholder.setOpaque(false);
        gridPanel.add(placeholder);

        panelBody.add(gridPanel);

        // Status bar
        panelStatus.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 14, 6));
        panelStatus.setPreferredSize(new java.awt.Dimension(700, 32));
        lblStatus.setText("● Sistem Aktif");
        lblVersi.setText("| Versi 1.0.0");
        lblUser.setText("| Pengguna: Admin");
        panelStatus.add(lblStatus);
        panelStatus.add(lblVersi);
        panelStatus.add(lblUser);

        // Susun ke frame
        setLayout(new java.awt.BorderLayout());
        add(panelHeader, java.awt.BorderLayout.NORTH);
        add(panelBody, java.awt.BorderLayout.CENTER);
        add(panelStatus, java.awt.BorderLayout.SOUTH);

        setPreferredSize(new java.awt.Dimension(700, 480));
        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnPasienActionPerformed(java.awt.event.ActionEvent evt) {
        new FormPasien().setVisible(true);
    }

    private void btnDokterActionPerformed(java.awt.event.ActionEvent evt) {
        new FormDokter().setVisible(true);
    }

    private void btnKamarActionPerformed(java.awt.event.ActionEvent evt) {
        new FormKamar().setVisible(true);
    }

    private void btnRawatInapActionPerformed(java.awt.event.ActionEvent evt) {
        new FormRawatInap().setVisible(true);
    }

    private void btnPembayaranActionPerformed(java.awt.event.ActionEvent evt) {
        new FormPembayaran().setVisible(true);
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info :
                    javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(() -> new MenuUtama().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDokter;
    private javax.swing.JButton btnKamar;
    private javax.swing.JButton btnPasien;
    private javax.swing.JButton btnPembayaran;
    private javax.swing.JButton btnRawatInap;
    private javax.swing.JLabel lblDescDokter;
    private javax.swing.JLabel lblDescKamar;
    private javax.swing.JLabel lblDescPasien;
    private javax.swing.JLabel lblDescPembayaran;
    private javax.swing.JLabel lblDescRawatInap;
    private javax.swing.JLabel lblIkonDokter;
    private javax.swing.JLabel lblIkonKamar;
    private javax.swing.JLabel lblIkonPasien;
    private javax.swing.JLabel lblIkonPembayaran;
    private javax.swing.JLabel lblIkonRawatInap;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblNamaDokter;
    private javax.swing.JLabel lblNamaKamar;
    private javax.swing.JLabel lblNamaPasien;
    private javax.swing.JLabel lblNamaPembayaran;
    private javax.swing.JLabel lblNamaRawatInap;
    private javax.swing.JLabel lblPlus;
    private javax.swing.JLabel lblSambutan;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblSubJudul;
    private javax.swing.JLabel lblUser;
    private javax.swing.JLabel lblVersi;
    private javax.swing.JPanel panelBody;
    private javax.swing.JPanel panelDokter;
    private javax.swing.JPanel panelHeader;
    private javax.swing.JPanel panelKamar;
    private javax.swing.JPanel panelPasien;
    private javax.swing.JPanel panelPembayaran;
    private javax.swing.JPanel panelRawatInap;
    private javax.swing.JPanel panelStatus;
    // End of variables declaration//GEN-END:variables
}