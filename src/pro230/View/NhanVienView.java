package pro230.View;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.HeadlessException;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import pro230.Model.NhanVien;
import pro230.Service.NhanVienService;

public class NhanVienView {

    private NhanVienService service;
    private List<NhanVien> arr;
    private NhanVien o;
    private int currentPage = 1;
    private final int itemsPerPage = 10;
    private int tongSoPage = 1;
    private JPanel listNV, profile, contentPanel;
    private final JPanel panelThongTin = new JPanel();
    private JButton selectPage;
    private JTabbedPane detailNV;
    private JTextField txtTen;
    private JTextField txtSDT;
    private JTextField txtEmail;
    private JTextField txtNgay;
    private JComboBox<String> cbTrangThai;
    private JLabel lbHinhEdit;
    private SimpleDateFormat sdf;
    private int i = -1;
    private File f;
    private JLabel lbHinh;

    private final MouseListener mlNV = new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {
            JPanel panel = (JPanel) e.getSource();
            panel.setBackground(Color.white);
            BorderLayout layout = (BorderLayout) profile.getLayout();
            profile.remove(layout.getLayoutComponent(BorderLayout.CENTER));
            i = Integer.valueOf(String.valueOf(panel.getClientProperty("id")));
            try {
                detailNhanVien();
            } catch (IOException ex) {
                Logger.getLogger(NhanVienView.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        @Override
        public void mouseEntered(MouseEvent e) {
            JPanel panel = (JPanel) e.getSource();
            panel.setBackground(Color.lightGray);

        }

        @Override
        public void mouseExited(MouseEvent e) {
            JPanel panel = (JPanel) e.getSource();
            panel.setBackground(Color.white);

        }
    };

    public NhanVienView() {
        panelThongTin.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                loadPage();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                loadPage();
            }
        });
    }

    private void showAnh(String urlAnh) throws IOException {
        lbHinh.setIcon(null);
        lbHinhEdit.setIcon(null);
        f = new File("src\\pro230\\icon\\" + urlAnh);
        Image img = ImageIO.read(f);
        lbHinh.setText("");
        lbHinhEdit.setText("");
        lbHinh.setIcon(new ImageIcon(img.getScaledInstance(135, 185, 0)));
        lbHinhEdit.setIcon(new ImageIcon(img.getScaledInstance(135, 185, 0)));
    }

    private void detailNhanVien() throws IOException {
        panelThongTin.removeAll();
        o = new NhanVien();
        for (NhanVien nhanVien : arr) {
            if (nhanVien.getNhanVienID() == i) {
                o = nhanVien;
            }
        }

        GridBagConstraints gbcProfile = new GridBagConstraints();

        JPanel panelLB = new JPanel();
        panelLB.setBackground(new Color(230, 230, 230));
        panelLB.setLayout(new GridBagLayout());

        panelThongTin.setLayout(new BorderLayout());
        panelThongTin.setBackground(new Color(230, 230, 230));
        panelThongTin.setPreferredSize(new Dimension(784, 700));

        // detail anh nv
        lbHinh = new JLabel();
        showAnh(o.getImg());

        JLabel ttID = new JLabel(": " + o.getNhanVienID());
        JLabel ttTen = new JLabel(": " + o.getTenNhanVien());
        JLabel ttSDT = new JLabel(": " + o.getSdt());
        JLabel ttEmail = new JLabel(": " + o.getEmail());
        JLabel ttNgay = new JLabel(": " + o.getNgayTuyen());
        JLabel ttTrangThai = new JLabel(": " + o.getTrangThai());

        txtTen.setText(o.getTenNhanVien());
        txtSDT.setText(o.getSdt());
        txtEmail.setText(o.getEmail());
        txtNgay.setText(o.getNgayTuyen() + "");
        int trangThai = 1;

        if (o.getTrangThai().equals("Đang làm việc")) {
            trangThai = 0;
        }
        cbTrangThai.setSelectedIndex(trangThai);

        gbcProfile.insets = new Insets(10, 3, 10, 3);
        gbcProfile.anchor = GridBagConstraints.WEST;

        gbcProfile.gridx = 0;
        gbcProfile.gridy = 0;
        panelLB.add(lbHinh, gbcProfile);

        gbcProfile.gridy = 1;
        panelLB.add(ttID, gbcProfile);

        gbcProfile.gridy = 2;
        panelLB.add(ttTen, gbcProfile);

        gbcProfile.gridy = 3;
        panelLB.add(ttSDT, gbcProfile);

        gbcProfile.gridy = 4;
        panelLB.add(ttEmail, gbcProfile);

        gbcProfile.gridy = 5;
        panelLB.add(ttNgay, gbcProfile);

        gbcProfile.gridy = 6;
        panelLB.add(ttTrangThai, gbcProfile);

        panelThongTin.add(panelLB, BorderLayout.WEST);
        profile.setBackground(new Color(230, 230, 230));
        profile.add(panelThongTin, BorderLayout.CENTER);
        profile.revalidate();
        profile.repaint();

    }

    private void clearForm() {
        txtTen.setText("");
        txtSDT.setText("");
        txtEmail.setText("");
        txtNgay.setText("");
        lbHinhEdit.setIcon(null);
        i = -1;
    }

    public NhanVien getFormData() {
        sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            return new NhanVien(o.getNhanVienID(), txtTen.getText(), txtSDT.getText(), txtEmail.getText(), sdf.parse(txtNgay.getText() + ""), f.getName(), cbTrangThai.getSelectedItem() + "");
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(detailNV, "Nhap date theo format: yyyy-mm-dd");
        }
        return null;
    }

    private boolean validateForm() {
        if (txtTen.getText().isBlank()) {
            txtTen.requestFocus();
            JOptionPane.showMessageDialog(contentPanel, "Vui lòng nhập tên");
            return false;
        }

        if (txtSDT.getText().isBlank()) {
            txtSDT.requestFocus();
            JOptionPane.showMessageDialog(contentPanel, "Vui lòng nhập số điện thoại");
            return false;
        }

        try {
            Double.parseDouble(txtSDT.getText());
        } catch (NumberFormatException e) {
            txtSDT.requestFocus();
            JOptionPane.showMessageDialog(contentPanel, "Số điện thoại phải là số");
            return false;
        }

        if (!txtSDT.getText().matches("\\d{10}")) {
            txtSDT.requestFocus();
            JOptionPane.showMessageDialog(contentPanel, "Vui lòng nhập số điện thoại 10 số");
            return false;
        }

        if (txtEmail.getText().isBlank()) {
            txtEmail.requestFocus();
            JOptionPane.showMessageDialog(contentPanel, "Vui lòng nhập email");
            return false;
        }

        try {
            sdf = new SimpleDateFormat("yyyy-MM-dd");
            sdf.parse(txtNgay.getText());
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(contentPanel, "Nhập ngày đúng theo định dạng: yyyy-mm-dd");
            return false;
        } finally {
            txtNgay.requestFocus();
        }
        return true;
    }

    public JPanel createNhanVienContent() {
        i = -1;
        service = new NhanVienService();
        arr = service.getArr();
        //Tao panel
        contentPanel = new JPanel();
        contentPanel.removeAll();
        contentPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(2, 2, 2, 2);
        contentPanel.setBackground(Color.LIGHT_GRAY);

        //Tao menu bar
        JMenuBar timMenu = new JMenuBar();
        timMenu.setPreferredSize(new Dimension(400, 100));
        timMenu.setMaximumSize(new Dimension(400, 100));
        timMenu.setMinimumSize(new Dimension(400, 100));

        JMenu themNV = new JMenu("Thêm nhân viên");
        themNV.setOpaque(true);
        themNV.setBackground(new Color(132, 93, 200));
        themNV.setForeground(Color.WHITE);
        themNV.setBorder(BorderFactory.createLineBorder(new Color(72, 61, 139), 2));

        themNV.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                themNV.setBackground(new Color(74, 20, 140));
                themNV.setForeground(Color.yellow);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                themNV.setBackground(new Color(132, 93, 200));
                themNV.setForeground(Color.white);
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                new ThemNv();
            }

        });

        timMenu.add(themNV);

        // Tạo tabbed pane
        detailNV = new JTabbedPane();
        detailNV.setPreferredSize(new Dimension(1270, 960));
        detailNV.setMinimumSize(new Dimension(1270, 960));
        detailNV.setMaximumSize(new Dimension(1270, 960));

        //Tao panel tabbed pane
        profile = new JPanel();
        profile.setLayout(new BorderLayout());
        profile.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));
        profile.setBackground(new Color(230, 230, 230));

        JPanel panelLB = new JPanel();
        panelLB.setLayout(new GridBagLayout());
        panelLB.setBackground(null);
        panelLB.setPreferredSize(new Dimension(200, 700));

        GridBagConstraints gbcProfile = new GridBagConstraints();
        gbcProfile.insets = new Insets(10, 3, 10, 3);
        gbcProfile.anchor = GridBagConstraints.EAST;
        gbcProfile.weightx = 0.3;

        JLabel lbID = new JLabel("ID");
        JLabel lbTenNV = new JLabel("Tên nhân viên");
        JLabel lbSDT = new JLabel("Số điện thoại");
        JLabel lbEmail = new JLabel("Email");
        JLabel lbNgayTuyen = new JLabel("Ngày tuyển vào");
        JLabel lbTrangThaiP = new JLabel("Trạng thái");

        lbID.setForeground(new Color(74, 74, 74));
        lbTenNV.setForeground(new Color(74, 74, 74));
        lbSDT.setForeground(new Color(74, 74, 74));
        lbEmail.setForeground(new Color(74, 74, 74));
        lbNgayTuyen.setForeground(new Color(74, 74, 74));
        lbID.setHorizontalAlignment(SwingConstants.RIGHT);

        //Add label
        JLabel jfakeAnh = new JLabel();
        jfakeAnh.setPreferredSize(new Dimension(135, 185));

        gbcProfile.gridx = 0;
        gbcProfile.gridy = 0;
        panelLB.add(jfakeAnh, gbcProfile);

        gbcProfile.gridy = 1;
        panelLB.add(lbID, gbcProfile);

        gbcProfile.gridy = 2;
        panelLB.add(lbTenNV, gbcProfile);

        gbcProfile.gridy = 3;
        panelLB.add(lbSDT, gbcProfile);

        gbcProfile.gridy = 4;
        panelLB.add(lbEmail, gbcProfile);

        gbcProfile.gridy = 5;
        panelLB.add(lbNgayTuyen, gbcProfile);

        gbcProfile.gridy = 6;
        panelLB.add(lbTrangThaiP, gbcProfile);

        profile.add(panelLB, BorderLayout.WEST);
        profile.add(panelThongTin, BorderLayout.CENTER);

        detailNV.add("Profile", profile);

        //Tao panel edit
        JPanel edit = new JPanel();
        edit.setLayout(new GridBagLayout());
        GridBagConstraints gbcEdit = new GridBagConstraints();
        gbcEdit.insets = new Insets(25, 5, 25, 5);
        gbcEdit.weightx = 0;
        gbcEdit.weighty = 0;

        //Tao label
        JLabel lbTenNVe = new JLabel("Tên nhân viên: ");
        JLabel lbSDTe = new JLabel("Số điện thoại: ");
        JLabel lbEmaile = new JLabel("Email: ");
        JLabel lbNgayTuyene = new JLabel("Ngày tuyển vào: ");
        JLabel lbTrangThai = new JLabel("Trạng thái: ");

        //Tao text field
        txtTen = new JTextField();
        txtSDT = new JTextField();
        txtEmail = new JTextField();
        txtNgay = new JTextField();
        lbHinhEdit = new JLabel();

        txtTen.setPreferredSize(new Dimension(200, 30));
        txtSDT.setPreferredSize(new Dimension(200, 30));
        txtEmail.setPreferredSize(new Dimension(200, 30));
        txtNgay.setPreferredSize(new Dimension(200, 30));
        lbHinhEdit.setPreferredSize(new Dimension(135, 185));

        //Tao combo box
        String[] trangThaiOptions = {"Đang làm việc", "Nghỉ làm việc"};
        cbTrangThai = new JComboBox<>(trangThaiOptions);
        cbTrangThai.setPreferredSize(new Dimension(200, 30));
        //Tao button
        JButton btnSua = new JButton("Sửa");
        JButton btnXoa = new JButton("Xóa");
        btnSua.addActionListener(e -> {
            if (i > -1) {
                int c = JOptionPane.showConfirmDialog(contentPanel, "[Y] Sửa, [N] Thoát", "Xác nhận sửa", 0, 3);
                if (c == 0) {
                    if (validateForm()) {
                        try {
                            service.update(getFormData());
                            JOptionPane.showMessageDialog(contentPanel, "Sửa thành công");
                        } catch (HeadlessException he) {
                            JOptionPane.showMessageDialog(contentPanel, "Sửa thất bại");
                        } finally {
                            clearForm();
                            loadPage();
                        }
                    }
                }
            } else {
                JOptionPane.showMessageDialog(contentPanel, "Vui lòng chọn một nhân viên");
            }
        });

        btnXoa.addActionListener(e -> {
            if (i > -1) {
                int c = JOptionPane.showConfirmDialog(contentPanel, "[Y] Xóa, [N] Thoát", "Xác nhận xóa", 0, 3);
                if (c == 0) {
                    try {
                        service.delete(o.getNhanVienID());
                        JOptionPane.showMessageDialog(contentPanel, "Xóa thành công");
                    } catch (HeadlessException he) {
                        JOptionPane.showMessageDialog(contentPanel, "Xóa thất bại");
                    } finally {
                        clearForm();
                        loadPage();
                    }
                }
            } else {
                JOptionPane.showMessageDialog(contentPanel, "Vui lòng chọn một nhân viên");
            }
        });

        // ghi nhan su kien an vao anh
        lbHinhEdit.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try {
                    JFileChooser chose = new JFileChooser("src\\pro230\\icon\\");
                    chose.showOpenDialog(null);
                    f = chose.getSelectedFile();
                    if (f == null) {
                        JOptionPane.showMessageDialog(contentPanel, "Vui lòng chọn file ảnh");
                    } else {
                        Image img = ImageIO.read(f);
                        lbHinh.setText("");
                        lbHinhEdit.setIcon(new ImageIcon(img.getScaledInstance(135, 185, 0)));
                    }
                } catch (IOException ex) {
                }
            }
        });

        //Add label cho text field
        gbcEdit.gridx = 0;
        gbcEdit.gridy = 0;
        gbcEdit.anchor = GridBagConstraints.EAST;

        JLabel jfakeAnh1 = new JLabel("Hình ảnh:");
        jfakeAnh.setPreferredSize(new Dimension(135, 185));

        edit.add(jfakeAnh1, gbcEdit);

        gbcEdit.gridy = 1;
        edit.add(lbTenNVe, gbcEdit);

        gbcEdit.gridy = 2;
        edit.add(lbSDTe, gbcEdit);

        gbcEdit.gridy = 3;
        edit.add(lbEmaile, gbcEdit);

        gbcEdit.gridy = 4;
        edit.add(lbNgayTuyene, gbcEdit);

        gbcEdit.gridy = 5;
        edit.add(lbTrangThai, gbcEdit);
        //Add text field va button
        gbcEdit.gridx = 1;
        gbcEdit.gridy = 0;
        edit.add(lbHinhEdit, gbcEdit);

        gbcEdit.gridy = 1;
        edit.add(txtTen, gbcEdit);

        gbcEdit.gridy = 2;
        edit.add(txtSDT, gbcEdit);

        gbcEdit.gridy = 3;
        edit.add(txtEmail, gbcEdit);

        gbcEdit.gridy = 4;
        edit.add(txtNgay, gbcEdit);

        gbcEdit.gridy = 5;
        edit.add(cbTrangThai, gbcEdit);

        gbcEdit.gridx = 2;
        gbcEdit.gridy = 0;
        gbcEdit.gridheight = 4;
        gbcEdit.insets = new Insets(25, 55, 25, 55);
        gbcEdit.gridy = 1;
        edit.add(btnSua, gbcEdit);

        gbcEdit.gridy = 2;
        edit.add(btnXoa, gbcEdit);

        detailNV.add("Edit", edit);

        //Add component
        gbc.weightx = 0.7;
        gbc.weighty = 1;
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.gridheight = 2;
        contentPanel.add(detailNV, gbc);

        gbc.weightx = 0.3;
        gbc.weighty = 0.8;
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridheight = 1;
        contentPanel.add(taoMenu(), gbc);

        gbc.weightx = 0.3;
        gbc.weighty = 0.2;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridheight = 1;
        contentPanel.add(timMenu, gbc);
        return contentPanel;
    }

    public JPanel taoMenu() {
        //Tao list nhan vien**
        //tao button duyet list*
        JButton next = new JButton("Next");
        JButton prev = new JButton("Prev");
        selectPage = new JButton("Page");

        prev.addActionListener((ActionEvent e) -> {
            if (currentPage > 1) {
                currentPage--;
                loadPage();
            }
        });
        next.addActionListener((ActionEvent e) -> {
            int totalPages = (int) Math.ceil((double) arr.size() / itemsPerPage);
            if (currentPage < totalPages) {
                currentPage++;
                loadPage();
            }
        });

        JPanel listBTNPanel = new JPanel();

        listBTNPanel.setPreferredSize(new Dimension(400, 40));
        listBTNPanel.setMinimumSize(new Dimension(400, 40));
        listBTNPanel.setMaximumSize(new Dimension(400, 40));

        listBTNPanel.add(prev);
        listBTNPanel.add(selectPage);
        listBTNPanel.add(next);

        //Tao panel list nhan vien
        JPanel nhanVienPanel = new JPanel();
        nhanVienPanel.setPreferredSize(new Dimension(400, 960));
        nhanVienPanel.setMinimumSize(new Dimension(400, 960));
        nhanVienPanel.setMaximumSize(new Dimension(400, 960));
        nhanVienPanel.setBackground(new Color(245, 245, 245));
        nhanVienPanel.setLayout(new BorderLayout(0, 2));

        nhanVienPanel.add(listBTNPanel, BorderLayout.SOUTH);

        //Tao panel list nhan vien*
        listNV = new JPanel();

        listNV.setPreferredSize(new Dimension(400, 920));
        listNV.setMinimumSize(new Dimension(400, 920));
        listNV.setMaximumSize(new Dimension(400, 920));
        listNV.setLayout(new GridLayout(10, 1));

        tongSoPage = (int) Math.ceil((double) arr.size() / 10);

        loadPage();

        nhanVienPanel.add(listNV, BorderLayout.CENTER);
        return nhanVienPanel;
    }

    private JPanel createNhanVienPanel(NhanVien o) {
        arr = service.getArr();
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setPreferredSize(new Dimension(388, 78));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
        panel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 2));

        // Ảnh nhân viên (Thay thế bằng ảnh thực tế)
        ImageIcon imageIcon = new ImageIcon("src\\pro230\\icon\\" + o.getImg()); // Đường dẫn ảnh
        Image image = imageIcon.getImage().getScaledInstance(50, 70, Image.SCALE_SMOOTH);
        JLabel imageLabel = new JLabel(new ImageIcon(image));
        imageLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 4));

        // Panel chứa thông tin nhân viên
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new GridLayout(2, 1)); // 2 hàng: Tên + vi tri
        infoPanel.setBackground(Color.WHITE);
        infoPanel.putClientProperty("id", o.getNhanVienID());
        infoPanel.addMouseListener(mlNV);

        JLabel nameLabel = new JLabel(o.getTenNhanVien() + " : " + o.getNhanVienID());
        nameLabel.setFont(new Font("Arial", Font.BOLD, 15));
        JLabel roleLabel = new JLabel(o.getEmail());
        roleLabel.setFont(new Font("Arial", Font.ITALIC, 13));
        roleLabel.setForeground(Color.GRAY);

        infoPanel.add(nameLabel);
        infoPanel.add(roleLabel);

        panel.add(imageLabel, BorderLayout.WEST); // Ảnh bên trái
        panel.add(infoPanel, BorderLayout.CENTER); // Thông tin bên phải

        return panel;
    }

    public void updateList(List<NhanVien> arr) {
        arr = this.arr;
        loadPage();
    }

    private void loadPage() {
        arr = service.getArr();
        listNV.removeAll();
        int start = (currentPage - 1) * itemsPerPage;
        int end = Math.min(start + itemsPerPage, arr.size());
        for (int y = start; y < end; y++) {
            NhanVien c = ((NhanVien) arr.get(y));
            listNV.add(createNhanVienPanel(c));
        }
        int emptyPanels = itemsPerPage - (end - start);
        for (int y = 0; y < emptyPanels; y++) {
            listNV.add(new JPanel());
        }
        selectPage.setText("Page: " + currentPage + " of " + tongSoPage);
        listNV.revalidate();
        listNV.repaint();
    }

}
