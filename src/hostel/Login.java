package hostel;

import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    JTextField user;
    JPasswordField pass;

    public Login() {

        setTitle("Hostel Management Login");

        // 🌟 Look and Feel (Modern)
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch(Exception e) {}

        // 🌟 Main Panel (Center)
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(230, 240, 255)); // light blue

        // 🌟 Card Panel (Login Box)
        JPanel card = new JPanel();
        card.setLayout(new GridLayout(5,1,10,10));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(30,30,30,30));

        // 🌟 Title
        JLabel title = new JLabel("Hostel Management System", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(new Color(0,102,204));

        // 🌟 Fields
        user = new JTextField();
        pass = new JPasswordField();

        user.setBorder(BorderFactory.createTitledBorder("Username"));
        pass.setBorder(BorderFactory.createTitledBorder("Password"));

        // 🌟 Button
        JButton login = new JButton("Login");
        login.setBackground(new Color(0,102,204));
        login.setForeground(Color.WHITE);
        login.setFocusPainted(false);

        // 🌟 Add components
        card.add(title);
        card.add(user);
        card.add(pass);
        card.add(login);

        mainPanel.add(card);

        add(mainPanel);

        setSize(400,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);

        // 🔑 Login Logic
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