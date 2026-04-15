package hostel;

import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    JTextField user;
    JPasswordField pass;

    public Login() {

        setTitle("Hostel Management Login");

        // 🌟 Look & Feel
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch(Exception e) {}

        // 🖼️ BACKGROUND IMAGE
        ImageIcon bg = new ImageIcon("C:/Users/prati/eclipse-workspace/HostelManagementSystem/src/hostel/SNJB.jpg");

        JPanel mainPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(bg.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };

        mainPanel.setLayout(new GridBagLayout());

        // 🔲 SIMPLE GLASS CARD
        JPanel card = new JPanel();
        card.setLayout(new GridBagLayout());
        card.setBackground(new Color(255,255,255,190)); // light transparent
        card.setBorder(BorderFactory.createEmptyBorder(35,45,35,45));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15,15,15,15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 🏷 TITLE
        JLabel title = new JLabel("Hostel System Login", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(new Color(40,40,60));

        // 🔤 INPUT FIELDS (BIGGER)
        user = new JTextField(15);
        pass = new JPasswordField(15);

        user.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        pass.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        user.setBorder(BorderFactory.createTitledBorder("Username"));
        pass.setBorder(BorderFactory.createTitledBorder("Password"));

        // 🔘 BUTTON
        JButton login = new JButton("LOGIN");
        login.setFont(new Font("Segoe UI", Font.BOLD, 16));
        login.setBackground(new Color(0,102,204));
        login.setForeground(Color.WHITE);
        login.setFocusPainted(false);
        login.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effect
        login.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                login.setBackground(new Color(0,140,255));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                login.setBackground(new Color(0,102,204));
            }
        });

        // 📦 ADD COMPONENTS
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        card.add(title, gbc);

        gbc.gridy++;
        card.add(user, gbc);

        gbc.gridy++;
        card.add(pass, gbc);

        gbc.gridy++;
        card.add(login, gbc);

        mainPanel.add(card);

        add(mainPanel);

        setSize(500,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);

        // 🔑 LOGIN LOGIC (UNCHANGED)
        login.addActionListener(e -> {

            if(user.getText().equals("admin") && pass.getText().equals("1234")) {
                new Dashboard();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,"Invalid Login ❌");
            }
        });
    }

    public static void main(String[] args) {
        new Login();
    }
}