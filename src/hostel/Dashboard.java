package hostel;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    CardLayout cl;
    JPanel mainPanel;

    public Dashboard() {

        setTitle("Hostel Management System");

        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch(Exception e) {}

        cl = new CardLayout();

        // 🌟 MAIN CONTENT WRAPPER (CARD STYLE)
        mainPanel = new JPanel(cl);
        mainPanel.setBackground(new Color(240,244,250));

        mainPanel.add(new AddStudentPanel(this), "ADD");
        mainPanel.add(new ViewStudentPanel(this), "VIEW");
        mainPanel.add(new SearchPanel(this), "SEARCH");
        mainPanel.add(new FeesPanel(this), "FEES");
        mainPanel.add(new UpdateDeletePanel(this), "UPDATE");

        // 🔥 HEADER (GLASS + GRADIENT)
        JPanel header = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(25,118,210),
                        getWidth(), 0, new Color(0,200,255)
                );
                g2.setPaint(gp);
                g2.fillRect(0,0,getWidth(),getHeight());
            }
        };

        header.setLayout(new BorderLayout());
        header.setPreferredSize(new Dimension(100,60));

        JLabel title = new JLabel("HOSTEL MANAGEMENT DASHBOARD", JLabel.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));

        header.add(title);

        // 🔥 SIDEBAR (SOFT MODERN)
        JPanel side = new JPanel();
        side.setLayout(new GridLayout(6,1,12,12));
        side.setBackground(new Color(15,23,42)); // dark blue tone
        side.setBorder(BorderFactory.createEmptyBorder(20,15,20,15));

        JButton add = createModernBtn("➕ Add Student");
        JButton view = createModernBtn("📋 View");
        JButton search = createModernBtn("🔍 Search");
        JButton fees = createModernBtn("💰 Fees");
        JButton update = createModernBtn("✏ Manage");
        JButton logout = createModernBtn("🚪 Logout");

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

        // 🔥 LAYOUT
        setLayout(new BorderLayout());
        add(header, BorderLayout.NORTH);
        add(side, BorderLayout.WEST);
        add(mainPanel, BorderLayout.CENTER);

        setSize(1150,650);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // 🎨 MODERN BUTTON
    JButton createModernBtn(String text) {

        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(30,41,59));
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        // 🔥 HOVER EFFECT
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(0,153,255));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(30,41,59));
            }
        });

        return btn;
    }
}