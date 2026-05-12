/*
 * FormRawatInap.java - Versi tampilan modern
 * Logika database tidak diubah, hanya GUI yang dipercantik
 */
package view;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import koneksi.koneksi;
import java.sql.*;

public class FormRawatInap extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = 
        java.util.logging.Logger.getLogger(FormRawatInap.class.getName());

    public FormRawatInap() {
        initComponents();
        applyModernStyle();
        loadPasien();
        loadDokter();
        loadKamar();
        tampilData();
    }

    private void applyModernStyle() {
        // Panel utama
        getContentPane().setBackground(new Color(245, 247, 250));
        
        // Header
        panelHeader.setBackground(new Color(26, 107, 181));
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setForeground(Color.WHITE);
        lblSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSubtitle.setForeground(new Color(200, 225, 255));
        
        // Panel form
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 225, 235)),
            BorderFactory.createEmptyBorder(16, 16, 16, 16)
        ));
        
        // Labels
        Font labelFont = new Font("Segoe UI", Font.PLAIN, 13);
        Color labelColor = new Color(60, 70, 90);
        lblPasien.setFont(labelFont);
        lblPasien.setForeground(labelColor);
        lblDokter.setFont(labelFont);
        lblDokter.setForeground(labelColor);
        lblKamar.setFont(labelFont);
        lblKamar.setForeground(labelColor);
        lblTglMasuk.setFont(labelFont);
        lblTglMasuk.setForeground(labelColor);
        lblTglKeluar.setFont(labelFont);
        lblTglKeluar.setForeground(labelColor);
        
        // Combo boxes
        styleComboBox(cmbPasien);
        styleComboBox(cmbDokter);
        styleComboBox(cmbKamar);
        
        // Text fields
        styleTextField(txtTanggalMasuk);
        styleTextField(txtTanggalKeluar);
        
        // Button
        btnSimpan.setBackground(new Color(26, 107, 181));
        btnSimpan.setForeground(Color.WHITE);
        btnSimpan.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnSimpan.setBorderPainted(false);
        btnSimpan.setFocusPainted(false);
        btnSimpan.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSimpan.setPreferredSize(new Dimension(100, 34));
        
        // Table
        tblRawat.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblRawat.setRowHeight(28);
        tblRawat.setShowGrid(false);
        tblRawat.setIntercellSpacing(new Dimension(0, 0));
        tblRawat.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tblRawat.getTableHeader().setBackground(new Color(240, 243, 248));
        tblRawat.getTableHeader().setForeground(new Color(60, 70, 90));
        tblRawat.setSelectionBackground(new Color(230, 241, 251));
        tblRawat.setSelectionForeground(new Color(30, 40, 60));
        
        jScrollPane1.setBorder(BorderFactory.createLineBorder(new Color(220, 225, 235)));
    }
    
    private void styleComboBox(JComboBox<String> cmb) {
        cmb.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        cmb.setBackground(Color.WHITE);
        cmb.setForeground(new Color(30, 40, 60));
        cmb.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 210, 225)),
            BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
    }
    
    private void styleTextField(JTextField txt) {
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txt.setForeground(new Color(30, 40, 60));
        txt.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 210, 225)),
            BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
    }

    private void tampilData() {
        try {
            Connection conn = koneksi.getConnection();
            String sql = "SELECT * FROM rawat_inap";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("ID");
            model.addColumn("Pasien");
            model.addColumn("Dokter");
            model.addColumn("Kamar");
            model.addColumn("Masuk");
            model.addColumn("Keluar");

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id_rawat"),
                    rs.getInt("id_pasien"),
                    rs.getInt("id_dokter"),
                    rs.getInt("id_kamar"),
                    rs.getString("tanggal_masuk"),
                    rs.getString("tanggal_keluar")
                });
            }
            tblRawat.setModel(model);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    private void loadPasien() {
        try {
            Connection conn = koneksi.getConnection();
            String sql = "SELECT * FROM pasien";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            cmbPasien.removeAllItems();
            while (rs.next()) {
                cmbPasien.addItem(rs.getInt("id_pasien") + " - " + rs.getString("nama"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
    
    private void loadDokter() {
        try {
            Connection conn = koneksi.getConnection();
            String sql = "SELECT * FROM dokter";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            cmbDokter.removeAllItems();
            while (rs.next()) {
                cmbDokter.addItem(rs.getInt("id_dokter") + " - " + rs.getString("nama_dokter"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
    
    private void loadKamar() {
        try {
            Connection conn = koneksi.getConnection();
            String sql = "SELECT * FROM kamar WHERE status='available'";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            cmbKamar.removeAllItems();
            while (rs.next()) {
                cmbKamar.addItem(rs.getInt("id_kamar") + " - " + rs.getString("nama_kamar"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelHeader = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        panelForm = new javax.swing.JPanel();
        lblPasien = new javax.swing.JLabel();
        lblDokter = new javax.swing.JLabel();
        lblKamar = new javax.swing.JLabel();
        lblTglMasuk = new javax.swing.JLabel();
        lblTglKeluar = new javax.swing.JLabel();
        cmbPasien = new javax.swing.JComboBox<>();
        cmbDokter = new javax.swing.JComboBox<>();
        cmbKamar = new javax.swing.JComboBox<>();
        txtTanggalMasuk = new javax.swing.JTextField();
        txtTanggalKeluar = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblRawat = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Form Rawat Inap - RSUD Cibinong");
        setResizable(false);

        // ── Header ────────────────────────────────────────────────────────
        panelHeader.setBackground(new java.awt.Color(26, 107, 181));
        lblTitle.setText("Form Rawat Inap");
        lblSubtitle.setText("Pendaftaran pasien rawat inap");

        javax.swing.GroupLayout panelHeaderLayout = new javax.swing.GroupLayout(panelHeader);
        panelHeader.setLayout(panelHeaderLayout);
        panelHeaderLayout.setHorizontalGroup(
            panelHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelHeaderLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitle)
                    .addComponent(lblSubtitle))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelHeaderLayout.setVerticalGroup(
            panelHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelHeaderLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblTitle)
                .addGap(4, 4, 4)
                .addComponent(lblSubtitle)
                .addGap(14, 14, 14))
        );

        // ── Panel Form ────────────────────────────────────────────────────
        panelForm.setBackground(new java.awt.Color(255, 255, 255));
        
        lblPasien.setText("Pasien");
        lblDokter.setText("Dokter");
        lblKamar.setText("Kamar");
        lblTglMasuk.setText("Tanggal Masuk");
        lblTglKeluar.setText("Tanggal Keluar");

        cmbPasien.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pilih Pasien" }));
        cmbDokter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pilih Dokter" }));
        cmbKamar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pilih Kamar" }));
        
        txtTanggalMasuk.setText("YYYY-MM-DD");
        txtTanggalKeluar.setText("YYYY-MM-DD");
        
        btnSimpan.setText("Simpan Data");
        btnSimpan.addActionListener(this::btnSimpanActionPerformed);

        javax.swing.GroupLayout panelFormLayout = new javax.swing.GroupLayout(panelForm);
        panelForm.setLayout(panelFormLayout);
        panelFormLayout.setHorizontalGroup(
            panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFormLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblPasien)
                    .addComponent(lblDokter)
                    .addComponent(lblKamar)
                    .addComponent(lblTglMasuk)
                    .addComponent(lblTglKeluar))
                .addGap(20, 20, 20)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(cmbPasien, 0, 240, Short.MAX_VALUE)
                    .addComponent(cmbDokter, 0, 240, Short.MAX_VALUE)
                    .addComponent(cmbKamar, 0, 240, Short.MAX_VALUE)
                    .addComponent(txtTanggalMasuk)
                    .addComponent(txtTanggalKeluar))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(panelFormLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(btnSimpan)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelFormLayout.setVerticalGroup(
            panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFormLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPasien)
                    .addComponent(cmbPasien, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDokter)
                    .addComponent(cmbDokter, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKamar)
                    .addComponent(cmbKamar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTglMasuk)
                    .addComponent(txtTanggalMasuk, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTglKeluar)
                    .addComponent(txtTanggalKeluar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16)
                .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        // ── Table ─────────────────────────────────────────────────────────
        tblRawat.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] { "ID", "Pasien", "Dokter", "Kamar", "Masuk", "Keluar" }
        ) {
            boolean[] canEdit = new boolean [] { false, false, false, false, false, false };
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblRawat);

        // ── Main Layout ───────────────────────────────────────────────────
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(panelForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 480, Short.MAX_VALUE)
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelForm, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 350, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        try {
            Connection conn = koneksi.getConnection();

            int idPasien = Integer.parseInt(cmbPasien.getSelectedItem().toString().split(" - ")[0]);
            int idDokter = Integer.parseInt(cmbDokter.getSelectedItem().toString().split(" - ")[0]);
            int idKamar = Integer.parseInt(cmbKamar.getSelectedItem().toString().split(" - ")[0]);

            String sql = "INSERT INTO rawat_inap (id_pasien, id_dokter, id_kamar, tanggal_masuk, tanggal_keluar) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idPasien);
            ps.setInt(2, idDokter);
            ps.setInt(3, idKamar);
            ps.setString(4, txtTanggalMasuk.getText());
            ps.setString(5, txtTanggalKeluar.getText());

            ps.executeUpdate();

            String updateKamar = "UPDATE kamar SET status='occupied' WHERE id_kamar=?";
            PreparedStatement ps2 = conn.prepareStatement(updateKamar);
            ps2.setInt(1, idKamar);
            ps2.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data rawat inap berhasil disimpan!");

            tampilData();
            loadKamar();
            
        } catch (HeadlessException | NumberFormatException | SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(() -> new FormRawatInap().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSimpan;
    private javax.swing.JComboBox<String> cmbDokter;
    private javax.swing.JComboBox<String> cmbKamar;
    private javax.swing.JComboBox<String> cmbPasien;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDokter;
    private javax.swing.JLabel lblKamar;
    private javax.swing.JLabel lblPasien;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTglKeluar;
    private javax.swing.JLabel lblTglMasuk;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel panelForm;
    private javax.swing.JPanel panelHeader;
    private javax.swing.JTable tblRawat;
    private javax.swing.JTextField txtTanggalKeluar;
    private javax.swing.JTextField txtTanggalMasuk;
    // End of variables declaration//GEN-END:variables
}
