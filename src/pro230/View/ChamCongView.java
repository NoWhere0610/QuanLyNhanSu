package pro230.View;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import static java.time.temporal.TemporalAdjusters.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JToggleButton;
import javax.swing.SwingConstants;
import javax.swing.Timer;
import javax.swing.UIManager;
import pro230.Model.NhanVien;
import pro230.Model.RoundedPanel;
import pro230.Service.ChamCongService;
import pro230.Service.LoginService;
import pro230.Service.NhanVienService;

public class ChamCongView extends JPanel {

    private final List<LocalDate> lichDate;
    private JPanel mainListPanel;
    private JPanel detailChamCongPanel;
    private final ChamCongService ccService = new ChamCongService();
    private final NhanVienService nvService = new NhanVienService();
    private final String main_view = "main";
    private final String cham_cong_view = "chamcong";
    private final CardLayout cardLayout;
    private final int truongPhongID;
    private String phongBanName = "";

    private Map<Integer, String> attendanceChanges;
    private static final DateTimeFormatter SQL_DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter DISPLAY_DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");


    public ChamCongView(LoginService loginService) {
         Font customFont = new Font("Arial", Font.PLAIN, 16);
         Font labelFont = new Font("Arial", Font.BOLD, 18);
         UIManager.put("Label.font", labelFont);
         UIManager.put("Button.font", customFont);
         UIManager.put("TextField.font", customFont);
         UIManager.put("TextArea.font", customFont);
         UIManager.put("Table.font", customFont);

        lichDate = new ArrayList<>();
        cardLayout = new CardLayout();
        truongPhongID = loginService.getIDNv();
        setLayout(cardLayout);

        attendanceChanges = new HashMap<>();

        phongBanName = ccService.getTenPB(truongPhongID);

        mainListPanel = createMainListContent();

        add(mainListPanel, main_view);
        cardLayout.show(this, main_view);
    }

    public JPanel createMainListContent() {
        JPanel containerPanel = new JPanel(new BorderLayout(5, 5));

        getDate();

        JPanel lichPanel = new JPanel();
        lichPanel.setLayout(new GridBagLayout());

        lichPanel.setMinimumSize(new Dimension(900, 1960));
        lichPanel.setMaximumSize(new Dimension(900, 2170));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTH;
        gbc.insets = new Insets(2, 10, 2, 10);
        gbc.weightx = 1.0;
        gbc.gridx = 0;

        RoundedPanel days;
        boolean headerAdded = false;

        for (int i = 0; i < lichDate.size(); i++) {
            LocalDate currentDate = lichDate.get(i);

            if (!headerAdded) {
                gbc.gridy = 0;
                gbc.weighty = 0;
                lichPanel.add(createListHeaderPanel(), gbc);
                headerAdded = true;
            }
            gbc.gridy++;

             String dailyStatus = ccService.checkChamCongStatusForDate(truongPhongID, currentDate);

            days = new RoundedPanel(15);
            days.setPreferredSize(new Dimension(810, 70));
            days.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 5));
            days.setName(String.valueOf(i));
            days.setBackground(Color.lightGray);

            Font customFont = new Font("Arial", Font.PLAIN, 16);

            JLabel lbPhongBan = new JLabel(phongBanName);
            JLabel lbDays = new JLabel(currentDate.format(DISPLAY_DATE_FORMATTER));
            JLabel lbGioLam = new JLabel("7:30");
            JLabel lbGioTan = new JLabel("17:00");
            JLabel lbTrangThai = new JLabel(dailyStatus);

            lbPhongBan.setFont(customFont);
            lbDays.setFont(customFont);
            lbGioLam.setFont(customFont);
            lbGioTan.setFont(customFont);
            lbTrangThai.setFont(customFont);

            lbPhongBan.setPreferredSize(new Dimension(150, 50));
            lbDays.setPreferredSize(new Dimension(120, 50));
            lbGioLam.setPreferredSize(new Dimension(100, 50));
            lbGioTan.setPreferredSize(new Dimension(70, 50));
            lbTrangThai.setPreferredSize(new Dimension(170, 50));

            lbPhongBan.setHorizontalAlignment(SwingConstants.CENTER);
            lbDays.setHorizontalAlignment(SwingConstants.CENTER);
            lbGioLam.setHorizontalAlignment(SwingConstants.CENTER);
            lbGioTan.setHorizontalAlignment(SwingConstants.CENTER);
            lbTrangThai.setHorizontalAlignment(SwingConstants.CENTER);


            JButton btnChamCong = new JButton("Chấm công");
            btnChamCong.setPreferredSize(new Dimension(120, 50));
            btnChamCong.setName(String.valueOf(i));

            btnChamCong.addActionListener((e) -> {
                JButton btn = (JButton) e.getSource();
                int index = Integer.parseInt(btn.getName());
                LocalDate selectedDate = lichDate.get(index);

                detailChamCongPanel = createChamCongDetailPanel(nvService.getArr(truongPhongID), selectedDate);
                add(detailChamCongPanel, cham_cong_view);
                cardLayout.show(ChamCongView.this, cham_cong_view);
            });

            LocalDate today = LocalDate.now();
            if (currentDate.isBefore(today) || dailyStatus.equals("Đã chấm công")) {
                 btnChamCong.setEnabled(false);
                 if (currentDate.isBefore(today)) {
                     btnChamCong.setText("Đã quá hạn");
                 } else {
                     btnChamCong.setText("Đã chấm");
                 }
            }
            days.add(lbPhongBan);
            days.add(lbDays);
            days.add(lbGioLam);
            days.add(lbGioTan);
            days.add(lbTrangThai);
            days.add(btnChamCong);

            gbc.weighty = 0;
            lichPanel.add(days, gbc);
        }

        gbc.gridy++;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        JPanel filler = new JPanel();
        filler.setOpaque(false);
        lichPanel.add(filler, gbc);


        JScrollPane jScrollPane = new JScrollPane(lichPanel, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane.setPreferredSize(new Dimension(850, 400));
        jScrollPane.getVerticalScrollBar().setUnitIncrement(25);
        jScrollPane.setBorder(null);

        JPanel header = new JPanel();
        header.setPreferredSize(new Dimension(500, 40));
        header.setBackground(Color.white);
        header.setLayout(new FlowLayout(FlowLayout.CENTER));
        JLabel lbHeader = new JLabel("DANH SÁCH CHẤM CÔNG");
        header.add(lbHeader);

        containerPanel.add(header, BorderLayout.NORTH);
        containerPanel.add(jScrollPane, BorderLayout.CENTER);

        return containerPanel;
    }

    private JPanel createListHeaderPanel() {
        JPanel headerPanel = new RoundedPanel(15);
        headerPanel.setPreferredSize(new Dimension(810, 70));
        headerPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 5));
        headerPanel.setBackground(Color.decode("#A1CAF1"));

        JLabel lbTenPB = new JLabel("<html>Phòng ban</html>");
        JLabel lbNgay = new JLabel("<html>Ngày</html>");
        JLabel lbGioVaoLam = new JLabel("<html><div style='text-align: center;'>Giờ<br>vào</div></html>");
        JLabel lbGioTanLam = new JLabel("<html><div style='text-align: center;'>Giờ<br>tan</div></html>");
        JLabel lbTenTrangThai = new JLabel("<html>Trạng thái</html>");
        JLabel lbHanhDong = new JLabel("<html>Hành động</html>");

        lbTenPB.setPreferredSize(new Dimension(150, 50));
        lbNgay.setPreferredSize(new Dimension(120, 50));
        lbGioVaoLam.setPreferredSize(new Dimension(100, 50));
        lbGioTanLam.setPreferredSize(new Dimension(70, 50));
        lbTenTrangThai.setPreferredSize(new Dimension(170, 50));
        lbHanhDong.setPreferredSize(new Dimension(120, 50));

        lbTenPB.setHorizontalAlignment(SwingConstants.CENTER);
        lbNgay.setHorizontalAlignment(SwingConstants.CENTER);
        lbGioVaoLam.setHorizontalAlignment(SwingConstants.CENTER);
        lbGioTanLam.setHorizontalAlignment(SwingConstants.CENTER);
        lbTenTrangThai.setHorizontalAlignment(SwingConstants.CENTER);
        lbHanhDong.setHorizontalAlignment(SwingConstants.CENTER);

        headerPanel.add(lbTenPB);
        headerPanel.add(lbNgay);
        headerPanel.add(lbGioVaoLam);
        headerPanel.add(lbGioTanLam);
        headerPanel.add(lbTenTrangThai);
        headerPanel.add(lbHanhDong);

        return headerPanel;
    }

    public JPanel createChamCongDetailPanel(List<NhanVien> nvlist, LocalDate selectedDate) {
        attendanceChanges.clear();

        JPanel containerPanel = new JPanel(new BorderLayout(5, 5));

        JPanel chamCongPanel = new JPanel();
        chamCongPanel.setLayout(new GridBagLayout());

        JScrollPane jScrollPane = new JScrollPane(chamCongPanel, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane.getVerticalScrollBar().setUnitIncrement(25);
        jScrollPane.setBorder(null);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JPanel nhanVienPanel;
        String displayDate = selectedDate.format(DISPLAY_DATE_FORMATTER);
        String sqlDate = selectedDate.format(SQL_DATE_FORMATTER);

        JPanel thongTinPanel = new RoundedPanel(15);
        thongTinPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 5));
        thongTinPanel.setPreferredSize(new Dimension(690, 70));
        thongTinPanel.setBackground(Color.decode("#A1CAF1"));

        JLabel lbHeaderID = new JLabel("ID NV");
        JLabel lbHeaderTenNV = new JLabel("Tên Nhân Viên");
        JLabel lbHeaderNgay = new JLabel("Ngày");
        JLabel lbHeaderTrangThai = new JLabel("Trạng Thái");
        JLabel lbHeaderAction = new JLabel("Check");

        lbHeaderID.setPreferredSize(new Dimension(70, 50));
        lbHeaderTenNV.setPreferredSize(new Dimension(200, 50));
        lbHeaderNgay.setPreferredSize(new Dimension(100, 50));
        lbHeaderTrangThai.setPreferredSize(new Dimension(130, 50));
        lbHeaderAction.setPreferredSize(new Dimension(120, 50));

        lbHeaderID.setHorizontalAlignment(SwingConstants.CENTER);
        lbHeaderTenNV.setHorizontalAlignment(SwingConstants.LEFT);
        lbHeaderNgay.setHorizontalAlignment(SwingConstants.CENTER);
        lbHeaderTrangThai.setHorizontalAlignment(SwingConstants.CENTER);
        lbHeaderAction.setHorizontalAlignment(SwingConstants.CENTER);

        thongTinPanel.add(lbHeaderID);
        thongTinPanel.add(lbHeaderTenNV);
        thongTinPanel.add(lbHeaderNgay);
        thongTinPanel.add(lbHeaderTrangThai);
        thongTinPanel.add(lbHeaderAction);

        gbc.gridy = 0;
        gbc.weighty = 0;
        chamCongPanel.add(thongTinPanel, gbc);
        gbc.gridy++;
        Map<Integer, String> existingData = ccService.getChamCongForDate(selectedDate, nvlist);

        Font customFont = new Font("Arial", Font.PLAIN, 16);
        for (NhanVien nhanVien : nvlist) {
            nhanVienPanel = new RoundedPanel(15);
            nhanVienPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 5));
            nhanVienPanel.setPreferredSize(new Dimension(690, 70));
            nhanVienPanel.setBackground(Color.lightGray);

            JLabel lbIDNhanVien = new JLabel(String.valueOf(nhanVien.getNhanVienID()));
            JLabel lbTenNhanVien = new JLabel(nhanVien.getTenNhanVien());
            JLabel lbNgay = new JLabel(displayDate);
            JLabel lbTrangThai = new JLabel("Chưa chấm công");

            lbIDNhanVien.setPreferredSize(new Dimension(70, 50));
            lbTenNhanVien.setPreferredSize(new Dimension(200, 50));
            lbNgay.setPreferredSize(new Dimension(100, 50));
            lbTrangThai.setPreferredSize(new Dimension(130, 50));

            lbIDNhanVien.setHorizontalAlignment(SwingConstants.CENTER);
            lbTenNhanVien.setHorizontalAlignment(SwingConstants.LEFT);
            lbNgay.setHorizontalAlignment(SwingConstants.CENTER);
            lbTrangThai.setHorizontalAlignment(SwingConstants.CENTER);

            lbIDNhanVien.setFont(customFont);
            lbTenNhanVien.setFont(customFont);
            lbNgay.setFont(customFont);
            lbTrangThai.setFont(customFont);

            JToggleButton btnChamCong = new JToggleButton("Vắng");
            btnChamCong.setPreferredSize(new Dimension(120, 50));

            int currentNhanVienID = nhanVien.getNhanVienID();
            if (existingData.containsKey(currentNhanVienID)) {
                String status = existingData.get(currentNhanVienID);
                if (status != null && status.equals("Đã có mặt")) {
                    btnChamCong.setSelected(true);
                    btnChamCong.setText("Có mặt");
                    lbTrangThai.setText("Đã có mặt");
                } else {
                     lbTrangThai.setText(status);
                     btnChamCong.setEnabled(false);
                }
            } else {
                 lbTrangThai.setText("Chưa chấm công");
            }

            btnChamCong.addActionListener((e) -> {
                JToggleButton source = (JToggleButton) e.getSource();
                String currentStatus;
                if (source.isSelected()) {
                    source.setText("Có mặt");
                    currentStatus = "Đã có mặt";
                    lbTrangThai.setText(currentStatus);
                } else {
                    source.setText("Vắng");
                    currentStatus = "Vắng mặt"; 
                    lbTrangThai.setText(currentStatus);
                }
                attendanceChanges.put(currentNhanVienID, currentStatus);
                System.out.println("Staged: NV_ID=" + currentNhanVienID + ", Status=" + currentStatus);
            });

            nhanVienPanel.add(lbIDNhanVien);
            nhanVienPanel.add(lbTenNhanVien);
            nhanVienPanel.add(lbNgay);
            nhanVienPanel.add(lbTrangThai);
            nhanVienPanel.add(btnChamCong);

            gbc.weighty = 0;
            chamCongPanel.add(nhanVienPanel, gbc);
            gbc.gridy++;
        }

        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        JPanel filler = new JPanel();
        filler.setOpaque(false);
        chamCongPanel.add(filler, gbc);


        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));

        JButton btnBack = new JButton("Quay lại");
        btnBack.addActionListener(e -> {
             if (!attendanceChanges.isEmpty()) {
                 int result = JOptionPane.showConfirmDialog(
                         ChamCongView.this,
                         "Bạn có thay đổi chưa lưu. Bạn có chắc muốn quay lại?",
                         "Xác nhận quay lại",
                         JOptionPane.YES_NO_OPTION);
                 if (result != JOptionPane.YES_OPTION) {
                     return;
                 }
             }
              refreshMainListView();
             cardLayout.show(ChamCongView.this, main_view);
        });


        JButton btnXacNhanChamCong = new JButton("Xác nhận Chấm công");
        btnXacNhanChamCong.addActionListener(e -> {
            if (attendanceChanges.isEmpty()) {
                JOptionPane.showMessageDialog(ChamCongView.this, "Không có thay đổi nào để lưu.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            int result = JOptionPane.showConfirmDialog(
                    ChamCongView.this,
                    "Xác nhận lưu các thay đổi chấm công cho ngày " + displayDate + "?",
                    "Xác nhận lưu",
                    JOptionPane.YES_NO_OPTION);

            if (result == JOptionPane.YES_OPTION) {
                try {
                    ccService.saveAttendanceChanges(attendanceChanges, sqlDate);
                    JOptionPane.showMessageDialog(ChamCongView.this, "Đã lưu chấm công thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
                    attendanceChanges.clear();
                     refreshMainListView();
                    cardLayout.show(ChamCongView.this, main_view);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(ChamCongView.this, "Lỗi khi lưu chấm công:\n" + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace();
                }
            }
        });

        buttonPanel.add(btnBack);
        buttonPanel.add(btnXacNhanChamCong);

        containerPanel.add(jScrollPane, BorderLayout.CENTER);
        containerPanel.add(buttonPanel, BorderLayout.SOUTH);
        return containerPanel;
    }

    private void refreshMainListView() {
         remove(mainListPanel);
         mainListPanel = createMainListContent();
         add(mainListPanel, main_view);
         revalidate();
         repaint();
    }

    public void getDate() {
        lichDate.clear();
        LocalDate startDate = LocalDate.now().with(firstDayOfMonth());
        LocalDate endDate = LocalDate.now().with(lastDayOfMonth()).plusDays(1);

        for (LocalDate date = startDate; date.isBefore(endDate); date = date.plusDays(1)) {
            String dayOfWeek = String.valueOf(date.getDayOfWeek());
            if (!dayOfWeek.equalsIgnoreCase("SATURDAY") && !dayOfWeek.equalsIgnoreCase("SUNDAY")) {
                lichDate.add(date);
            }
        }
    }
}