/*
 * FormPembayaran.java - Versi tampilan modern
 * Logika database tidak diubah, hanya GUI yang dipercantik
 */
package view;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import koneksi.koneksi;
import java.sql.*;
import java.text.NumberFormat;
import java.util.Locale;

public class FormPembayaran extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = 
        java.util.logging.Logger.getLogger(FormPembayaran.class.getName());

    public FormPembayaran() {
        initComponents();
        applyModernStyle();
        loadRawat();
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
        lblRawat.setFont(labelFont);
        lblRawat.setForeground(labelColor);
        lblLama.setFont(labelFont);
        lblLama.setForeground(labelColor);
        lblTotal.setFont(labelFont);
        lblTotal.setForeground(labelColor);
        
        // Combo box
        styleComboBox(cmbRawat);
        
        // Text fields
        styleTextField(txtLama);
        styleTextField(txtTotal);
        txtLama.setEditable(false);
        txtLama.setBackground(new Color(245, 247, 250));
        txtTotal.setEditable(false);
        txtTotal.setBackground(new Color(245, 247, 250));
        
        // Buttons
        btnHitung.setBackground(new Color(83, 74, 183));
        btnHitung.setForeground(Color.WHITE);
        btnHitung.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnHitung.setBorderPainted(false);
        btnHitung.setFocusPainted(false);
        btnHitung.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnHitung.setPreferredSize(new Dimension(110, 34));
        
        btnSimpan.setBackground(new Color(15, 110, 86));
        btnSimpan.setForeground(Color.WHITE);
        btnSimpan.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnSimpan.setBorderPainted(false);
        btnSimpan.setFocusPainted(false);
        btnSimpan.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSimpan.setPreferredSize(new Dimension(110, 34));
        
        // Table
        tblBayar.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblBayar.setRowHeight(28);
        tblBayar.setShowGrid(false);
        tblBayar.setIntercellSpacing(new Dimension(0, 0));
        tblBayar.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tblBayar.getTableHeader().setBackground(new Color(240, 243, 248));
        tblBayar.getTableHeader().setForeground(new Color(60, 70, 90));
        tblBayar.setSelectionBackground(new Color(230, 241, 251));
        tblBayar.setSelectionForeground(new Color(30, 40, 60));
        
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
            String sql = "SELECT * FROM pembayaran";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("ID");
            model.addColumn("Rawat");
            model.addColumn("Lama");
            model.addColumn("Total");

            NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
            
            while (rs.next()) { 
                double totalAsli = rs.getDouble("total_bayar");
                String totalFormatted = nf.format(totalAsli);
                model.addRow(new Object[]{
                    rs.getInt("id_bayar"),
                    rs.getInt("id_rawat"),
                    rs.getInt("lama_inap"),
                    totalFormatted
                });
            }
            tblBayar.setModel(model);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
    
    private void loadRawat() {
        try {
            Connection conn = koneksi.getConnection();
            String sql = "SELECT * FROM rawat_inap";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            cmbRawat.removeAllItems();
            while (rs.next()) {
                cmbRawat.addItem(rs.getInt("id_rawat") + "");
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
        lblRawat = new javax.swing.JLabel();
        lblLama = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        cmbRawat = new javax.swing.JComboBox<>();
        txtLama = new javax.swing.JTextField();
        txtTotal = new javax.swing.JTextField();
        btnHitung = new javax.swing.JButton();
        btnSimpan = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblBayar = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Form Pembayaran - RSUD Cibinong");
        setResizable(false);

        // ── Header ────────────────────────────────────────────────────────
        panelHeader.setBackground(new java.awt.Color(26, 107, 181));
        lblTitle.setText("Form Pembayaran");
        lblSubtitle.setText("Proses pembayaran rawat inap");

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
        
        lblRawat.setText("ID Rawat Inap");
        lblLama.setText("Lama Inap (hari)");
        lblTotal.setText("Total Bayar");

        cmbRawat.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pilih Rawat Inap" }));
        
        txtLama.setEditable(false);
        txtLama.setText("0");
        
        txtTotal.setEditable(false);
        txtTotal.setText("Rp 0");
        
        btnHitung.setText("Hitung Total");
        btnHitung.addActionListener(this::btnHitungActionPerformed);
        
        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(this::btnSimpanActionPerformed);

        javax.swing.GroupLayout panelFormLayout = new javax.swing.GroupLayout(panelForm);
        panelForm.setLayout(panelFormLayout);
        panelFormLayout.setHorizontalGroup(
            panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFormLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblRawat)
                    .addComponent(lblLama)
                    .addComponent(lblTotal))
                .addGap(20, 20, 20)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(cmbRawat, 0, 220, Short.MAX_VALUE)
                    .addComponent(txtLama)
                    .addComponent(txtTotal))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(panelFormLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(btnHitung)
                .addGap(12, 12, 12)
                .addComponent(btnSimpan)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelFormLayout.setVerticalGroup(
            panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFormLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblRawat)
                    .addComponent(cmbRawat, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblLama)
                    .addComponent(txtLama, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTotal)
                    .addComponent(txtTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(panelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnHitung, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        // ── Table ─────────────────────────────────────────────────────────
        tblBayar.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] { "ID", "ID Rawat", "Lama (hari)", "Total Bayar" }
        ) {
            boolean[] canEdit = new boolean [] { false, false, false, false };
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblBayar);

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
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 460, Short.MAX_VALUE)
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelForm, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 320, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnHitungActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHitungActionPerformed
        try {
            Connection conn = koneksi.getConnection();
            int idRawat = Integer.parseInt(cmbRawat.getSelectedItem().toString());

            String sql = "SELECT r.tanggal_masuk, r.tanggal_keluar, k.tarif " +
                         "FROM rawat_inap r JOIN kamar k ON r.id_kamar = k.id_kamar " +
                         "WHERE r.id_rawat=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idRawat);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                java.sql.Date masuk = rs.getDate("tanggal_masuk");
                java.sql.Date keluar = rs.getDate("tanggal_keluar");
                double tarif = rs.getDouble("tarif");

                long selisih = keluar.getTime() - masuk.getTime();
                int lama = (int)(selisih / (1000 * 60 * 60 * 24));
                double total = lama * tarif;

                txtLama.setText(String.valueOf(lama));
                NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
                txtTotal.setText(nf.format(total));
            }
        } catch (NumberFormatException | SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_btnHitungActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        try {
            Connection conn = koneksi.getConnection();
            int idRawat = Integer.parseInt(cmbRawat.getSelectedItem().toString());

            String sql = "INSERT INTO pembayaran (id_rawat, lama_inap, total_bayar) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idRawat);
            ps.setInt(2, Integer.parseInt(txtLama.getText()));
            
            String totalText = txtTotal.getText()
              .replace("Rp", "")
              .replace("\u00a0", "")
              .replace(".", "")
              .replace(",", ".")
              .trim();
            double total = Double.parseDouble(totalText);
            ps.setDouble(3, total);

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Pembayaran berhasil disimpan!");
            tampilData();
            
        } catch (HeadlessException | NumberFormatException | SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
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
        java.awt.EventQueue.invokeLater(() -> new FormPembayaran().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHitung;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JComboBox<String> cmbRawat;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblLama;
    private javax.swing.JLabel lblRawat;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JPanel panelForm;
    private javax.swing.JPanel panelHeader;
    private javax.swing.JTable tblBayar;
    private javax.swing.JTextField txtLama;
    private javax.swing.JTextField txtTotal;
    // End of variables declaration//GEN-END:variables
}
