package pro230.View;

import java.awt.HeadlessException;
import java.awt.Image;
import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import pro230.Model.NhanVien;
import pro230.Service.NhanVienService;

public class ThemNv extends javax.swing.JFrame {

    private final DefaultTableModel tbModel;
    private final NhanVienService service;
    private SimpleDateFormat sdf;
    private int i = -1;
    private File f;

    public ThemNv() {
        ImageIcon imageIcon = new ImageIcon("src\\pro230\\icon\\" + "logopm.png"); // Đường dẫn ảnh
        Image image = imageIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        this.setIconImage(image);
        initComponents();
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setLocationRelativeTo(null);
        service = new NhanVienService();
        tbModel = (DefaultTableModel) tb.getModel();
        tbModel.setColumnIdentifiers(new String[]{"ID", "Tên nhân viên", "Số điện thoại", "Email", "Ngày tuyển", "IMG"});
        showTable(service.getArr());
        this.setVisible(true);
        txtChonAnh.setEditable(false);

    }

    private void showTable(List<NhanVien> list) {
        tbModel.setRowCount(0);
        for (NhanVien o : list) {
            tbModel.addRow(new Object[]{o.getNhanVienID(), o.getTenNhanVien(), o.getSdt(), o.getEmail(), o.getNgayTuyen(), o.getImg()});
        }
        i = -1;
    }

    private void detailTable() {
        txtID.setText(tbModel.getValueAt(i, 0) + "");
        txtTenNhanVien.setText(tbModel.getValueAt(i, 1) + "");
        txtSdt.setText(tbModel.getValueAt(i, 2) + "");
        txtEmail.setText(tbModel.getValueAt(i, 3) + "");
        txtNgayTuyen.setText(tbModel.getValueAt(i, 4) + "");
        txtChonAnh.setText(tbModel.getValueAt(i, 5) + "");
    }

    private void clearForm() {
        txtID.setText("");
        txtTenNhanVien.setText("");
        txtSdt.setText("");
        txtEmail.setText("");
        txtNgayTuyen.setText("");
        txtChonAnh.setText("Chọn ảnh nhân viên");
        i = -1;
    }

    private NhanVien getFormData() {
        sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            return new NhanVien(Integer.parseInt(txtID.getText()), txtTenNhanVien.getText(), txtSdt.getText(), txtEmail.getText(), sdf.parse(txtNgayTuyen.getText()), f.getName(), "Đang làm việc");
        } catch (ParseException ex) {

        }
        return null;
    }

    private boolean validateForm() {
        if (txtTenNhanVien.getText().isBlank()) {
            txtTenNhanVien.requestFocus();
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên");
            return false;
        }

        if (txtSdt.getText().isBlank()) {
            txtSdt.requestFocus();
            JOptionPane.showMessageDialog(this, "Vui lòng nhập số điện thoại");
            return false;
        }

        try {
            Double.parseDouble(txtSdt.getText());
        } catch (NumberFormatException e) {
            txtSdt.requestFocus();
            JOptionPane.showMessageDialog(this, "Số điện thoại phải là số");
            return false;
        }

        if (!txtSdt.getText().matches("\\d{10}")) {
            txtSdt.requestFocus();
            JOptionPane.showMessageDialog(this, "Vui lòng nhập số điện thoại 10 số");
            return false;
        }

        if (txtEmail.getText().isBlank()) {
            txtEmail.requestFocus();
            JOptionPane.showMessageDialog(this, "Vui lòng nhập email");
            return false;
        }

        for (NhanVien o : service.getArr()) {
            if (o.getEmail().equalsIgnoreCase(txtEmail.getText())) {
                JOptionPane.showMessageDialog(this, "Vui lòng không nhập trùng email");
                return false;
            }
        }

        try {
            sdf = new SimpleDateFormat("yyyy-MM-dd");
            sdf.parse(txtNgayTuyen.getText());
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(this, "Nhập ngày đúng theo định dạng: yyyy-mm-dd");
            return false;
        } finally {
            txtNgayTuyen.requestFocus();
        }
        
        if (f == null) {
            txtChonAnh.requestFocus();
            JOptionPane.showMessageDialog(this, "Vui lòng chọn ảnh");
            return false;
        }
        
        return true;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtTenNhanVien = new javax.swing.JTextField();
        txtSdt = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtID = new javax.swing.JLabel();
        btnThem = new javax.swing.JButton();
        txtNgayTuyen = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtChonAnh = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tb = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel2.setText("Tên nhân viên:");

        jLabel3.setText("Số điện thoại:");

        jLabel4.setText("Email:");

        jLabel8.setText("ID:");

        txtID.setForeground(new java.awt.Color(0, 204, 0));
        txtID.setText("00");

        btnThem.setText("Thêm");
        btnThem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemActionPerformed(evt);
            }
        });

        jLabel5.setText("Ngày tuyển:");

        txtChonAnh.setText("Chọn ảnh nhân viên");
        txtChonAnh.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtChonAnhMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel4)
                    .addComponent(jLabel3)
                    .addComponent(jLabel2)
                    .addComponent(jLabel8)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtID)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(btnThem)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtChonAnh, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(txtTenNhanVien)
                                .addComponent(txtSdt, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtEmail, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtNgayTuyen, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(39, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtID))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTenNhanVien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSdt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNgayTuyen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtChonAnh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnThem, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        tb.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tb.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tb);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 14, Short.MAX_VALUE))
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        jLabel1.setText("Danh sách nhân viên:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addContainerGap(24, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(27, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
        if (validateForm()) {
            int c = JOptionPane.showConfirmDialog(this, "[Y] Thêm, [N] Thoát", "Xác nhận thêm", 0, 3);
            if (c == 0) {
                try {
                    service.add(getFormData());
                    JOptionPane.showMessageDialog(this, "Thêm thành công");
                } catch (HeadlessException e) {
                    JOptionPane.showMessageDialog(this, "Thêm thất bại");
                } finally {
                    clearForm();
                    showTable(service.getArr());
                }
            }
        }
    }//GEN-LAST:event_btnThemActionPerformed

    private void tbMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbMouseClicked
        i = tb.getSelectedRow();
        detailTable();
    }//GEN-LAST:event_tbMouseClicked

    private void txtChonAnhMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtChonAnhMouseClicked
        JFileChooser chose = new JFileChooser("src\\pro230\\icon\\");
        chose.showOpenDialog(null);
        f = chose.getSelectedFile();
        if (f == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn file ảnh");
        } else {
            txtChonAnh.setText(f.getName());
        }
    }//GEN-LAST:event_txtChonAnhMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnThem;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tb;
    private javax.swing.JTextField txtChonAnh;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JLabel txtID;
    private javax.swing.JTextField txtNgayTuyen;
    private javax.swing.JTextField txtSdt;
    private javax.swing.JTextField txtTenNhanVien;
    // End of variables declaration//GEN-END:variables
}
