package hostel;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.sql.*;

public class AddStudentPanel extends JPanel {

    JTextField id, name, phone, room, paid;
    JComboBox<String> course, hostel;

    public AddStudentPanel(Dashboard frame) {

        setLayout(new GridBagLayout());
        setBackground(new Color(230, 235, 240));

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(180, 190, 200), 1),
                BorderFactory.createEmptyBorder(40, 50, 40, 50)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 15, 10, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Color darkTextColor = new Color(44, 62, 80);
        Font labelFont = new Font("Segoe UI", Font.BOLD, 15);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 15);

        // TITLE
        JLabel title = new JLabel("Add New Student", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(darkTextColor);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 35, 0);
        card.add(title, gbc);

        // FIELDS
        id = createStyledField(fieldFont, false);
        id.setBackground(new Color(245,245,245));

        name = createStyledField(fieldFont, true);
        phone = createStyledField(fieldFont, true);
        room = createStyledField(fieldFont, true);
        paid = createStyledField(fieldFont, true);

        // 🔥 IMPORTANT FIX (enable typing)
        phone.setEditable(true);
        phone.setEnabled(true);

        // 🔥 OPTIONAL (only numbers allowed)
        phone.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                char c = evt.getKeyChar();
                if (!Character.isDigit(c) && c != '\b') {
                    evt.consume();
                }
            }
        });

        course = createStyledCombo(new String[]{
                "Engineering", "Pharmacy", "BHMS", "Polytechnic"
        }, fieldFont);

        hostel = createStyledCombo(new String[]{
                "Bafna boys hostel", "RMD boys hostel",
                "Lunkad boys hotel", "Girls delux hostel"
        }, fieldFont);

        gbc.gridwidth = 1;
        gbc.insets = new Insets(12, 10, 12, 10);

        addRow(card, gbc, 1, "Student ID", id, labelFont, darkTextColor);
        addRow(card, gbc, 2, "Full Name", name, labelFont, darkTextColor);
        addRow(card, gbc, 3, "Contact No", phone, labelFont, darkTextColor);
        addRow(card, gbc, 4, "Course", course, labelFont, darkTextColor);
        addRow(card, gbc, 5, "Hostel Name", hostel, labelFont, darkTextColor);
        addRow(card, gbc, 6, "Room Number", room, labelFont, darkTextColor);
        addRow(card, gbc, 7, "Paid Fee", paid, labelFont, darkTextColor);

        // BUTTON
        JButton addBtn = createSolidBtn("Add Student", new Color(21,101,192));

        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(30, 0, 0, 0);
        card.add(addBtn, gbc);

        add(card);

        generateID();

        // 🔥 FOCUS FIX
        name.requestFocus();

        // LOGIC
        addBtn.addActionListener(e -> {
            try {
                Connection con = DBConnection.getConnection();
                String hostelName = hostel.getSelectedItem().toString();

                int totalFee = switch (hostelName) {
                    case "Bafna boys hostel" -> 52500;
                    case "RMD boys hostel" -> 72500;
                    case "Lunkad boys hotel" -> 50000;
                    default -> 70000;
                };

                int paidFee = Integer.parseInt(paid.getText());
                int remaining = totalFee - paidFee;

                PreparedStatement pst = con.prepareStatement(
                        "INSERT INTO student(student_name,phone,course,hostel_name,room_no,total_fee,paid_fee,remaining_fee) VALUES(?,?,?,?,?,?,?,?)"
                );

                pst.setString(1, name.getText());
                pst.setString(2, phone.getText());
                pst.setString(3, course.getSelectedItem().toString());
                pst.setString(4, hostelName);
                pst.setInt(5, Integer.parseInt(room.getText()));
                pst.setInt(6, totalFee);
                pst.setInt(7, paidFee);
                pst.setInt(8, remaining);

                pst.executeUpdate();

                JOptionPane.showMessageDialog(this, "Student Added Successfully ✅");

                ((ViewStudentPanel)frame.mainPanel.getComponent(1)).loadData();
                ((FeesPanel)frame.mainPanel.getComponent(3)).loadData();

                frame.cl.show(frame.mainPanel, "VIEW");

                generateID();
                name.setText("");
                phone.setText("");
                room.setText("");
                paid.setText("");

            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
    }

    // ROW
    private void addRow(JPanel panel, GridBagConstraints gbc, int y, String labelText, JComponent field, Font font, Color textColor) {

        gbc.gridy = y;
        gbc.gridx = 0;

        JLabel lbl = new JLabel(labelText + " :");
        lbl.setFont(font);
        lbl.setForeground(textColor);
        panel.add(lbl, gbc);

        gbc.gridx = 1;
        field.setPreferredSize(new Dimension(350, 42));
        panel.add(field, gbc);
    }

    // FIELD STYLE
    private JTextField createStyledField(Font font, boolean editable) {
        JTextField t = new JTextField();
        t.setFont(font);
        t.setEditable(editable);
        t.setForeground(new Color(33, 33, 33));
        t.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(180, 180, 180), 1),
                BorderFactory.createEmptyBorder(5, 12, 5, 12)
        ));
        return t;
    }

    // COMBO FIXED
    private JComboBox<String> createStyledCombo(String[] items, Font font) {
        JComboBox<String> cb = new JComboBox<>(items);
        cb.setFont(font);
        cb.setBackground(Color.WHITE);

        // 🔥 IMPORTANT FIX
        cb.setRenderer(new DefaultListCellRenderer() {
            public Component getListCellRendererComponent(JList<?> list, Object value,
                                                          int index, boolean isSelected, boolean cellHasFocus) {
                JLabel l = (JLabel) super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus);
                l.setHorizontalAlignment(SwingConstants.LEFT); // 👈 FIXED
                return l;
            }
        });

        return cb;
    }

    // BUTTON
    private JButton createSolidBtn(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setForeground(Color.WHITE);
        btn.setBackground(bg);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    void generateID() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT MAX(student_id) FROM student");

            if(rs.next()) {
                id.setText(String.valueOf(rs.getInt(1) + 1));
            } else {
                id.setText("1");
            }

        } catch(Exception e) {
            id.setText("1");
        }
    }
}