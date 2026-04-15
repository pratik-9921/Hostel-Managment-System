package hostel;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.sql.*;

public class UpdateDeletePanel extends JPanel {

    JTextField id, name, phone, room, paid;
    JComboBox<String> course, hostel;

    JButton loadBtn, updateBtn, deleteBtn, clearBtn;

    public UpdateDeletePanel(Dashboard frame) {

        setLayout(new GridBagLayout());
        setBackground(new Color(230, 235, 240));

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(180, 190, 200), 1),
                BorderFactory.createEmptyBorder(45, 50, 45, 50)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 15, 10, 15);

        Color darkTextColor = new Color(44, 62, 80);
        Font labelFont = new Font("Segoe UI", Font.BOLD, 15);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 15);

        // TITLE
        JLabel title = new JLabel("Update / Delete Student");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(darkTextColor);

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 40, 0);
        card.add(title, gbc);

        // FIELDS
        id = createStyledField(fieldFont);
        name = createStyledField(fieldFont);
        phone = createStyledField(fieldFont);
        room = createStyledField(fieldFont);
        paid = createStyledField(fieldFont);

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
        addRow(card, gbc, 6, "Room No", room, labelFont, darkTextColor);
        addRow(card, gbc, 7, "Fees Paid", paid, labelFont, darkTextColor);

        // BUTTONS
        loadBtn = createSolidBtn("Load Data", new Color(21, 101, 192));
        updateBtn = createSolidBtn("Update", new Color(27, 94, 32));
        deleteBtn = createSolidBtn("Delete", new Color(183, 28, 28));
        clearBtn = createSolidBtn("Clear", new Color(69, 90, 100));

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        btnPanel.setBackground(Color.WHITE);

        btnPanel.add(loadBtn);
        btnPanel.add(updateBtn);
        btnPanel.add(deleteBtn);
        btnPanel.add(clearBtn);

        gbc.gridy = 8; gbc.gridwidth = 2;
        gbc.insets = new Insets(35, 0, 0, 0);
        card.add(btnPanel, gbc);

        add(card);

        // ================= LOGIC =================

        // LOAD
        loadBtn.addActionListener(e -> {
            try {
                Connection con = DBConnection.getConnection();

                PreparedStatement pst = con.prepareStatement(
                        "SELECT * FROM student WHERE student_id=?"
                );

                pst.setInt(1, Integer.parseInt(id.getText()));

                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    name.setText(rs.getString("student_name"));
                    phone.setText(rs.getString("phone"));
                    room.setText(String.valueOf(rs.getInt("room_no")));
                    paid.setText(String.valueOf(rs.getInt("paid_fee")));

                    course.setSelectedItem(rs.getString("course"));
                    hostel.setSelectedItem(rs.getString("hostel_name"));
                } else {
                    JOptionPane.showMessageDialog(this, "Student Not Found ❌");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        // UPDATE
        updateBtn.addActionListener(e -> {
            try {
                Connection con = DBConnection.getConnection();

                String hostelName = hostel.getSelectedItem().toString();

                int totalFee = 0;
                if (hostelName.equals("Bafna boys hostel")) totalFee = 52500;
                else if (hostelName.equals("RMD boys hostel")) totalFee = 72500;
                else if (hostelName.equals("Lunkad boys hotel")) totalFee = 50000;
                else totalFee = 70000;

                int paidFee = Integer.parseInt(paid.getText());
                int remaining = totalFee - paidFee;

                PreparedStatement pst = con.prepareStatement(
                        "UPDATE student SET student_name=?,phone=?,course=?,hostel_name=?,room_no=?,total_fee=?,paid_fee=?,remaining_fee=? WHERE student_id=?"
                );

                pst.setString(1, name.getText());
                pst.setString(2, phone.getText());
                pst.setString(3, course.getSelectedItem().toString());
                pst.setString(4, hostelName);
                pst.setInt(5, Integer.parseInt(room.getText()));
                pst.setInt(6, totalFee);
                pst.setInt(7, paidFee);
                pst.setInt(8, remaining);
                pst.setInt(9, Integer.parseInt(id.getText()));

                pst.executeUpdate();

                JOptionPane.showMessageDialog(this, "Updated Successfully ✅");

                // 🔥 refresh view
                ((ViewStudentPanel)frame.mainPanel.getComponent(1)).loadData();
                ((FeesPanel)frame.mainPanel.getComponent(3)).loadData();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        // DELETE
        deleteBtn.addActionListener(e -> {
            try {
                Connection con = DBConnection.getConnection();

                PreparedStatement pst = con.prepareStatement(
                        "DELETE FROM student WHERE student_id=?"
                );

                pst.setInt(1, Integer.parseInt(id.getText()));
                pst.executeUpdate();

                JOptionPane.showMessageDialog(this, "Deleted Successfully ❌");

                // 🔥 refresh view
                ((ViewStudentPanel)frame.mainPanel.getComponent(1)).loadData();
                ((FeesPanel)frame.mainPanel.getComponent(3)).loadData();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        // CLEAR
        clearBtn.addActionListener(e -> {
            id.setText("");
            name.setText("");
            phone.setText("");
            room.setText("");
            paid.setText("");
        });
    }

    private void addRow(JPanel panel, GridBagConstraints gbc, int y,
                        String labelText, JComponent field,
                        Font font, Color textColor) {

        gbc.gridy = y;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lbl = new JLabel(labelText + " :");
        lbl.setFont(font);
        lbl.setForeground(textColor);

        panel.add(lbl, gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        field.setPreferredSize(new Dimension(350, 42));
        panel.add(field, gbc);
    }

    private JTextField createStyledField(Font font) {
        JTextField t = new JTextField();
        t.setFont(font);
        t.setForeground(new Color(33, 33, 33));
        t.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(180, 180, 180), 1),
                BorderFactory.createEmptyBorder(5, 12, 5, 12)
        ));
        return t;
    }

    // 🔥 FIXED COMBOBOX (NO UI BREAK)
    private JComboBox<String> createStyledCombo(String[] items, Font font) {
        JComboBox<String> cb = new JComboBox<>(items);
        cb.setFont(font);
        cb.setBackground(Color.WHITE);
        return cb;
    }

    private JButton createSolidBtn(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setBackground(bg);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(bg.darker(), 1),
                BorderFactory.createEmptyBorder(10, 25, 10, 25)
        ));
        return btn;
    }
}