package pro230.View;

import java.awt.HeadlessException;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import pro230.Model.NhanVien;
import pro230.Model.PhongBan;
import pro230.Model.PhongBanNhanVien;
import pro230.Service.NhanVienService;
import pro230.Service.PhongBanNhanVienService;
import pro230.Service.PhongBanService;

/**
 *
 * @author ACER
 */
public class PhongBanView extends javax.swing.JPanel {

    private final DefaultTableModel tbModelPb;
    private final DefaultTableModel tbModelNv;
    private final PhongBanService servicePb;
    private final NhanVienService serviceNv;
    private final PhongBanNhanVienService servicePbnv;
    private SimpleDateFormat sdf;

    public PhongBanView() {
        initComponents();
        servicePb = new PhongBanService();
        serviceNv = new NhanVienService();
        servicePbnv = new PhongBanNhanVienService();
        tbModelPb = (DefaultTableModel) tbPb.getModel();
        tbModelNv = (DefaultTableModel) tbNv.getModel();
        tbModelPb.setColumnIdentifiers(new String[]{"ID", "Tên phòng ban", "Mô tả"});
        tbModelNv.setColumnIdentifiers(new String[]{"ID", "Tên nhân viên", "SDT", "Email", "Ngày tuyển vào"});

        tbPb.getColumnModel().getColumn(0).setMaxWidth(35);
        tbPb.getColumnModel().getColumn(1).setMinWidth(150);
        tbPb.getColumnModel().getColumn(1).setMaxWidth(220);
        tbPb.getColumnModel().getColumn(2).setMinWidth(200);
        tbPb.getColumnModel().getColumn(2).setMaxWidth(250);
    }

    private int i = -1;
    private int y = -1;
    private boolean x = false;

    public void showTablePb(List<PhongBan> list) {
        tbModelPb.setRowCount(0);
        for (PhongBan o : list) {
            tbModelPb.addRow(new Object[]{o.getPhongBanID(), o.getTenPhongBan(), o.getMoTaPhongBan()});
        }
        i = -1;
    }

    public void showTableNv(List<NhanVien> list) {
        tbModelNv.setRowCount(0);
        for (NhanVien o : list) {
            tbModelNv.addRow(new Object[]{o.getNhanVienID(), o.getTenNhanVien(), o.getSdt(), o.getEmail(), o.getNgayTuyen()});
        }
        y = -1;
    }

    private void detailTable() {
        txtMaNv.setText(tbModelNv.getValueAt(y, 0) + "");
        txtTenNv.setText(tbModelNv.getValueAt(y, 1) + "");
        txtSdt.setText(tbModelNv.getValueAt(y, 2) + "");
        txtEmail.setText(tbModelNv.getValueAt(y, 3) + "");
        txtNgayTuyen.setText(tbModelNv.getValueAt(y, 4) + "");
    }

    private void clearForm() {
        txtMaNv.setText("0");
        txtTenNv.setText("");
        txtSdt.setText("");
        txtEmail.setText("");
        txtNgayTuyen.setText("");
        y = -1;
    }

    public PhongBanNhanVien getFormDataPbNv() {
        return new PhongBanNhanVien(0, Integer.parseInt(tbModelPb.getValueAt(i, 0) + ""), Integer.parseInt(tbModelNv.getValueAt(y, 0) + ""), "", "");
    }

    private void pcNhanVienVaoPhongBan() {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn một nhân viên!");
        clearForm();
        showTableNv(serviceNv.getArr());
        txtYeuCau.setText("");
        txtTenPbNv.setText("Chọn nhân viên:");
        x = true;
    }

    private void themNhanVien() {
        int c = JOptionPane.showConfirmDialog(this, "[Y] Thêm, [N] Thoát", "Thêm vào phòng ban: " + tbModelPb.getValueAt(i, 1) + "?", 0, 3);
        if (c == 0) {
            try {
                servicePbnv.add(getFormDataPbNv());
                JOptionPane.showMessageDialog(this, "Thêm thành công");
            } catch (HeadlessException e) {
                JOptionPane.showMessageDialog(this, "Thêm thất bại");
            } finally {
                showTableNv(servicePbnv.getNvTrongPb(Integer.parseInt(tbModelPb.getValueAt(i, 0) + "")));
                clearForm();
                txtYeuCau.setText("Nhân viên trong phòng ban:");
                txtTenPbNv.setText(tbModelPb.getValueAt(i, 1) + "");
                x = false;
            }
        } else {
            showTableNv(servicePbnv.getNvTrongPb(Integer.parseInt(tbModelPb.getValueAt(i, 0) + "")));
            clearForm();
            txtYeuCau.setText("Nhân viên trong phòng ban:");
            txtTenPbNv.setText(tbModelPb.getValueAt(i, 1) + "");
            x = false;
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtTenNv = new javax.swing.JTextField();
        txtSdt = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtNgayTuyen = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtMaNv = new javax.swing.JLabel();
        btnPhanCong = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnQuanLyPhongBan = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbNv = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbPb = new javax.swing.JTable();
        txtYeuCau = new javax.swing.JLabel();
        txtTenPbNv = new javax.swing.JLabel();
        btnShow = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();

        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel2.setText("Tên nhân viên:");

        jLabel3.setText("Số điện thoại:");

        jLabel4.setText("Email:");

        jLabel5.setText("Ngày tuyển:");

        jLabel8.setText("Mã nhân viên:");

        txtMaNv.setForeground(new java.awt.Color(0, 204, 0));
        txtMaNv.setText("0");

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

        btnQuanLyPhongBan.setText("Quản lý phòng ban");
        btnQuanLyPhongBan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuanLyPhongBanActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(28, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(btnPhanCong)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnXoa))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel8))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtNgayTuyen, javax.swing.GroupLayout.DEFAULT_SIZE, 156, Short.MAX_VALUE)
                                    .addComponent(txtEmail)
                                    .addComponent(txtSdt)
                                    .addComponent(txtTenNv)
                                    .addComponent(txtMaNv, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addGap(21, 21, 21))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(btnQuanLyPhongBan)
                        .addContainerGap())))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtMaNv))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTenNv, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSdt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtNgayTuyen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnPhanCong)
                    .addComponent(btnXoa))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 161, Short.MAX_VALUE)
                .addComponent(btnQuanLyPhongBan)
                .addContainerGap())
        );

        tbNv.setModel(new javax.swing.table.DefaultTableModel(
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
        tbNv.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbNvMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbNv);

        jLabel1.setText("Danh sách phòng ban:");

        tbPb.setModel(new javax.swing.table.DefaultTableModel(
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
        tbPb.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbPbMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tbPb);

        txtYeuCau.setText("Nhân viên trong phòng ban:");

        txtTenPbNv.setText(".........");

        btnShow.setText("Show");
        btnShow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnShowActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addComponent(btnShow))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 399, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 423, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(80, 80, 80))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(txtYeuCau)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtTenPbNv, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE)
                        .addComponent(btnShow))
                    .addComponent(txtTenPbNv)
                    .addComponent(txtYeuCau, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 415, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap())
        );

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("QUẢN LÝ PHÒNG BAN - NHÂN VIÊN");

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
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(64, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void tbNvMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbNvMouseClicked
        y = tbNv.getSelectedRow();
        detailTable();
        if (x) {
            themNhanVien();
        }
    }//GEN-LAST:event_tbNvMouseClicked

    private void tbPbMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbPbMouseClicked
        try {
            if (!x || i == -1) {
                i = tbPb.getSelectedRow();
                if (servicePbnv.getNvTrongPb(Integer.parseInt(tbModelPb.getValueAt(i, 0) + "")).isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Phòng ban đang trống");
                } else {
                    showTableNv(servicePbnv.getNvTrongPb(Integer.parseInt(tbModelPb.getValueAt(i, 0) + "")));
                    txtTenPbNv.setText(tbModelPb.getValueAt(i, 1) + "");
                }
            }
        } catch (NumberFormatException e) {

        }
    }//GEN-LAST:event_tbPbMouseClicked

    private void btnPhanCongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPhanCongActionPerformed
        if (i > -1) {
            pcNhanVienVaoPhongBan();
        } else {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn phòng ban");
        }
    }//GEN-LAST:event_btnPhanCongActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        if (y != -1) {
            int c = JOptionPane.showConfirmDialog(this, "[Y] Xóa, [N] Thoát", "Xác nhận xóa", 0, 3);
            if (c == 0) {
                try {
                    servicePbnv.deleteNhanVienTrongPhongBan(Integer.parseInt(tbModelPb.getValueAt(i, 0) + ""), Integer.parseInt(tbModelNv.getValueAt(y, 0) + ""));
                    JOptionPane.showMessageDialog(this, "Xóa thành công");
                } catch (HeadlessException e) {
                    JOptionPane.showMessageDialog(this, "Xóa thất bại");
                } finally {
                    showTableNv(servicePbnv.getNvTrongPb(Integer.parseInt(tbModelPb.getValueAt(i, 0) + "")));
                    txtTenPbNv.setText(tbModelPb.getValueAt(i, 1) + "");
                    i = -1;
                    clearForm();
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một dòng");
        }
    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnQuanLyPhongBanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuanLyPhongBanActionPerformed
        new QlPhongBan();
    }//GEN-LAST:event_btnQuanLyPhongBanActionPerformed

    private void btnShowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnShowActionPerformed
        showTablePb(servicePb.getArr());
    }//GEN-LAST:event_btnShowActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnPhanCong;
    private javax.swing.JButton btnQuanLyPhongBan;
    private javax.swing.JButton btnShow;
    private javax.swing.JButton btnXoa;
    private javax.swing.JLabel jLabel1;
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
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tbNv;
    private javax.swing.JTable tbPb;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JLabel txtMaNv;
    private javax.swing.JTextField txtNgayTuyen;
    private javax.swing.JTextField txtSdt;
    private javax.swing.JTextField txtTenNv;
    private javax.swing.JLabel txtTenPbNv;
    private javax.swing.JLabel txtYeuCau;
    // End of variables declaration//GEN-END:variables
}
