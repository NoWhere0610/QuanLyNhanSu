package pro230.View;

import java.awt.HeadlessException;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.text.NumberFormat;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import pro230.Model.Luong;
import pro230.Model.NhanVien;
import pro230.Service.LuongService;
import pro230.Service.NhanVienService;

public class LuongView extends javax.swing.JPanel {

    private final DefaultTableModel tbModel;
    private final NhanVienService service;
    private final LuongService lservice;
    private final NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));

    public LuongView() {
        initComponents();
        service = new NhanVienService();
        lservice = new LuongService();
        tbModel = (DefaultTableModel) tb.getModel();
        tbModel.setColumnIdentifiers(new String[]{"ID", "Tên nhân viên", "SĐT", "Email"});
        showTable(service.getArr());
        tb.getColumnModel().getColumn(0).setMaxWidth(35);
        tb.getColumnModel().getColumn(1).setMinWidth(200);
        tb.getColumnModel().getColumn(1).setMaxWidth(300);
        tb.getColumnModel().getColumn(2).setMinWidth(100);
        tb.getColumnModel().getColumn(2).setMaxWidth(150);
        txtThang.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("MM/yyyy")));
        formatCurrency(txtLuongTheoThang);
        formatCurrency(txtLuongThuong);
        formatCurrency(txtLuongCoSo);
        formatCurrency(txtThuongSanPham);
        formatCurrency(txtLuongTong);
    }

    int i = -1;

    public void showTable(List<NhanVien> list) {
        tbModel.setRowCount(0);
        for (NhanVien o : list) {
            tbModel.addRow(new Object[]{o.getNhanVienID(), o.getTenNhanVien(), o.getSdt(), o.getEmail()});
        }
        i = -1;
    }

    private void detailTable() {
        if (lservice.getLuong(Integer.parseInt(tbModel.getValueAt(i, 0) + "")) == null) {
            txtTenNV.setText(tbModel.getValueAt(i, 1) + "");
            txtLuongTheoThang.setText("Chưa có dữ liệu");
            txtLuongThuong.setText("Chưa có dữ liệu");
            txtLuongCoSo.setText("Chưa có dữ liệu");
            txtThuongSanPham.setText("Chưa có dữ liệu");
            txtLuongTong.setText("Chưa có dữ liệu");
            btnGr.clearSelection();
        } else {
            txtTenNV.setText(tbModel.getValueAt(i, 1) + "");
            txtLuongTheoThang.setText(format.format(lservice.getLuong(Integer.parseInt(tbModel.getValueAt(i, 0) + "")).getLuongTheoThang()));
            txtLuongThuong.setText(format.format(lservice.getLuong(Integer.parseInt(tbModel.getValueAt(i, 0) + "")).getLuongThuong()));
            txtLuongCoSo.setText(format.format(lservice.getLuong(Integer.parseInt(tbModel.getValueAt(i, 0) + "")).getLuongCoSo()));
            txtThuongSanPham.setText(format.format(lservice.getLuong(Integer.parseInt(tbModel.getValueAt(i, 0) + "")).getThuongSanPham()));
            txtLuongTong.setText(format.format(lservice.getLuong(Integer.parseInt(tbModel.getValueAt(i, 0) + "")).getLuongTong()));
            if ((lservice.getLuong(Integer.parseInt(tbModel.getValueAt(i, 0) + "")).getTrangThai()).equalsIgnoreCase("Đã Trả")) {
                rdDaTra.setSelected(true);
            } else {
                rdChuaTra.setSelected(true);
            }
        }

    }

    private void clearForm() {
        txtTenNV.setText("...");
        txtLuongTheoThang.setText("");
        txtLuongThuong.setText("");
        txtLuongCoSo.setText("");
        txtThuongSanPham.setText("");
        txtLuongTong.setText("");
        btnGr.clearSelection();
        i = -1;
    }

    private void formatCurrency(JTextField textField) {
        textField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                String text = textField.getText().replaceAll("[^0-9]", "");
                if (text.isEmpty()) {
                    textField.setText(format.format(0));
                    return;
                }
                double value = Double.parseDouble(text);
                textField.setText(format.format(value));
            }

            @Override
            public void focusGained(FocusEvent e) {
                // Khi click vào thì hiển thị dạng số cho dễ nhập
                String text = textField.getText().replaceAll("[^0-9]", "");
                textField.setText(text);
            }
        });
    }

    private double parseCurrency(String text) {
        try {
            Number number = format.parse(text);
            return number.doubleValue();
        } catch (ParseException e) {
            return 0.0;
        }
    }

    private double luongTong() {
        return (double) (parseCurrency(txtLuongTheoThang.getText()) + parseCurrency(txtLuongThuong.getText()) + parseCurrency(txtThuongSanPham.getText()));
    }

    public Luong getFormData() {
        String trangThai = "Chưa Trả";
        if (rdDaTra.isSelected()) {
            trangThai = "Đã Trả";
        }
        return new Luong(lservice.getLuong(Integer.parseInt(tbModel.getValueAt(i, 0) + "")).getLuongID(), Integer.parseInt(tbModel.getValueAt(i, 0) + ""), parseCurrency(txtLuongTheoThang.getText()), parseCurrency(txtLuongThuong.getText()), parseCurrency(txtLuongCoSo.getText()), parseCurrency(txtThuongSanPham.getText()), luongTong(), trangThai);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnGr = new javax.swing.ButtonGroup();
        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtLuongThuong = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtLuongCoSo = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        rdDaTra = new javax.swing.JRadioButton();
        rdChuaTra = new javax.swing.JRadioButton();
        jLabel8 = new javax.swing.JLabel();
        txtTenNV = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        txtLuongTong = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtThang = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        btnSua = new javax.swing.JButton();
        txtLuongTheoThang = new javax.swing.JTextField();
        txtThuongSanPham = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tb = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();

        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel2.setText("Lương theo tháng:");

        txtLuongThuong.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtLuongThuongKeyReleased(evt);
            }
        });

        jLabel3.setText("Lương thưởng:");

        jLabel4.setText("Lương cơ sở:");

        jLabel5.setText("Thưởng sản phẩm:");

        btnGr.add(rdDaTra);
        rdDaTra.setText("Đã trả");

        btnGr.add(rdChuaTra);
        rdChuaTra.setText("Chưa trả");

        jLabel8.setText("Tên nhân viên:");

        txtTenNV.setForeground(new java.awt.Color(0, 204, 0));
        txtTenNV.setText(".........................");

        jLabel9.setText("Tổng lương:");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 0, 0));
        jLabel6.setText("Lương tháng: ");

        txtThang.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txtThang.setForeground(new java.awt.Color(255, 0, 0));
        txtThang.setText("......");

        jLabel10.setText("Trạng thái:");

        btnSua.setText("Cập nhật");
        btnSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaActionPerformed(evt);
            }
        });

        txtLuongTheoThang.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtLuongTheoThangKeyReleased(evt);
            }
        });

        txtThuongSanPham.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtThuongSanPhamKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtThang))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel4)
                            .addComponent(jLabel3)
                            .addComponent(jLabel2)
                            .addComponent(jLabel5)
                            .addComponent(jLabel8)
                            .addComponent(jLabel9)
                            .addComponent(jLabel10))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(rdDaTra)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(rdChuaTra))
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(btnSua)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtTenNV)
                                    .addComponent(txtLuongCoSo, javax.swing.GroupLayout.DEFAULT_SIZE, 176, Short.MAX_VALUE)
                                    .addComponent(txtLuongThuong)
                                    .addComponent(txtLuongTong, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(txtThuongSanPham)))
                            .addComponent(txtLuongTheoThang))))
                .addContainerGap(86, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtThang))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtTenNV))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtLuongTheoThang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel3)
                    .addComponent(txtLuongThuong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtLuongCoSo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtThuongSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txtLuongTong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rdDaTra)
                    .addComponent(rdChuaTra)
                    .addComponent(jLabel10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSua)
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

        jLabel1.setText("Danh sách nhân viên:");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 538, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 419, Short.MAX_VALUE))
                .addContainerGap(71, Short.MAX_VALUE))
        );

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(0, 0, 0));
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel11.setText("QUẢN LÝ LƯƠNG");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel11)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
                .addContainerGap(34, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void tbMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbMouseClicked
        i = tb.getSelectedRow();
        detailTable();
    }//GEN-LAST:event_tbMouseClicked

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        if (i != -1) {
            int c = JOptionPane.showConfirmDialog(this, "[Y] Sửa, [N] Thoát", "Xác nhận lại:", 0, 3);
            if (c == 0) {
                try {
                    if (lservice.getLuong(Integer.parseInt(tbModel.getValueAt(i, 0) + "")) == null) {
                        String trangThai = "Chưa Trả";
                        if (rdDaTra.isSelected()) {
                            trangThai = "Đã Trả";
                        }
                        lservice.add(new Luong(0, Integer.parseInt(tbModel.getValueAt(i, 0) + ""), parseCurrency(txtLuongTheoThang.getText()), parseCurrency(txtLuongThuong.getText()), parseCurrency(txtLuongCoSo.getText()), parseCurrency(txtThuongSanPham.getText()), luongTong(), trangThai));
                        JOptionPane.showMessageDialog(this, "Thêm DL thành công");
                    } else {
                        lservice.update(getFormData());
                        JOptionPane.showMessageDialog(this, "Sửa thành công");
                    }
                } catch (HeadlessException e) {
                    JOptionPane.showMessageDialog(this, "Sửa thất bại");
                } finally {
                    showTable(service.getArr());
                    clearForm();
                }
            }
        } else {
            clearForm();
            JOptionPane.showMessageDialog(this, "Hãy chọn một dòng trên bảng!");
        }
    }//GEN-LAST:event_btnSuaActionPerformed

    private void txtLuongThuongKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtLuongThuongKeyReleased
        try {
            txtLuongTong.setText(format.format((Double.parseDouble(txtLuongThuong.getText()) + parseCurrency(txtLuongTheoThang.getText()) + parseCurrency(txtThuongSanPham.getText()))));
        } catch (NumberFormatException e) {
        }
    }//GEN-LAST:event_txtLuongThuongKeyReleased

    private void txtLuongTheoThangKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtLuongTheoThangKeyReleased
        try {
            txtLuongTong.setText(format.format((Double.parseDouble(txtLuongTheoThang.getText()) + parseCurrency(txtLuongThuong.getText()) + parseCurrency(txtThuongSanPham.getText()))));
        } catch (NumberFormatException e) {
        }
    }//GEN-LAST:event_txtLuongTheoThangKeyReleased

    private void txtThuongSanPhamKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtThuongSanPhamKeyReleased
        try {
            txtLuongTong.setText(format.format((Double.parseDouble(txtThuongSanPham.getText()) + parseCurrency(txtLuongThuong.getText()) + parseCurrency(txtLuongTheoThang.getText()))));
        } catch (NumberFormatException e) {
        }
    }//GEN-LAST:event_txtThuongSanPhamKeyReleased


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup btnGr;
    private javax.swing.JButton btnSua;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JRadioButton rdChuaTra;
    private javax.swing.JRadioButton rdDaTra;
    private javax.swing.JTable tb;
    private javax.swing.JTextField txtLuongCoSo;
    private javax.swing.JTextField txtLuongTheoThang;
    private javax.swing.JTextField txtLuongThuong;
    private javax.swing.JTextField txtLuongTong;
    private javax.swing.JLabel txtTenNV;
    private javax.swing.JLabel txtThang;
    private javax.swing.JTextField txtThuongSanPham;
    // End of variables declaration//GEN-END:variables

}
