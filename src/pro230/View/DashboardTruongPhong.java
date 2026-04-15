package pro230.View;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.Timer;
import pro230.Service.LoginService;
import pro230.Service.UserService;

public class DashboardTruongPhong extends javax.swing.JFrame {

    private JPanel menuPanel, headerPanel;
    private JLabel menulb;
    private final NhanVienView nvView;

    private final LoginService loginService;
    private final UserService userService;

    public DashboardTruongPhong(LoginService loginService) {
        ImageIcon imageIcon = new ImageIcon("src\\pro230\\icon\\" + "logopm.png"); // Đường dẫn ảnh
        Image image = imageIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        this.setIconImage(image);
        this.loginService = loginService;
        new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                JPanel panel = (JPanel) e.getSource();
                panel.setBackground(Color.red);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                JPanel panel = (JPanel) e.getSource();
                panel.setBackground(Color.white);
            }
        };
        nvView = new NhanVienView();
        userService = new UserService();
        setTitle("Quản lý nhân sự");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setSize(1300, 800);
        setLocationRelativeTo(null);
        createMenu();
        createHeader();
        JPanel dummyPanel = new JPanel();
        add(dummyPanel, BorderLayout.CENTER);
        add(menuPanel, BorderLayout.WEST);
        add(headerPanel, BorderLayout.NORTH);
        revalidate();
        repaint();
    }

    public void createMenu() {
        //Tao menu
        menuPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                int width = getWidth();
                int height = getHeight();
                GradientPaint gp = new GradientPaint(0, 0, Color.decode("#1CB5E0"), 0, height, Color.decode("#1A1A8E"));
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2d.fillRect(0, 0, width, height);
            }
        };

        menuPanel.setMinimumSize(new Dimension(250, getHeight()));
        menuPanel.setMaximumSize(new Dimension(250, getHeight()));
        menuPanel.setPreferredSize(new Dimension(250, getHeight()));
        menuPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(0, 0, 2, 0);
        gbc.weightx = 1.0;
        menuPanel.setBackground(new Color(24, 32, 102));

        //Tao label
        menulb = new JLabel("Menu");
        menulb.setBackground(new Color(26, 45, 110, 40));
        menulb.setForeground(Color.WHITE);
        menulb.setOpaque(true);
        menulb.setHorizontalAlignment(SwingConstants.CENTER);
        menulb.setVerticalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weighty = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;

        menuPanel.add(menulb, gbc);
        gbc.gridy = 1;

        //Tao button
        String[] buttonNames = {"Nhân viên", "Chấm công", "Phòng ban", "Phân công", "Nghỉ phép", "Báo cáo"};
        for (String buttonName : buttonNames) {
            JButton btnWindows = new JButton(buttonName) {
                @Override
                protected void paintComponent(Graphics g) {
                    if (getBackground().getAlpha() > 0) {
                        g.setColor(getBackground());
                        g.fillRect(0, 0, getWidth(), getHeight());
                    }
                    super.paintComponent(g);
                }
            };

            btnWindows.setFocusPainted(false);
            btnWindows.setContentAreaFilled(false);
            btnWindows.setBorderPainted(false);
            btnWindows.setOpaque(false);
            btnWindows.setForeground(Color.WHITE);
            btnWindows.setHorizontalAlignment(SwingConstants.LEFT);
            btnWindows.setPreferredSize(new Dimension(250, 70));

            Color transparentColor = new Color(0, 0, 0, 0);
            Color hoverColor = new Color(227, 242, 253, 180);

            btnWindows.setBackground(transparentColor);

            final int animationSteps = 10;
            final Timer colorTimer = new Timer(20, null);

            btnWindows.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent evt) {
                    stopAndClearTimer();

                    final int[] currentStep = {0};
                    colorTimer.addActionListener(e -> {
                        float ratio = (float) currentStep[0] / animationSteps;
                        int alpha = (int) (hoverColor.getAlpha() * ratio);
                        Color intermediate = new Color(
                                hoverColor.getRed(),
                                hoverColor.getGreen(),
                                hoverColor.getBlue(),
                                alpha
                        );
                        btnWindows.setBackground(intermediate);
                        currentStep[0]++;

                        if (currentStep[0] > animationSteps) {
                            colorTimer.stop();
                        }
                    });

                    colorTimer.start();
                    btnWindows.setForeground(Color.YELLOW);
                    btnWindows.setCursor(new Cursor(Cursor.HAND_CURSOR));
                }

                @Override
                public void mouseExited(MouseEvent evt) {
                    stopAndClearTimer();

                    final int[] currentStep = {0};
                    Color startColor = btnWindows.getBackground();
                    colorTimer.addActionListener(e -> {
                        float ratio = (float) currentStep[0] / animationSteps;
                        int alpha = (int) (startColor.getAlpha() * (1 - ratio));
                        Color intermediate = new Color(
                                hoverColor.getRed(),
                                hoverColor.getGreen(),
                                hoverColor.getBlue(),
                                alpha
                        );
                        btnWindows.setBackground(intermediate);
                        currentStep[0]++;

                        if (currentStep[0] > animationSteps) {
                            colorTimer.stop();
                            btnWindows.setBackground(transparentColor);
                        }
                    });

                    colorTimer.start();
                    btnWindows.setForeground(Color.WHITE);
                    btnWindows.setCursor(Cursor.getDefaultCursor());
                }

                private void stopAndClearTimer() {
                    colorTimer.stop();
                    for (ActionListener listener : colorTimer.getActionListeners()) {
                        colorTimer.removeActionListener(listener);
                    }
                }
            });
            btnWindows.setName(buttonName);
            btnWindows.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    JButton btn = (JButton) e.getSource();
                    String name = String.valueOf(btn.getName());
                    switch (name) {
                        case "Nhân viên" ->
                            swapContentPanel(nvView.createNhanVienContent());
                        case "Chấm công" ->
                            swapContentPanel(new ChamCongView(loginService));
                        case "Lương" ->
                            swapContentPanel(new LuongView());
                        case "Phòng ban" ->
                            swapContentPanel(new TpPhongBanView(loginService));
                        case "Phân công" ->
                            swapContentPanel(new PhanCongView());
                        case "Nghỉ phép" ->
                            swapContentPanel(new NghiPhepView(userService.getUser(loginService.getIDNv())));
                        case "Báo cáo" ->
                            swapContentPanel(new BaoCaoView());
                        case "Quyền hạn" ->
                            swapContentPanel(new PhanQuyenView());
                    }
                }
            }
            );
            //Add button
            gbc.gridy += 1;
            gbc.gridheight = 1;
            gbc.weighty = 0;
            menuPanel.add(btnWindows, gbc);
        }
        gbc.gridy++;
        gbc.weighty = 1;
        menuPanel.add(Box.createVerticalGlue(), gbc);

    }

    public void createHeader() {
        headerPanel = new JPanel();
        headerPanel.setLayout(new BorderLayout(5, 0));
        headerPanel.setBackground(Color.LIGHT_GRAY);
        headerPanel.setMinimumSize(new Dimension(getWidth(), 50));
        headerPanel.setMaximumSize(new Dimension(getWidth(), 50));
        headerPanel.setPreferredSize(new Dimension(getWidth(), 50));

        JPanel logoPanel = new JPanel();
        logoPanel.setPreferredSize(new Dimension(250, 50));
        logoPanel.setMinimumSize(new Dimension(250, 50));
        logoPanel.setMaximumSize(new Dimension(250, 50));

        JMenuBar thongTinMenu = new JMenuBar();
        thongTinMenu.setPreferredSize(new Dimension(1670, 50));
        thongTinMenu.setMinimumSize(new Dimension(1670, 50));
        thongTinMenu.setMaximumSize(new Dimension(1670, 50));

        JMenu loginMenu = new JMenu();
        loginMenu.setPreferredSize(new Dimension(300, 50));
        loginMenu.setMinimumSize(new Dimension(300, 50));
        loginMenu.setMaximumSize(new Dimension(300, 50));
        ImageIcon imageIcon = new ImageIcon("src\\pro230\\icon\\" + "User.png");
        Image image = imageIcon.getImage().getScaledInstance(25, 25, Image.SCALE_SMOOTH);

        loginMenu.setIcon(new ImageIcon(image));
        loginMenu.setText("Xin chào, " + userService.getUser(loginService.getIDNv()));

        JMenuItem dangXuat = new JMenuItem("Đăng xuất");
        dangXuat.setPreferredSize(new Dimension(297, 30));
        dangXuat.setMinimumSize(new Dimension(297, 30));
        dangXuat.setMaximumSize(new Dimension(297, 30));
        JFrame currentFrame = this;
        dangXuat.addActionListener(e -> {
            int result = JOptionPane.showConfirmDialog(
                    currentFrame,
                    "Bạn có muốn đăng xuất không?",
                    "Xác nhận",
                    JOptionPane.YES_NO_OPTION
            );

            if (result == JOptionPane.YES_OPTION) {
                currentFrame.dispose();
                LoginView login = new LoginView();
                login.setVisible(true);
            }
        });

        loginMenu.add(dangXuat);
        thongTinMenu.add(Box.createHorizontalGlue());
        thongTinMenu.add(loginMenu);

        headerPanel.add(logoPanel, BorderLayout.WEST);
        headerPanel.add(thongTinMenu, BorderLayout.CENTER);

        JLabel test = new JLabel();
        ImageIcon logoic = new ImageIcon("src\\pro230\\icon\\" + "logo.png");
        Image image1 = logoic.getImage().getScaledInstance(220, 42, Image.SCALE_SMOOTH);
        test.setIcon(new ImageIcon(image1));
        test.setHorizontalAlignment(SwingConstants.CENTER);
        test.setFont(new Font("Arial", Font.BOLD, 30));
        logoPanel.add(test);
    }

    public void swapContentPanel(JPanel newPanel) {
        BorderLayout layout = (BorderLayout) getContentPane().getLayout();
        remove(layout.getLayoutComponent(BorderLayout.CENTER));
        add(newPanel, BorderLayout.CENTER);
        revalidate();
        repaint();
    }
}
