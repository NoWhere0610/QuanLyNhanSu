package pro230.View;

import pro230.Model.NhanVien;
import pro230.Service.BaoCaoService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.List;
import pro230.Model.PhongBan;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class BaoCaoView extends JPanel {

    private final BaoCaoService baoCaoService;
    private JLabel lblTongNhanVien;
    private JLabel lblNhanVienMoi;
    private JTable table;
    private DefaultTableModel model;
    private JComboBox<String> cboPhongBan;

    public BaoCaoView() {
        baoCaoService = new BaoCaoService();
        createContent();
        loadData();
    }

    private void createContent() {
        setLayout(new BorderLayout());

        // Header báo cáo
        JPanel topPanel = new JPanel(new GridLayout(1, 2));
        lblTongNhanVien = new JLabel("Tổng số nhân viên: ");
        lblNhanVienMoi = new JLabel("Nhân viên mới trong tháng: ");
        topPanel.add(lblTongNhanVien);
        topPanel.add(lblNhanVienMoi);
        add(topPanel, BorderLayout.NORTH);

        // Bảng hiển thị nhân viên
        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{"ID", "Tên", "SĐT", "Email", "Ngày tuyển vào", "Lương tổng", "Trạng thái"});
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        cboPhongBan = new JComboBox<>();
        List<PhongBan> pbList = baoCaoService.getAllPhongBan();
        for (PhongBan pb : pbList) {
            cboPhongBan.addItem(pb.getTenPhongBan());
        }
        cboPhongBan.addItem("Chưa chọn");
        cboPhongBan.setSelectedItem("Chưa chọn");
        JLabel lbPhongBan = new JLabel("Phòng ban: Chưa chọn");
        lbPhongBan.setPreferredSize(new Dimension(140, 30));
        lbPhongBan.setMinimumSize(new Dimension(140, 30));

        topPanel.add(lbPhongBan);
        topPanel.add(cboPhongBan);

        cboPhongBan.addActionListener(e -> {
            String selected = String.valueOf(cboPhongBan.getSelectedItem());
            if (selected != null) {
                for (PhongBan pb : pbList) {
                    if (pb.getTenPhongBan().equals(selected)) {
                        loadNhanVienTheoPhongBan(pb.getPhongBanID());
                    }
                }
            }
            if (cboPhongBan.getSelectedItem() != null && !cboPhongBan.getSelectedItem().equals("Chưa chọn")) {
                cboPhongBan.removeItem("Chưa chọn");
            }
            lbPhongBan.setText("Phòng ban: " + selected);
        });

        JPanel btnPanel = new JPanel();
        btnPanel.setLayout(new FlowLayout(FlowLayout.RIGHT, 0, 12));
        btnPanel.setPreferredSize(new Dimension(900, 60));

        JButton btnReset = new JButton("Reset");
        btnReset.setBackground(Color.white);
        btnReset.setPreferredSize(new Dimension(100, 30));

        btnReset.addActionListener((e) -> {
            loadData();
            cboPhongBan.addItem("Chưa chọn");
            cboPhongBan.setSelectedItem("Chưa chọn");
        });

        JButton btnExport = new JButton("Xuất Excel");
        btnExport.setBackground(Color.white);
        btnExport.setPreferredSize(new Dimension(120, 30));
        btnExport.addActionListener(e -> exportToExcel());
        btnPanel.add(btnExport);

        btnPanel.add(btnReset);
        add(btnPanel, BorderLayout.SOUTH);
    }

    private void loadNhanVienTheoPhongBan(int phongBanID) {
        List<NhanVien> list = baoCaoService.getNhanVienTheoPhongBan(phongBanID);
        model.setRowCount(0);
        DecimalFormat df = new DecimalFormat("#,###.##");
        for (NhanVien nv : list) {
            model.addRow(new Object[]{
                nv.getNhanVienID(),
                nv.getTenNhanVien(),
                nv.getSdt(),
                nv.getEmail(),
                nv.getNgayTuyen(),
                df.format(nv.getLuongTong()),
                nv.getTrangThai()
            });
        }
    }

    private void loadData() {
        // Load tổng số nhân viên
        int tongNV = baoCaoService.getTongSoNhanVien();
        lblTongNhanVien.setText("Tổng số nhân viên: " + tongNV);

        // Load số nhân viên mới trong tháng
        int moiTrongThang = baoCaoService.getNhanVienMoiTrongThangNay();
        lblNhanVienMoi.setText("Nhân viên mới trong tháng: " + moiTrongThang);

        // Load danh sách nhân viên
        List<NhanVien> list = baoCaoService.getAllNhanVien();
        model.setRowCount(0);
        DecimalFormat df = new DecimalFormat("#,###.##");
        for (NhanVien nv : list) {
            model.addRow(new Object[]{
                nv.getNhanVienID(),
                nv.getTenNhanVien(),
                nv.getSdt(),
                nv.getEmail(),
                nv.getNgayTuyen(),
                df.format(nv.getLuongTong()),
                nv.getTrangThai()
            });
        }
    }
    
    private void exportToExcel() {
    JFileChooser fileChooser = new JFileChooser();
    fileChooser.setDialogTitle("Chọn nơi lưu file Excel");
    int userSelection = fileChooser.showSaveDialog(this);
    if (userSelection == JFileChooser.APPROVE_OPTION) {
        File fileToSave = fileChooser.getSelectedFile();
        if (!fileToSave.getName().toLowerCase().endsWith(".xlsx")) {
            fileToSave = new File(fileToSave.getAbsolutePath() + ".xlsx");
        }

        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Danh sách nhân viên");

            // Tạo header
            Row headerRow = sheet.createRow(0);
            for (int i = 0; i < model.getColumnCount(); i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(model.getColumnName(i));
            }

            // Ghi dữ liệu
            for (int i = 0; i < model.getRowCount(); i++) {
                Row row = sheet.createRow(i + 1);
                for (int j = 0; j < model.getColumnCount(); j++) {
                    Object value = model.getValueAt(i, j);
                    Cell cell = row.createCell(j);
                    if (value instanceof Number) {
                        cell.setCellValue(((Number) value).doubleValue());
                    } else {
                        cell.setCellValue(value != null ? value.toString() : "");
                    }
                }
            }

            // Ghi file
            try (FileOutputStream fileOut = new FileOutputStream(fileToSave)) {
                workbook.write(fileOut);
            }

            JOptionPane.showMessageDialog(this, "Xuất Excel thành công: " + fileToSave.getAbsolutePath());
        } catch (IOException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi xuất Excel: " + ex.getMessage());
        }
    }
}

}
