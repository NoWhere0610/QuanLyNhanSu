package pro230.View;

import java.awt.HeadlessException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import pro230.Model.NhanVien;
import pro230.Model.PhanCongCongViec;
import pro230.Service.NhanVienService;
import pro230.Service.PhanCongCongViecService;

public class PhanCongView extends javax.swing.JPanel {

    private final DefaultTableModel tbModel;
    private final PhanCongCongViecService service;
    private final NhanVienService serviceNv;
    private SimpleDateFormat sdf;

    public PhanCongView() {
        initComponents();
        service = new PhanCongCongViecService();
        serviceNv = new NhanVienService();
        tbModel = (DefaultTableModel) tb.getModel();
        tbModel.setColumnIdentifiers(new String[]{"ID Phân công", "ID Nhân viên", "Tên nhân viên", "Mô tả công việc", "Ngày bắt đầu", "Ngày kết thúc", "Trạng thái", "Ghi Chú"});
        showTable(service.getArr());
        txtNhanVien.setEditable(false);
    }

    int i = -1;

    public void showTable(List<PhanCongCongViec> list) {
        tbModel.setRowCount(0);
        for (PhanCongCongViec o : list) {
            tbModel.addRow(new Object[]{o.getPhanCongID(), o.getNhanVienID(), service.getTenNv(o.getPhanCongID()), o.getMoTaCongViec(), o.getNgayBatDau(), o.getNgayKetThuc(), o.getTrangThai(), o.getGhiChu()});
        }
    }

    private void detailTable() {
        txtPhanCongID.setText(tbModel.getValueAt(i, 0) + "");
        txtMoTa.setText(tbModel.getValueAt(i, 3) + "");
        txtNhanVien.setText(tbModel.getValueAt(i, 2) + "");
        txtNgayBatDau.setText(tbModel.getValueAt(i, 4) + "");
        txtNgayKetThuc.setText(tbModel.getValueAt(i, 5) + "");
        cbTrangThai.setSelectedItem(tbModel.getValueAt(i, 6));
        txtGhiChu.setText(tbModel.getValueAt(i, 7) + "");
        idNv = Integer.parseInt(tbModel.getValueAt(i, 1) + "");
    }

    private void clearForm() {
        txtPhanCongID.setText("0");
        txtMoTa.setText("");
        txtNhanVien.setText("Chọn nhân viên");
        txtNgayBatDau.setText("");
        txtNgayKetThuc.setText("");
        cbTrangThai.setSelectedIndex(0);
        txtGhiChu.setText("");
        i = -1;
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

    private PhanCongCongViec getFormData() {
        sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            return new PhanCongCongViec(Integer.parseInt(txtPhanCongID.getText()), idNv, txtMoTa.getText(), sdf.parse(txtNgayBatDau.getText()), sdf.parse(txtNgayKetThuc.getText()), cbTrangThai.getSelectedItem() + "", txtGhiChu.getText());
        } catch (ParseException ex) {
            Logger.getLogger(PhanCongView.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    private boolean validateForm() {
        if (txtMoTa.getText().isBlank()) {
            txtMoTa.requestFocus();
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mô tả");
            return false;
        }

        if (txtNgayBatDau.getText().isBlank()) {
            txtNgayBatDau.requestFocus();
            JOptionPane.showMessageDialog(this, "Vui lòng nhập ngày bắt đầu");
            return false;
        }

        try {
            sdf = new SimpleDateFormat("yyyy-MM-dd");
            sdf.parse(txtNgayBatDau.getText());
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(this, "Nhập ngày đúng theo định dạng: yyyy-mm-dd");
            return false;
        } finally {
            txtNgayBatDau.requestFocus();
        }

        if (txtNgayKetThuc.getText().isBlank()) {
            txtNgayKetThuc.requestFocus();
            JOptionPane.showMessageDialog(this, "Vui lòng nhập ngày kết thúc");
            return false;
        }
        try {
            sdf = new SimpleDateFormat("yyyy-MM-dd");
            sdf.parse(txtNgayKetThuc.getText());
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(this, "Nhập ngày đúng theo định dạng: yyyy-mm-dd");
            return false;
        } finally {
            txtNgayKetThuc.requestFocus();
        }

        if (txtGhiChu.getText().isBlank()) {
            txtGhiChu.requestFocus();
            JOptionPane.showMessageDialog(this, "Vui lòng nhập ghi chú");
            return false;
        }

        if (idNv == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn nhân viên");
            txtNhanVien.requestFocus();
            return false;
        }

        return true;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtMoTa = new javax.swing.JTextField();
        txtNgayBatDau = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtNgayKetThuc = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtPhanCongID = new javax.swing.JLabel();
        btnPhanCong = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        cbTrangThai = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtGhiChu = new javax.swing.JTextArea();
        jLabel9 = new javax.swing.JLabel();
        btnSua = new javax.swing.JButton();
        txtNhanVien = new javax.swing.JTextField();
        txtDeBang = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tb = new javax.swing.JTable();
        txtTenCongViec = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();

        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel2.setText("Mô tả công việc:");

        jLabel3.setText("Ngày bắt đầu:");

        jLabel4.setText("Ngày kết thúc:");

        jLabel5.setText("Trạng thái:");

        jLabel8.setText("Mã phân công:");

        txtPhanCongID.setForeground(new java.awt.Color(0, 204, 0));
        txtPhanCongID.setText("0");

        btnPhanCong.setText("Phân công");
        btnPhanCong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPhanCongActionPerformed(evt);
            }
        });

        btnXoa.setText("Xóa");
        btnXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaActionPerformed(evt);
            }
        });

        cbTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Đang thực hiện", "Hoàn thành", "Chưa bắt đầu", "Tạm dừng" }));

        jLabel7.setText("Ghi chú:");

        txtGhiChu.setColumns(20);
        txtGhiChu.setRows(5);
        jScrollPane1.setViewportView(txtGhiChu);

        jLabel9.setText("Nhân viên:");

        btnSua.setText("Sửa");
        btnSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaActionPerformed(evt);
            }
        });

        txtNhanVien.setText("Chọn nhân viên");
        txtNhanVien.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtNhanVienMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel9)
                            .addComponent(jLabel7)
                            .addComponent(jLabel4)
                            .addComponent(jLabel3)
                            .addComponent(jLabel2)
                            .addComponent(jLabel5)
                            .addComponent(jLabel8))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(txtNgayBatDau, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtMoTa, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtPhanCongID, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbTrangThai, javax.swing.GroupLayout.Alignment.LEADING, 0, 192, Short.MAX_VALUE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(txtNhanVien, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNgayKetThuc))
                        .addGap(80, 80, 80))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(btnPhanCong)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnXoa)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSua)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtPhanCongID))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtMoTa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNgayBatDau, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNgayKetThuc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(cbTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txtNhanVien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnPhanCong)
                    .addComponent(btnXoa)
                    .addComponent(btnSua))
                .addContainerGap(126, Short.MAX_VALUE))
        );

        txtDeBang.setText("Danh sách công việc:");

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
        jScrollPane2.setViewportView(tb);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(txtDeBang)
                        .addGap(569, 569, 569)
                        .addComponent(txtTenCongViec, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 271, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jScrollPane2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtDeBang, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTenCongViec, javax.swing.GroupLayout.DEFAULT_SIZE, 31, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 431, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(26, Short.MAX_VALUE))
        );

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("PHÂN CÔNG CÔNG VIỆC");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel6)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(84, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnPhanCongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPhanCongActionPerformed
        if (validateForm()) {
            int c = JOptionPane.showConfirmDialog(this, "[Y] Phân công, [N] Thoát", "Xác nhận phân công", 0, 3);
            if (c == 0) {
                try {
                    service.add(getFormData());
                    JOptionPane.showMessageDialog(this, "Phân công thành công");
                } catch (HeadlessException e) {
                    JOptionPane.showMessageDialog(this, "Phân công thất bại");
                } finally {
                    clearForm();
                    showTable(service.getArr());
                    check = false;
                    idNv = -1;
                }
            }
        }
    }//GEN-LAST:event_btnPhanCongActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        if (i > -1) {
            int c = JOptionPane.showConfirmDialog(this, "[Y] Xóa, [N] Thoát", "Xác nhận xóa", 0, 3);
            if (c == 0) {
                try {
                    service.delete(Integer.parseInt(tb.getValueAt(i, 0) + ""));
                    JOptionPane.showMessageDialog(this, "Xóa thành công");
                } catch (HeadlessException e) {
                    JOptionPane.showMessageDialog(this, "Xóa thất bại");
                } finally {
                    clearForm();
                    showTable(service.getArr());
                    check = false;
                    idNv = -1;
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một dòng");
        }
    }//GEN-LAST:event_btnXoaActionPerformed
    int icu;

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
                tbModel.setColumnIdentifiers(new String[]{"ID Phân công", "ID Nhân viên", "Tên nhân viên", "Mô tả công việc", "Ngày bắt đầu", "Ngày kết thúc", "Trạng thái", "Ghi Chú"});
                txtDeBang.setText("Danh sách công việc:");
                showTable(service.getArr());
                if (!service.getArr().isEmpty()) {
                    tb.setRowSelectionInterval(icu, icu);
                }
                check = false;
            }
        }
    }//GEN-LAST:event_tbMouseClicked

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        if (i > -1) {
            int c = JOptionPane.showConfirmDialog(this, "[Y] Sửa, [N] Thoát", "Xác nhận sửa", 0, 3);
            if (c == 0) {
                try {
                    service.update(getFormData());
                    JOptionPane.showMessageDialog(this, "Sửa thành công");
                } catch (HeadlessException e) {
                    JOptionPane.showMessageDialog(this, "Sửa thất bại");
                } finally {
                    clearForm();
                    showTable(service.getArr());
                    check = false;
                    idNv = -1;
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một dòng");
        }
    }//GEN-LAST:event_btnSuaActionPerformed

    private void txtNhanVienMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtNhanVienMouseClicked
        chonNhanVien();

    }//GEN-LAST:event_txtNhanVienMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnPhanCong;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cbTrangThai;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tb;
    private javax.swing.JLabel txtDeBang;
    private javax.swing.JTextArea txtGhiChu;
    private javax.swing.JTextField txtMoTa;
    private javax.swing.JTextField txtNgayBatDau;
    private javax.swing.JTextField txtNgayKetThuc;
    private javax.swing.JTextField txtNhanVien;
    private javax.swing.JLabel txtPhanCongID;
    private javax.swing.JLabel txtTenCongViec;
    // End of variables declaration//GEN-END:variables

}
