package hostel;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    CardLayout cl;
    JPanel mainPanel;

    public Dashboard() {

        setTitle("Hostel Management System");

        // 🌟 Look & Feel
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch(Exception e) {}

        cl = new CardLayout();
        mainPanel = new JPanel(cl);

        mainPanel.add(new AddStudentPanel(this), "ADD");
        mainPanel.add(new ViewStudentPanel(this), "VIEW");
        mainPanel.add(new SearchPanel(this), "SEARCH");
        mainPanel.add(new FeesPanel(this), "FEES");
        mainPanel.add(new UpdateDeletePanel(this), "UPDATE");

        // 🔵 HEADER
        JLabel header = new JLabel("HOSTEL MANAGEMENT DASHBOARD", JLabel.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 20));
        header.setForeground(Color.WHITE);
        header.setOpaque(true);
        header.setBackground(new Color(0,102,204));
        header.setPreferredSize(new Dimension(100,50));

        // 🎨 SIDEBAR
        JPanel side = new JPanel();
        side.setLayout(new GridLayout(6,1,10,10));
        side.setBackground(new Color(20,20,20));
        side.setBorder(BorderFactory.createEmptyBorder(20,10,20,10));

        // 🔘 BUTTONS (Different Colors)
        JButton add = createButton("Add Student", new Color(0,153,76));
        JButton view = createButton("View Students", new Color(0,102,204));
        JButton search = createButton("Search", new Color(153,0,153));
        JButton fees = createButton("Fees", new Color(255,140,0));
        JButton update = createButton("Update/Delete", new Color(220,20,60));
        JButton logout = createButton("Logout", new Color(105,105,105));

        side.add(add);
        side.add(view);
        side.add(search);
        side.add(fees);
        side.add(update);
        side.add(logout);

        // 🔄 ACTIONS
        add.addActionListener(e -> cl.show(mainPanel,"ADD"));
        view.addActionListener(e -> cl.show(mainPanel,"VIEW"));
        search.addActionListener(e -> cl.show(mainPanel,"SEARCH"));
        fees.addActionListener(e -> cl.show(mainPanel,"FEES"));
        update.addActionListener(e -> cl.show(mainPanel,"UPDATE"));

        logout.addActionListener(e -> {
            new Login();
            dispose();
        });

        setLayout(new BorderLayout());
        add(header, BorderLayout.NORTH);
        add(side, BorderLayout.WEST);
        add(mainPanel, BorderLayout.CENTER);

        setSize(1000,550);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // 🎨 BUTTON DESIGN METHOD
    JButton createButton(String text, Color color) {

        JButton btn = new JButton(text);

        btn.setFocusPainted(false);
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return btn;
    }
}