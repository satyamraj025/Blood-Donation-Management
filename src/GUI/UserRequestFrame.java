/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package GUI;

import dao.BloodRequestdao;
import model.BloodRequest;
import model.user;

import javax.swing.*;
import java.awt.*;
import java.sql.Date;
import javax.swing.border.TitledBorder;

public class UserRequestFrame extends JFrame {

    private JTextField txtPatient, txtBlood, txtUnits;
    private user currentUser;
    private BloodRequestdao requestDao = new BloodRequestdao();
    private Image backgroundImage;

    public UserRequestFrame(user user) {
        this.currentUser = user;

        setTitle("Request Blood - Logged in as: " + user.getName());
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Full screen
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);

        try {
            backgroundImage = new ImageIcon(
                    getClass().getResource("/picture/pic9.jpg")
            ).getImage();
        } catch (Exception e) {
            System.out.println("Background image not found");
        }

        init();
    }

    private void init() {
        JPanel root = new JPanel(new BorderLayout());
        setContentPane(root);

        /* ---------- TOP BAR ---------- */
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(178, 34, 34));
        topBar.setBorder(BorderFactory.createEmptyBorder(12, 24, 12, 24));

        JLabel title = new JLabel("Blood Request");
        // 🔹 Bigger title font
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        topBar.add(title, BorderLayout.WEST);

        // RIGHT SIDE: "Logged in as" + Logout button
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        rightPanel.setOpaque(false);

        JLabel sub = new JLabel("Logged in as: " + currentUser.getName());
        // 🔹 Bigger subtitle font
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        sub.setForeground(new Color(255, 230, 230));

        JButton btnLogout = new JButton("Logout");
        styleSecondaryButton(btnLogout);
        btnLogout.addActionListener(e -> logout());

        rightPanel.add(sub);
        rightPanel.add(btnLogout);

        topBar.add(rightPanel, BorderLayout.EAST);

        root.add(topBar, BorderLayout.NORTH);

        /* ---------- CENTER: FORM PANEL ---------- */
        JPanel center = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        center.setOpaque(false);
        root.add(center, BorderLayout.CENTER);

        JPanel formPanel = new JPanel();
        formPanel.setBackground(Color.WHITE);
        formPanel.setLayout(null);
        formPanel.setPreferredSize(new Dimension(550, 320));
        formPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                "Request Blood"
        ));

        TitledBorder border = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
                "Request Blood"
        );
        border.setTitleFont(new Font("Segoe UI", Font.BOLD, 26)); // Increase text size
        border.setTitleJustification(TitledBorder.CENTER); // Optional: Center title

        formPanel.setBorder(border);

        int y = 50;

        JLabel l1 = new JLabel("Patient Name:");
        l1.setFont(new Font("Segoe UI", Font.PLAIN, 16));   // 🔹 bigger
        l1.setBounds(40, y, 140, 28);
        formPanel.add(l1);

        txtPatient = createTextField();
        txtPatient.setText(currentUser.getName()); // default to logged-in user name
        txtPatient.setBounds(190, y, 280, 32);
        formPanel.add(txtPatient);
        y += 45;

        JLabel l2 = new JLabel("Blood Group:");
        l2.setFont(new Font("Segoe UI", Font.PLAIN, 16));   // 🔹 bigger
        l2.setBounds(40, y, 140, 28);
        formPanel.add(l2);

        txtBlood = createTextField();
        txtBlood.setBounds(190, y, 140, 32);
        formPanel.add(txtBlood);
        y += 45;

        JLabel l3 = new JLabel("Units Needed:");
        l3.setFont(new Font("Segoe UI", Font.PLAIN, 16));   // 🔹 bigger
        l3.setBounds(40, y, 140, 28);
        formPanel.add(l3);

        txtUnits = createTextField();
        txtUnits.setBounds(190, y, 140, 32);
        formPanel.add(txtUnits);
        y += 55;

        JButton btnSubmit = new JButton("Submit Request");
        stylePrimaryButton(btnSubmit);                      // 🔹 bigger font inside
        btnSubmit.setBounds(140, y, 180, 38);
        btnSubmit.addActionListener(e -> submitRequest());
        formPanel.add(btnSubmit);

        JButton btnClear = new JButton("Clear");
        styleSecondaryButton(btnClear);
        btnClear.setBounds(340, y, 90, 38);
        btnClear.addActionListener(e -> clearForm());
        formPanel.add(btnClear);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        center.add(formPanel, gbc);
    }

    private JTextField createTextField() {
        JTextField tf = new JTextField();
        // 🔹 Bigger text field font
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210)),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
        return tf;
    }

    private void stylePrimaryButton(JButton btn) {
        btn.setBackground(new Color(178, 34, 34));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        // 🔹 Bigger & bold button font
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));
    }

    private void styleSecondaryButton(JButton btn) {
        btn.setBackground(new Color(245, 245, 245));
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        // 🔹 Bigger button font
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        btn.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
    }

    private void submitRequest() {
        try {
            String patient = txtPatient.getText().trim();
            String blood = txtBlood.getText().trim();
            String unitsStr = txtUnits.getText().trim();

            if (patient.isEmpty() || blood.isEmpty() || unitsStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }

            int units = Integer.parseInt(unitsStr);

            BloodRequest br = new BloodRequest();
            br.setPatientName(patient);
            br.setBloodGroup(blood);
            br.setUnitsNeeded(units);
            br.setStatus("Pending");
            br.setRequestDate(Date.valueOf(java.time.LocalDate.now()));

            // Map request to currently logged in user
            br.setUserId(currentUser.getUserId());

            if (requestDao.createRequest(br)) {
                JOptionPane.showMessageDialog(this, "Blood request submitted successfully.");
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to submit request.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Units must be a number.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void clearForm() {
        // keep patient name as current user; clear only blood & units
        txtBlood.setText("");
        txtUnits.setText("");
    }

    // 🔐 Logout: go back to user login frame
    private void logout() {
        // If you maintain any static session, clear it here
        // Example: Session.currentUser = null;

        // Open user login frame (change class name if yours is different)
        JFrame loginFrame = new UserLoginFrame();
        loginFrame.setVisible(true);

        // Close current request frame
        dispose();
    }

    // Optional: test with a dummy user
    public static void main(String[] args) {
        // Only for testing, you would normally open this from UserLoginFrame
        user dummy = new user();
        dummy.setUserId(1);
        dummy.setName("Test User");

        SwingUtilities.invokeLater(() -> new UserRequestFrame(dummy).setVisible(true));
    }
}
