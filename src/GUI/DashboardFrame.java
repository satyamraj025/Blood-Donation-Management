package GUI;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    private Image bgImage;

    public DashboardFrame() {
        setTitle("Blood Donor Management System - Dashboard");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Full screen window
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);

        // ✅ Load background image
        try {
            bgImage = new ImageIcon(getClass().getResource("/picture/pic11.jpg")).getImage();
        } catch (Exception e) {
            System.out.println("⚠ Background image not found!");
            bgImage = null;
        }

        init();
    }

    private void init() {

        /* ✅ Root panel that paints background */
        JPanel root = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (bgImage != null) {
                    g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        setContentPane(root);

        /* ---------- TOP BAR ---------- */
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(178, 34, 34));
        topBar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel title = new JLabel("Blood Donor Management System");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);

        JLabel sub = new JLabel("Admin Dashboard");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        sub.setForeground(Color.WHITE);

        topBar.add(title, BorderLayout.WEST);
        topBar.add(sub, BorderLayout.EAST);

        root.add(topBar, BorderLayout.NORTH);

        /* ---------- LEFT SIDEBAR ---------- */
        JPanel sideBar = new JPanel();
        sideBar.setBackground(new Color(255, 255, 255, 230)); // ✅ semi-transparent white
        sideBar.setLayout(new BoxLayout(sideBar, BoxLayout.Y_AXIS));
        sideBar.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        sideBar.setPreferredSize(new Dimension(240, getHeight()));

        JButton btnDonor = createMenuButton("Manage Donors");
        JButton btnStock = createMenuButton("View / Update Stock");
        JButton btnRequest = createMenuButton("Blood Requests");
        JButton btnLogout = createMenuButton("Logout");

        btnDonor.addActionListener(e -> new DonorForm(this).setVisible(true));
        btnStock.addActionListener(e -> new StockFrame(this).setVisible(true));
        btnRequest.addActionListener(e -> new RequestForm(this).setVisible(true));
        btnLogout.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        sideBar.add(btnDonor);
        sideBar.add(Box.createVerticalStrut(12));
        sideBar.add(btnStock);
        sideBar.add(Box.createVerticalStrut(12));
        sideBar.add(btnRequest);
        sideBar.add(Box.createVerticalGlue());
        sideBar.add(btnLogout);

        root.add(sideBar, BorderLayout.WEST);

        /* ---------- CENTER CONTENT ---------- */
 /* ---------- CENTER CONTENT WITH BACKGROUND IMAGE ---------- */
        JPanel centerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                if (bgImage != null) {
                    g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        centerPanel.setOpaque(false);
        centerPanel.setOpaque(false); // allow image to show
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(80, 80, 80, 80));

        JLabel welcome = new JLabel("Welcome to the Admin Dashboard");
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 30));
        welcome.setForeground(Color.BLACK);
        welcome.setBorder(BorderFactory.createEmptyBorder(0, 0,0, 0));
        centerPanel.add(welcome);
        

        root.add(centerPanel, BorderLayout.CENTER);
    }

    private JButton createMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(200, 45));
        btn.setMaximumSize(new Dimension(220, 45));
        btn.setBackground(Color.WHITE);
        btn.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180)));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(new Color(230, 230, 230));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(Color.WHITE);
            }
        });

        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DashboardFrame().setVisible(true));
    }
}
