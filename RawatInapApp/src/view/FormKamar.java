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

public class FormKamar extends javax.swing.JFrame {

    private int idKamar;

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(FormKamar.class.getName());

    public FormKamar() {
        initComponents();
        tampilData();
    }

    private void clearForm() {
        txtNamaKamar.setText("");
        txtTarif.setText("");
        cmbStatus.setSelectedIndex(0);
        idKamar = 0;
    }

    private void tampilData() {
        try {
            Connection conn = koneksi.getConnection();
            String sql = "SELECT * FROM kamar";
            PreparedStatement ps = conn.prepareStatement(sql);
            java.sql.ResultSet rs = ps.executeQuery();

            javax.swing.table.DefaultTableModel model =
                    new javax.swing.table.DefaultTableModel();
            model.addColumn("ID");
            model.addColumn("Nama Kamar");
            model.addColumn("Tarif");
            model.addColumn("Status");

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id_kamar"),
                    rs.getString("nama_kamar"),
                    rs.getDouble("tarif"),
                    rs.getString("status")
                });
            }
            tblKamar.setModel(model);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        // ── Header panel ──────────────────────────────────────────────────────
        pnlHeader = new javax.swing.JPanel();
        lblTitle  = new javax.swing.JLabel("Form Data Kamar");
        lblSub    = new javax.swing.JLabel("Kelola data kamar rumah sakit");

        // ── Form panel ────────────────────────────────────────────────────────
        pnlForm   = new javax.swing.JPanel();
        jLabel1   = new javax.swing.JLabel();
        jLabel2   = new javax.swing.JLabel();
        jLabel3   = new javax.swing.JLabel();
        txtNamaKamar = new javax.swing.JTextField();
        txtTarif     = new javax.swing.JTextField();
        txtStatus    = new javax.swing.JTextField();     // kept but invisible (original code)
        cmbStatus    = new javax.swing.JComboBox<>();

        btnSimpan = new javax.swing.JButton();
        btnEdit   = new javax.swing.JButton();
        btnHapus  = new javax.swing.JButton();

        // ── Table panel ───────────────────────────────────────────────────────
        jScrollPane1 = new javax.swing.JScrollPane();
        tblKamar     = new javax.swing.JTable();

        // ═════════════════════════════════════════════════════════════════════
        //  STYLING
        // ═════════════════════════════════════════════════════════════════════

        java.awt.Color BLUE_DARK  = new java.awt.Color(30, 87, 153);   // header bg
        java.awt.Color BLUE_BTN   = new java.awt.Color(33, 115, 188);  // Edit button
        java.awt.Color GREEN_BTN  = new java.awt.Color(39, 174, 96);   // Simpan button
        java.awt.Color RED_BTN    = new java.awt.Color(192, 57, 43);   // Hapus button
        java.awt.Color WHITE      = java.awt.Color.WHITE;
        java.awt.Color BG_LIGHT   = new java.awt.Color(245, 247, 250); // window bg
        java.awt.Color TABLE_HDR  = new java.awt.Color(52, 73, 94);    // table header
        java.awt.Color FIELD_BG   = new java.awt.Color(236, 240, 241);

        java.awt.Font FONT_TITLE  = new java.awt.Font("Segoe UI", java.awt.Font.BOLD,  20);
        java.awt.Font FONT_SUB    = new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12);
        java.awt.Font FONT_LABEL  = new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13);
        java.awt.Font FONT_FIELD  = new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13);
        java.awt.Font FONT_BTN    = new java.awt.Font("Segoe UI", java.awt.Font.BOLD,  13);
        java.awt.Font FONT_TBL    = new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12);

        // ── Window ────────────────────────────────────────────────────────────
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Form Kamar - RSUD Cibinong");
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
        jLabel1.setText("Nama Kamar");
        jLabel2.setText("Tarif");
        jLabel3.setText("Status");
        for (javax.swing.JLabel lbl : new javax.swing.JLabel[]{jLabel1, jLabel2, jLabel3}) {
            lbl.setFont(FONT_LABEL);
            lbl.setForeground(new java.awt.Color(50, 60, 70));
        }

        // Fields
        for (javax.swing.JTextField tf : new javax.swing.JTextField[]{txtNamaKamar, txtTarif}) {
            tf.setFont(FONT_FIELD);
            tf.setBackground(FIELD_BG);
            tf.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                    javax.swing.BorderFactory.createLineBorder(new java.awt.Color(190, 200, 210), 1, true),
                    javax.swing.BorderFactory.createEmptyBorder(4, 8, 4, 8)));
            tf.setPreferredSize(new java.awt.Dimension(254, 30));
        }
        txtStatus.setVisible(false); // hidden, kept for compatibility

        // ComboBox
        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Available", "Occupied"}));
        cmbStatus.setFont(FONT_FIELD);
        cmbStatus.setBackground(FIELD_BG);
        cmbStatus.addItemListener(this::cmbStatusItemStateChanged);

        // Buttons helper
        styleButton(btnSimpan, "Simpan", GREEN_BTN, WHITE, FONT_BTN);
        styleButton(btnEdit,   "Edit",   BLUE_BTN,  WHITE, FONT_BTN);
        styleButton(btnHapus,  "Hapus",  RED_BTN,   WHITE, FONT_BTN);

        btnSimpan.addActionListener(this::txtSimpanActionPerformed);
        btnEdit  .addActionListener(this::txtEditActionPerformed);
        btnHapus .addActionListener(this::txtHapusActionPerformed);

        // ── Table ─────────────────────────────────────────────────────────────
        tblKamar.setFont(FONT_TBL);
        tblKamar.setRowHeight(26);
        tblKamar.setGridColor(new java.awt.Color(220, 225, 230));
        tblKamar.setSelectionBackground(new java.awt.Color(173, 214, 255));
        tblKamar.setSelectionForeground(new java.awt.Color(30, 40, 60));
        tblKamar.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
        tblKamar.getTableHeader().setBackground(TABLE_HDR);
        tblKamar.getTableHeader().setForeground(WHITE);
        tblKamar.getTableHeader().setPreferredSize(new java.awt.Dimension(0, 32));

        tblKamar.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][]{{null, null, null, null}},
                new String[]{"ID", "Nama Kamar", "Tarif", "Status"}
        ));
        tblKamar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblKamarMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblKamar);
        jScrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(200, 210, 220), 1, true));

        // ═════════════════════════════════════════════════════════════════════
        //  LAYOUT  (mirrors original proportions – form left, table right)
        // ═════════════════════════════════════════════════════════════════════

        // Form inner layout
        javax.swing.GroupLayout formLayout = new javax.swing.GroupLayout(pnlForm);
        pnlForm.setLayout(formLayout);
        formLayout.setAutoCreateGaps(true);
        formLayout.setAutoCreateContainerGaps(true);

        formLayout.setHorizontalGroup(formLayout.createParallelGroup()
            .addGroup(formLayout.createSequentialGroup()
                .addComponent(jLabel1, 90, 90, 90)
                .addComponent(txtNamaKamar))
            .addGroup(formLayout.createSequentialGroup()
                .addComponent(jLabel2, 90, 90, 90)
                .addComponent(txtTarif))
            .addGroup(formLayout.createSequentialGroup()
                .addComponent(jLabel3, 90, 90, 90)
                .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE,
                        javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(formLayout.createSequentialGroup()
                .addComponent(btnSimpan, 100, 100, 100)
                .addGap(12)
                .addComponent(btnEdit,   100, 100, 100)
                .addGap(12)
                .addComponent(btnHapus,  100, 100, 100))
        );
        formLayout.setVerticalGroup(formLayout.createSequentialGroup()
            .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(jLabel1)
                .addComponent(txtNamaKamar, javax.swing.GroupLayout.PREFERRED_SIZE,
                        30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(jLabel2)
                .addComponent(txtTarif, javax.swing.GroupLayout.PREFERRED_SIZE,
                        30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(jLabel3)
                .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE,
                        30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(16)
            .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(btnSimpan, 34, 34, 34)
                .addComponent(btnEdit,   34, 34, 34)
                .addComponent(btnHapus,  34, 34, 34))
        );

        // ── Content (form left + table right) ─────────────────────────────────
        javax.swing.JPanel pnlContent = new javax.swing.JPanel(new java.awt.BorderLayout(20, 0));
        pnlContent.setBackground(BG_LIGHT);
        pnlContent.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Wrap form so it doesn't stretch vertically
        javax.swing.JPanel pnlFormWrap = new javax.swing.JPanel(new java.awt.BorderLayout());
        pnlFormWrap.setBackground(BG_LIGHT);
        pnlFormWrap.add(pnlForm, java.awt.BorderLayout.NORTH);

        pnlContent.add(pnlFormWrap,  java.awt.BorderLayout.WEST);
        pnlContent.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        // ── Root layout ───────────────────────────────────────────────────────
        setLayout(new java.awt.BorderLayout());
        add(pnlHeader,  java.awt.BorderLayout.NORTH);
        add(pnlContent, java.awt.BorderLayout.CENTER);

        setSize(820, 540);
        setLocationRelativeTo(null);
    }

    /** Styles a JButton with rounded appearance. */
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

    private void cmbStatusItemStateChanged(java.awt.event.ItemEvent evt) { }

    private void txtSimpanActionPerformed(java.awt.event.ActionEvent evt) {
        if (txtNamaKamar.getText().isEmpty() || txtTarif.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Field tidak boleh kosong!");
            return;
        }
        try {
            Connection conn = koneksi.getConnection();
            String sql = "INSERT INTO kamar (nama_kamar, tarif, status) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, txtNamaKamar.getText());
            ps.setDouble(2, Double.parseDouble(txtTarif.getText()));
            ps.setString(3, cmbStatus.getSelectedItem().toString());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data berhasil disimpan!");
            tampilData();
            clearForm();
        } catch (HeadlessException | NumberFormatException | SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void tblKamarMouseClicked(java.awt.event.MouseEvent evt) {
        int row = tblKamar.getSelectedRow();
        idKamar = Integer.parseInt(tblKamar.getValueAt(row, 0).toString());
        txtNamaKamar.setText(tblKamar.getValueAt(row, 1).toString());
        txtTarif.setText(tblKamar.getValueAt(row, 2).toString());
        cmbStatus.setSelectedItem(tblKamar.getValueAt(row, 3).toString());
    }

    private void txtEditActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            Connection conn = koneksi.getConnection();
            String sql = "UPDATE kamar SET nama_kamar=?, tarif=?, status=? WHERE id_kamar=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, txtNamaKamar.getText());
            ps.setDouble(2, Double.parseDouble(txtTarif.getText()));
            ps.setString(3, cmbStatus.getSelectedItem().toString());
            ps.setInt(4, idKamar);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data berhasil diupdate!");
            tampilData();
            clearForm();
        } catch (HeadlessException | NumberFormatException | SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void txtHapusActionPerformed(java.awt.event.ActionEvent evt) {
        int konfirmasi = JOptionPane.showConfirmDialog(
                this, "Yakin hapus data?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (konfirmasi == JOptionPane.YES_OPTION) {
            try {
                Connection conn = koneksi.getConnection();
                String sql = "DELETE FROM kamar WHERE id_kamar=?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setInt(1, idKamar);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
                tampilData();
                clearForm();
            } catch (HeadlessException | SQLException e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            }
        }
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
        java.awt.EventQueue.invokeLater(() -> new FormKamar().setVisible(true));
    }

    // Variables declaration
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblKamar;
    private javax.swing.JButton btnSimpan;   // was txtSimpan
    private javax.swing.JButton btnEdit;     // was txtEdit
    private javax.swing.JButton btnHapus;    // was txtHapus
    private javax.swing.JTextField txtNamaKamar;
    private javax.swing.JTextField txtStatus;
    private javax.swing.JTextField txtTarif;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblSub;
    private javax.swing.JPanel pnlForm;
    // End of variables declaration
}
