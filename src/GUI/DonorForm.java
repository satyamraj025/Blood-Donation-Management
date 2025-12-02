/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package GUI;

/**
 *
 * @author DELL
 */
import dao.Donordao;
import model.Donor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.util.List;

public class DonorForm extends JFrame {

    private JTextField txtName, txtAge, txtGender, txtBlood, txtPhone, txtDate;
    private JTextArea txtAddress;
    private JTable table;
    private Donordao donorDao = new Donordao();

    // 🔹 Parent (home / admin dashboard)
    private JFrame parent;

    public DonorForm(JFrame parent) {
        this.parent = parent;  // store reference to home page

        setTitle("Donor Management - Blood Donor Management System");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Make this window full screen
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(parent);

        init();
        loadTable();
    }

    private void init() {
        // Root layout
        JPanel root = new JPanel(new BorderLayout());
        setContentPane(root);

        /* ---------- TOP BAR ---------- */
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(178, 34, 34));
        topBar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // LEFT: title + subtitle
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);

        JLabel title = new JLabel("Donor Management");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        JLabel sub = new JLabel("Add and view registered blood donors");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        sub.setForeground(new Color(255, 230, 230));

        titlePanel.add(title);
        titlePanel.add(sub);

        topBar.add(titlePanel, BorderLayout.WEST);

        // RIGHT: Back button
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightPanel.setOpaque(false);

        JButton btnBack = new JButton("Back");
        styleSecondaryButton(btnBack);
        btnBack.addActionListener(e -> goBack());

        rightPanel.add(btnBack);
        topBar.add(rightPanel, BorderLayout.EAST);

        root.add(topBar, BorderLayout.NORTH);

        /* ---------- CENTER SPLIT (FORM LEFT, TABLE RIGHT) ---------- */
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(420);
        splitPane.setBorder(null);

        // LEFT: Form Panel
        JPanel formPanel = new JPanel();
        formPanel.setBackground(Color.WHITE);
        formPanel.setLayout(null); // for simple positioning
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        int y = 20;

        JLabel l1 = new JLabel("Name:");
        l1.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        l1.setBounds(10, y, 120, 25);
        formPanel.add(l1);
        txtName = createTextField();
        txtName.setBounds(140, y, 230, 28);
        formPanel.add(txtName);
        y += 40;

        JLabel l2 = new JLabel("Age:");
        l2.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        l2.setBounds(10, y, 120, 25);
        formPanel.add(l2);
        txtAge = createTextField();
        txtAge.setBounds(140, y, 80, 28);
        formPanel.add(txtAge);
        y += 40;

        JLabel l3 = new JLabel("Gender:");
        l3.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        l3.setBounds(10, y, 120, 25);
        formPanel.add(l3);
        txtGender = createTextField();
        txtGender.setBounds(140, y, 230, 28);
        formPanel.add(txtGender);
        y += 40;

        JLabel l4 = new JLabel("Blood Group:");
        l4.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        l4.setBounds(10, y, 120, 25);
        formPanel.add(l4);
        txtBlood = createTextField();
        txtBlood.setBounds(140, y, 100, 28);
        formPanel.add(txtBlood);
        y += 40;

        JLabel l5 = new JLabel("Phone:");
        l5.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        l5.setBounds(10, y, 120, 25);
        formPanel.add(l5);
        txtPhone = createTextField();
        txtPhone.setBounds(140, y, 230, 28);
        formPanel.add(txtPhone);
        y += 40;

        JLabel l6 = new JLabel("Address:");
        l6.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        l6.setBounds(10, y, 120, 25);
        formPanel.add(l6);
        txtAddress = new JTextArea();
        txtAddress.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtAddress.setLineWrap(true);
        txtAddress.setWrapStyleWord(true);
        JScrollPane addrScroll = new JScrollPane(txtAddress);
        addrScroll.setBounds(140, y, 230, 60);
        addrScroll.setBorder(BorderFactory.createLineBorder(new Color(210, 210, 210)));
        formPanel.add(addrScroll);
        y += 80;

        JLabel l7 = new JLabel("Last Donation (YYYY-MM-DD):");
        l7.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        l7.setBounds(10, y, 220, 25);
        formPanel.add(l7);
        txtDate = createTextField();
        txtDate.setBounds(230, y, 140, 28);
        formPanel.add(txtDate);
        y += 50;

        JButton btnSave = new JButton("Add Donor");
        stylePrimaryButton(btnSave);
        btnSave.setBounds(10, y, 150, 35);
        btnSave.addActionListener(e -> saveDonor());
        formPanel.add(btnSave);

        JButton btnClear = new JButton("Clear");
        styleSecondaryButton(btnClear);
        btnClear.setBounds(180, y, 90, 35);
        btnClear.addActionListener(e -> clearForm());
        formPanel.add(btnClear);

        splitPane.setLeftComponent(formPanel);

        // RIGHT: Table Panel
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        table = new JTable();
        table.setRowHeight(22);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));

        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(BorderFactory.createTitledBorder("Registered Donors"));
        tablePanel.add(sp, BorderLayout.CENTER);

        splitPane.setRightComponent(tablePanel);

        root.add(splitPane, BorderLayout.CENTER);
    }

    // 🔙 Back logic
    private void goBack() {
        if (parent != null) {
            parent.setVisible(true); // show home page again
        }
        dispose(); // close donor form
    }

    private JTextField createTextField() {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210)),
                BorderFactory.createEmptyBorder(3, 6, 3, 6)
        ));
        return tf;
    }

    private void stylePrimaryButton(JButton btn) {
        btn.setBackground(new Color(178, 34, 34));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBorder(BorderFactory.createEmptyBorder());
    }

    private void styleSecondaryButton(JButton btn) {
        btn.setBackground(new Color(245, 245, 245));
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
    }

    private void saveDonor() {
        try {
            Donor d = new Donor();
            d.setName(txtName.getText().trim());
            d.setAge(Integer.parseInt(txtAge.getText().trim()));
            d.setGender(txtGender.getText().trim());
            d.setBloodGroup(txtBlood.getText().trim());
            d.setPhone(txtPhone.getText().trim());
            d.setAddress(txtAddress.getText().trim());
            d.setLastDonationDate(Date.valueOf(txtDate.getText().trim())); // expects correct format

            if (donorDao.addDonor(d)) {
                JOptionPane.showMessageDialog(this, "Donor added successfully.");
                loadTable();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Error while adding donor.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input: " + ex.getMessage());
        }
    }

    private void clearForm() {
        txtName.setText("");
        txtAge.setText("");
        txtGender.setText("");
        txtBlood.setText("");
        txtPhone.setText("");
        txtAddress.setText("");
        txtDate.setText("");
    }

    private void loadTable() {
        List<Donor> list = donorDao.getAllDonors();
        String[] cols = {"ID", "Name", "Age", "Gender", "Blood", "Phone", "Address", "Last Donation"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);

        for (Donor d : list) {
            model.addRow(new Object[]{
                d.getDonorId(),
                d.getName(),
                d.getAge(),
                d.getGender(),
                d.getBloodGroup(),
                d.getPhone(),
                d.getAddress(),
                d.getLastDonationDate()
            });
        }
        table.setModel(model);
    }

    // Optional: for direct testing
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DonorForm(null).setVisible(true));
    }
}
