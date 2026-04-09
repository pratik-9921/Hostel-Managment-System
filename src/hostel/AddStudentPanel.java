package hostel;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AddStudentPanel extends JPanel {

    JTextField id, name, phone, room, paid;
    JComboBox<String> course, hostel;

    public AddStudentPanel(Dashboard frame) {

        setLayout(new GridBagLayout());
        setBackground(new Color(230,240,255));

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(20,40,20,40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font font = new Font("Arial", Font.BOLD, 14);

        id = new JTextField();
        id.setEditable(false);

        name = new JTextField();
        phone = new JTextField();
        room = new JTextField();
        paid = new JTextField();

        course = new JComboBox<>(new String[]{
            "Engineering","Pharmacy","BHMS","Polytechnic"
        });

        hostel = new JComboBox<>(new String[]{
            "Bafna boys hostel","RMD boys hostel",
            "Lunkad boys hotel","Girls delux hostel"
        });

        addField(card, gbc, 0, "Student ID", id, font);
        addField(card, gbc, 1, "Name", name, font);
        addField(card, gbc, 2, "Phone", phone, font);
        addField(card, gbc, 3, "Course", course, font);
        addField(card, gbc, 4, "Hostel", hostel, font);
        addField(card, gbc, 5, "Room", room, font);
        addField(card, gbc, 6, "Paid Fee", paid, font);

        JButton addBtn = new JButton("Add Student");
        addBtn.setBackground(new Color(0,102,204));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFont(new Font("Arial", Font.BOLD, 16));

        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        card.add(addBtn, gbc);

        add(card);

        generateID();

        // 🔥 ADD BUTTON LOGIC
        addBtn.addActionListener(e -> {

            try {

                Connection con = DBConnection.getConnection();

                String hostelName = hostel.getSelectedItem().toString();

                int totalFee = 0;

                if(hostelName.equals("Bafna boys hostel")) totalFee = 52500;
                else if(hostelName.equals("RMD boys hostel")) totalFee = 72500;
                else if(hostelName.equals("Lunkad boys hotel")) totalFee = 50000;
                else if(hostelName.equals("Girls delux hostel")) totalFee = 70000;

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

                JOptionPane.showMessageDialog(this,"Student Added Successfully ✅");

                // 🔥 REFRESH VIEW
                ((ViewStudentPanel)frame.mainPanel.getComponent(1)).loadData();

                // 🔥 REFRESH FEES
                ((FeesPanel)frame.mainPanel.getComponent(3)).loadData();

                // 🔥 SWITCH TO VIEW PAGE
                frame.cl.show(frame.mainPanel, "VIEW");

                // 🔄 RESET FORM
                generateID();
                name.setText("");
                phone.setText("");
                room.setText("");
                paid.setText("");

            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
    }

    // 🔥 FIELD METHOD
    void addField(JPanel panel, GridBagConstraints gbc, int y, String label, JComponent field, Font font) {

        gbc.gridx = 0;
        gbc.gridy = y;
        JLabel lbl = new JLabel(label);
        lbl.setFont(font);
        panel.add(lbl, gbc);

        gbc.gridx = 1;
        field.setFont(font);
        panel.add(field, gbc);
    }

    // 🔥 AUTO ID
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