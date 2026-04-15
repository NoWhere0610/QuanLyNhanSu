package pro230.View;

import java.awt.HeadlessException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import pro230.Model.NhanVien;
import pro230.Model.User;
import pro230.Service.NhanVienService;
import pro230.Service.UserService;

public class PhanQuyenView extends javax.swing.JPanel {

    private final DefaultTableModel tbModel;
    private final UserService service;
    private final NhanVienService serviceNv;
    private int i = -1;
    private int icu = -1;

    public PhanQuyenView() {
        initComponents();
        service = new UserService();
        serviceNv = new NhanVienService();
        tbModel = (DefaultTableModel) tb.getModel();
        tbModel.setColumnIdentifiers(new String[]{"ID", "Tên nhân viên", "Tên đăng nhập", "Mật khẩu", "Vị trí"});
        txtNhanVien.setEditable(false);
        showTable(service.getArr());
    }

    public void showTable(List<User> list) {
        tbModel.setRowCount(0);
        for (User o : list) {
            tbModel.addRow(new Object[]{o.getUserId(), service.getUser(o.getNvId()), o.getUsername(), o.getPassword(), o.getViTri()});
        }
        i = -1;
    }

    private void detailTable() {
        txtID.setText(tbModel.getValueAt(i, 0) + "");
        txtNhanVien.setText(tbModel.getValueAt(i, 1) + "");
        txtUserName.setText(tbModel.getValueAt(i, 2) + "");
        txtPassword.setText(tbModel.getValueAt(i, 3) + "");
        cbViTri.setSelectedItem(tbModel.getValueAt(i, 4));
        idNv = service.getArr().get(i).getNvId();
    }

    private void clearForm() {
        txtID.setText("0");
        txtNhanVien.setText("Chọn nhân viên");
        txtUserName.setText("");
        txtPassword.setText("");
        cbViTri.setSelectedIndex(0);
        i = -1;
        icu = -1;
    }

    private boolean validateForm() {
        if (idNv == -1) {
            txtNhanVien.requestFocus();
            JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên");
            return false;
        }
        
        if (txtUserName.getText().isBlank()) {
            txtUserName.requestFocus();
            JOptionPane.showMessageDialog(this, "Vui lòng nhập UserName");
            return false;
        }
        for (User o : service.getArr()) {
            if (o.getUsername().equalsIgnoreCase(txtUserName.getText())) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập một Username khác");
                return false;
            }
        }

        if (txtPassword.getText().isBlank()) {
            txtPassword.requestFocus();
            JOptionPane.showMessageDialog(this, "Vui lòng nhập Password");
            return false;
        }

        if (txtNhanVien.getText().isBlank()) {
            txtNhanVien.requestFocus();
            JOptionPane.showMessageDialog(this, "Vui lòng nhập Nhân viên ID");
            return false;
        }
        return true;
    }

    private int idNv = -1;
    private boolean check = false;

    private void chonNhanVien() {
        check = true;
        idNv = -1;
        txtDeBang.setText("Chọn nhân viên:");
        tbModel.setColumnIdentifiers(new String[]{"ID", "Tên nhân viên", "SDT", "Email", "Ngày tuyển vào"});
        tbModel.setRowCount(0);
        for (NhanVien o : serviceNv.getArr()) {
            tbModel.addRow(new Object[]{o.getNhanVienID(), o.getTenNhanVien(), o.getSdt(), o.getEmail(), o.getNgayTuyen()});
        }
        JOptionPane.showMessageDialog(this, "Chọn một nhân viên");
    }

    public User getFormData() {
        return new User(Integer.parseInt(txtID.getText()), idNv, txtUserName.getText(), txtPassword.getText(), cbViTri.getSelectedItem() + "");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tb = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtUserName = new javax.swing.JTextField();
        txtPassword = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtID = new javax.swing.JLabel();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        txtNhanVien = new javax.swing.JTextField();
        cbViTri = new javax.swing.JComboBox<>();
        txtDeBang = new javax.swing.JLabel();

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("PHÂN QUYỀN");

        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());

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

        jLabel2.setText("Username:");

        jLabel3.setText("Password:");

        jLabel4.setText("Vị trí:");

        jLabel8.setText("UserID:");

        txtID.setForeground(new java.awt.Color(0, 204, 0));
        txtID.setText("0");

        btnThem.setText("Thêm");
        btnThem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemActionPerformed(evt);
            }
        });

        btnSua.setText("Sửa");
        btnSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaActionPerformed(evt);
            }
        });

        btnXoa.setText("Xóa");
        btnXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaActionPerformed(evt);
            }
        });

        jLabel5.setText("Nhân viên:");

        txtNhanVien.setText("Chọn nhân viên");
        txtNhanVien.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtNhanVienMouseClicked(evt);
            }
        });

        cbViTri.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nhan Vien", "Ke Toan", "Truong Phong", "Quan Ly" }));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtID))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtNhanVien, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(btnThem)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnSua)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnXoa))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel2))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtPassword)
                                    .addComponent(txtUserName)
                                    .addComponent(cbViTri, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addContainerGap(34, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtID))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNhanVien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtUserName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(cbViTri, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThem)
                    .addComponent(btnSua)
                    .addComponent(btnXoa))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        txtDeBang.setText("Danh sách tài khoản:");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(txtDeBang)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jScrollPane1)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtDeBang)
                .addGap(5, 5, 5)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 410, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(27, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, 899, Short.MAX_VALUE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(48, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    private void tbMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbMouseClicked
        i = tb.getSelectedRow();

        if (!check) {
            icu = i;
            detailTable();
        }
        if (i > -1 && check) {
            int c = JOptionPane.showConfirmDialog(this, "[Y] Chọn, [N] Thoát", "Xác nhận chọn nhân viên", 0, 3);
            if (c == 0) {
                idNv = Integer.parseInt(tb.getValueAt(i, 0) + "");
                txtNhanVien.setText(tb.getValueAt(i, 1) + "");
                JOptionPane.showMessageDialog(this, "Đã chọn thành công nhân viên tên: " + tb.getValueAt(i, 1));
                tbModel.setColumnIdentifiers(new String[]{"ID", "Tên nhân viên", "Tên đăng nhập", "Mật khẩu", "Vị trí"});
                txtDeBang.setText("Danh sách người dùng:");
                showTable(service.getArr());
                if (!service.getArr().isEmpty() && icu > -1) {
                    tb.setRowSelectionInterval(icu, icu);
                }
                check = false;
            }
        }
    }//GEN-LAST:event_tbMouseClicked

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
                    check = false;
                    idNv = -1;
                }
            }
        }
    }//GEN-LAST:event_btnThemActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        if (icu > -1) {
            int c = JOptionPane.showConfirmDialog(this, "[Y] Sửa, [N] Thoát", "Xác nhận sửa", 0, 3);
            if (c == 0) {
                try {
                    service.update(getFormData());
                    JOptionPane.showMessageDialog(this, "Sửa thành công");
                } catch (HeadlessException e) {
                    JOptionPane.showMessageDialog(this, "Sửa thất bại");
                } finally {
                    showTable(service.getArr());
                    clearForm();
                    check = false;
                    idNv = -1;
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một dòng trên bảng");
        }
    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        if (icu > -1) {
            int c = JOptionPane.showConfirmDialog(this, "[Y] Xóa, [N] Thoát", "Xác nhận xóa", 0, 3);
            if (c == 0) {
                try {
                    service.delete(Integer.parseInt(txtID.getText()));
                    JOptionPane.showMessageDialog(this, "Xóa thành công");
                } catch (HeadlessException e) {
                    JOptionPane.showMessageDialog(this, "Xóa thất bại");
                } finally {
                    showTable(service.getArr());
                    clearForm();
                    check = false;
                    idNv = -1;
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một dòng trên bảng");
        }
    }//GEN-LAST:event_btnXoaActionPerformed

    private void txtNhanVienMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNhanVienMouseClicked
        chonNhanVien();
    }//GEN-LAST:event_txtNhanVienMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cbViTri;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tb;
    private javax.swing.JLabel txtDeBang;
    private javax.swing.JLabel txtID;
    private javax.swing.JTextField txtNhanVien;
    private javax.swing.JTextField txtPassword;
    private javax.swing.JTextField txtUserName;
    // End of variables declaration//GEN-END:variables
}
