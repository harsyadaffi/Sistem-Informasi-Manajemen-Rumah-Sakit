/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import java.awt.HeadlessException;
import koneksi.koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class FormDokter extends javax.swing.JFrame {

    private int idDokter;

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(FormDokter.class.getName());

    public FormDokter() {
        initComponents();
        tampilData();
    }

    private void tampilData() {
        try {
            Connection conn = koneksi.getConnection();
            String sql = "SELECT * FROM dokter";
            PreparedStatement ps = conn.prepareStatement(sql);
            java.sql.ResultSet rs = ps.executeQuery();

            javax.swing.table.DefaultTableModel model =
                    new javax.swing.table.DefaultTableModel();
            model.addColumn("ID");
            model.addColumn("Nama Dokter");
            model.addColumn("Spesialis");

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id_dokter"),
                    rs.getString("nama_dokter"),
                    rs.getString("spesialis")
                });
            }
            tblDokter.setModel(model);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        // ── Header panel ──────────────────────────────────────────────────────
        pnlHeader = new javax.swing.JPanel();
        lblTitle  = new javax.swing.JLabel("Form Data Dokter");
        lblSub    = new javax.swing.JLabel("Kelola data dokter rumah sakit");

        // ── Form panel ────────────────────────────────────────────────────────
        pnlForm      = new javax.swing.JPanel();
        NamaDokter   = new javax.swing.JLabel();
        Spesialis    = new javax.swing.JLabel();
        txtNamaDokter = new javax.swing.JTextField();
        txtSpesialis  = new javax.swing.JTextField();
        btnSimpan    = new javax.swing.JButton();
        btnEdit      = new javax.swing.JButton();
        btnHapus     = new javax.swing.JButton();

        // ── Table ─────────────────────────────────────────────────────────────
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDokter    = new javax.swing.JTable();

        // ═════════════════════════════════════════════════════════════════════
        //  COLOR & FONT CONSTANTS
        // ═════════════════════════════════════════════════════════════════════
        java.awt.Color BLUE_DARK  = new java.awt.Color(30, 87, 153);
        java.awt.Color BLUE_BTN   = new java.awt.Color(33, 115, 188);
        java.awt.Color GREEN_BTN  = new java.awt.Color(39, 174, 96);
        java.awt.Color RED_BTN    = new java.awt.Color(192, 57, 43);
        java.awt.Color WHITE      = java.awt.Color.WHITE;
        java.awt.Color BG_LIGHT   = new java.awt.Color(245, 247, 250);
        java.awt.Color TABLE_HDR  = new java.awt.Color(52, 73, 94);
        java.awt.Color FIELD_BG   = new java.awt.Color(236, 240, 241);

        java.awt.Font FONT_TITLE  = new java.awt.Font("Segoe UI", java.awt.Font.BOLD,  20);
        java.awt.Font FONT_SUB    = new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12);
        java.awt.Font FONT_LABEL  = new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13);
        java.awt.Font FONT_FIELD  = new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13);
        java.awt.Font FONT_BTN    = new java.awt.Font("Segoe UI", java.awt.Font.BOLD,  13);

        // ── Window ────────────────────────────────────────────────────────────
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Form Dokter - RSUD Cibinong");
        getContentPane().setBackground(BG_LIGHT);

        // ── Header ────────────────────────────────────────────────────────────
        pnlHeader.setBackground(BLUE_DARK);
        pnlHeader.setLayout(new java.awt.GridLayout(2, 1, 0, 2));
        pnlHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 20, 18, 20));

        lblTitle.setFont(FONT_TITLE);
        lblTitle.setForeground(WHITE);
        lblSub.setFont(FONT_SUB);
        lblSub.setForeground(new java.awt.Color(180, 210, 240));

        pnlHeader.add(lblTitle);
        pnlHeader.add(lblSub);

        // ── Form panel ────────────────────────────────────────────────────────
        pnlForm.setBackground(WHITE);
        pnlForm.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(new java.awt.Color(210, 215, 220), 1, true),
                javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20)));

        // Labels
        NamaDokter.setText("Nama Dokter");
        Spesialis.setText("Spesialis");
        for (javax.swing.JLabel lbl : new javax.swing.JLabel[]{NamaDokter, Spesialis}) {
            lbl.setFont(FONT_LABEL);
            lbl.setForeground(new java.awt.Color(50, 60, 70));
        }

        // Fields
        for (javax.swing.JTextField tf : new javax.swing.JTextField[]{txtNamaDokter, txtSpesialis}) {
            tf.setFont(FONT_FIELD);
            tf.setBackground(FIELD_BG);
            tf.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                    javax.swing.BorderFactory.createLineBorder(new java.awt.Color(190, 200, 210), 1, true),
                    javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
            tf.setPreferredSize(new java.awt.Dimension(254, 30));
        }

        // Buttons
        styleButton(btnSimpan, "Simpan", GREEN_BTN, WHITE, FONT_BTN);
        styleButton(btnEdit,   "Edit",   BLUE_BTN,  WHITE, FONT_BTN);
        styleButton(btnHapus,  "Hapus",  RED_BTN,   WHITE, FONT_BTN);

        btnSimpan.addActionListener(this::btnSimpanActionPerformed);
        btnEdit  .addActionListener(this::btnEditActionPerformed);
        btnHapus .addActionListener(this::btnHapusActionPerformed);

        // ── Table ─────────────────────────────────────────────────────────────
        tblDokter.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        tblDokter.setRowHeight(26);
        tblDokter.setGridColor(new java.awt.Color(220, 225, 230));
        tblDokter.setSelectionBackground(new java.awt.Color(173, 214, 255));
        tblDokter.setSelectionForeground(new java.awt.Color(30, 40, 60));
        tblDokter.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
        tblDokter.getTableHeader().setBackground(TABLE_HDR);
        tblDokter.getTableHeader().setForeground(WHITE);
        tblDokter.getTableHeader().setPreferredSize(new java.awt.Dimension(0, 32));

        tblDokter.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][]{{null, null, null}},
                new String[]{"ID", "Nama Dokter", "Spesialis"}
        ));
        tblDokter.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblDokterMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblDokter);
        jScrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(200, 210, 220), 1, true));

        // ═════════════════════════════════════════════════════════════════════
        //  LAYOUT  – form left, table right
        // ═════════════════════════════════════════════════════════════════════

        // Form inner layout
        javax.swing.GroupLayout formLayout = new javax.swing.GroupLayout(pnlForm);
        pnlForm.setLayout(formLayout);
        formLayout.setAutoCreateGaps(true);
        formLayout.setAutoCreateContainerGaps(true);

        formLayout.setHorizontalGroup(formLayout.createParallelGroup()
            .addGroup(formLayout.createSequentialGroup()
                .addComponent(NamaDokter, 90, 90, 90)
                .addComponent(txtNamaDokter))
            .addGroup(formLayout.createSequentialGroup()
                .addComponent(Spesialis, 90, 90, 90)
                .addComponent(txtSpesialis))
            .addGroup(formLayout.createSequentialGroup()
                .addComponent(btnSimpan, 100, 100, 100)
                .addGap(12)
                .addComponent(btnEdit,   100, 100, 100)
                .addGap(12)
                .addComponent(btnHapus,  100, 100, 100))
        );
        formLayout.setVerticalGroup(formLayout.createSequentialGroup()
            .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(NamaDokter)
                .addComponent(txtNamaDokter, javax.swing.GroupLayout.PREFERRED_SIZE,
                        30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(Spesialis)
                .addComponent(txtSpesialis, javax.swing.GroupLayout.PREFERRED_SIZE,
                        30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(16)
            .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(btnSimpan, 34, 34, 34)
                .addComponent(btnEdit,   34, 34, 34)
                .addComponent(btnHapus,  34, 34, 34))
        );

        // Content panel
        javax.swing.JPanel pnlContent = new javax.swing.JPanel(new java.awt.BorderLayout(20, 0));
        pnlContent.setBackground(BG_LIGHT);
        pnlContent.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        javax.swing.JPanel pnlFormWrap = new javax.swing.JPanel(new java.awt.BorderLayout());
        pnlFormWrap.setBackground(BG_LIGHT);
        pnlFormWrap.add(pnlForm, java.awt.BorderLayout.NORTH);

        pnlContent.add(pnlFormWrap,  java.awt.BorderLayout.WEST);
        pnlContent.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        // Root layout
        setLayout(new java.awt.BorderLayout());
        add(pnlHeader,  java.awt.BorderLayout.NORTH);
        add(pnlContent, java.awt.BorderLayout.CENTER);

        setSize(780, 500);
        setLocationRelativeTo(null);
    }

    private void styleButton(javax.swing.JButton btn, String text,
                             java.awt.Color bg, java.awt.Color fg, java.awt.Font font) {
        btn.setText(text);
        btn.setFont(font);
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    }

    // ── Event handlers – UNCHANGED ───────────────────────────────────────────

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {
        if (txtNamaDokter.getText().isEmpty() || txtSpesialis.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Field tidak boleh kosong!");
            return;
        }
        try {
            Connection conn = koneksi.getConnection();
            String sql = "INSERT INTO dokter (nama_dokter, spesialis) VALUES (?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, txtNamaDokter.getText());
            ps.setString(2, txtSpesialis.getText());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data berhasil disimpan!");
            tampilData();
            clearForm();
        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void tblDokterMouseClicked(java.awt.event.MouseEvent evt) {
        int row = tblDokter.getSelectedRow();
        idDokter = Integer.parseInt(tblDokter.getValueAt(row, 0).toString());
        txtNamaDokter.setText(tblDokter.getValueAt(row, 1).toString());
        txtSpesialis.setText(tblDokter.getValueAt(row, 2).toString());
    }

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            Connection conn = koneksi.getConnection();
            String sql = "UPDATE dokter SET nama_dokter=?, spesialis=? WHERE id_dokter=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, txtNamaDokter.getText());
            ps.setString(2, txtSpesialis.getText());
            ps.setInt(3, idDokter);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data berhasil diupdate!");
            tampilData();
            clearForm();
        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {
        int konfirmasi = JOptionPane.showConfirmDialog(
                this, "Yakin hapus data?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (konfirmasi == JOptionPane.YES_OPTION) {
            try {
                Connection conn = koneksi.getConnection();
                String sql = "DELETE FROM dokter WHERE id_dokter=?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setInt(1, idDokter);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
                tampilData();
                clearForm();
            } catch (HeadlessException | SQLException e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            }
        }
    }

    private void clearForm() {
        txtNamaDokter.setText("");
        txtSpesialis.setText("");
        idDokter = 0;
        txtNamaDokter.requestFocus();
    }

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
        java.awt.EventQueue.invokeLater(() -> new FormDokter().setVisible(true));
    }

    // Variables declaration - do not modify
    private javax.swing.JLabel NamaDokter;
    private javax.swing.JLabel Spesialis;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblDokter;
    private javax.swing.JTextField txtNamaDokter;
    private javax.swing.JTextField txtSpesialis;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblSub;
    private javax.swing.JPanel pnlForm;
    // End of variables declaration
}
