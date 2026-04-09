package hostel;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class UpdateDeletePanel extends JPanel {

    JTextField id, name, phone, room, paid;
    JComboBox<String> course, hostel;

    public UpdateDeletePanel(Dashboard frame) {

        setLayout(new BorderLayout());

        // 🔵 TITLE PANEL
        JPanel top = new JPanel();
        top.setBackground(new Color(0,102,204));

        JLabel title = new JLabel("Update / Delete Student");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        top.add(title);

        // 📋 FORM PANEL
        JPanel form = new JPanel(new GridLayout(7,2,10,10));
        form.setBorder(BorderFactory.createEmptyBorder(20,40,20,40));

        id = new JTextField();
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

        form.add(new JLabel("Enter Student ID:")); form.add(id);
        form.add(new JLabel("Name:")); form.add(name);
        form.add(new JLabel("Phone:")); form.add(phone);
        form.add(new JLabel("Course:")); form.add(course);
        form.add(new JLabel("Hostel:")); form.add(hostel);
        form.add(new JLabel("Room No:")); form.add(room);
        form.add(new JLabel("Paid Fee:")); form.add(paid);

        // 🔘 BUTTON PANEL
        JPanel buttons = new JPanel();

        JButton load = new JButton("Load Data");
        JButton update = new JButton("Update");
        JButton delete = new JButton("Delete");
        JButton clear = new JButton("Clear");

        buttons.add(load);
        buttons.add(update);
        buttons.add(delete);
        buttons.add(clear);

        // 🧾 INSTRUCTIONS
        JTextArea info = new JTextArea(
            "Instructions:\n" +
            "1. Enter Student ID\n" +
            "2. Click 'Load Data'\n" +
            "3. Edit fields\n" +
            "4. Click Update OR Delete"
        );
        info.setEditable(false);
        info.setBackground(new Color(240,240,240));

        add(top, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
        add(info, BorderLayout.EAST);

        // 🔍 LOAD DATA
        load.addActionListener(e -> {
            try {
                Connection con = DBConnection.getConnection();

                PreparedStatement pst = con.prepareStatement(
                    "SELECT * FROM student WHERE student_id=?"
                );

                pst.setInt(1, Integer.parseInt(id.getText()));
                ResultSet rs = pst.executeQuery();

                if(rs.next()) {
                    name.setText(rs.getString("student_name"));
                    phone.setText(rs.getString("phone"));
                    room.setText(String.valueOf(rs.getInt("room_no")));
                    paid.setText(String.valueOf(rs.getInt("paid_fee")));

                    course.setSelectedItem(rs.getString("course"));
                    hostel.setSelectedItem(rs.getString("hostel_name"));
                } else {
                    JOptionPane.showMessageDialog(this,"Student Not Found ❌");
                }

            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        // ✏️ UPDATE
        update.addActionListener(e -> {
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
                    "UPDATE student SET student_name=?, phone=?, course=?, hostel_name=?, room_no=?, total_fee=?, paid_fee=?, remaining_fee=? WHERE student_id=?"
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

                JOptionPane.showMessageDialog(this,"Updated Successfully ✅");

                ((ViewStudentPanel)frame.mainPanel.getComponent(1)).loadData();
                ((FeesPanel)frame.mainPanel.getComponent(3)).loadData();

            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        // ❌ DELETE
        delete.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this student?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
            );

            if(confirm == JOptionPane.YES_OPTION) {
                try {
                    Connection con = DBConnection.getConnection();

                    PreparedStatement pst = con.prepareStatement(
                        "DELETE FROM student WHERE student_id=?"
                    );

                    pst.setInt(1, Integer.parseInt(id.getText()));
                    pst.executeUpdate();

                    JOptionPane.showMessageDialog(this,"Deleted Successfully ❌");

                    ((ViewStudentPanel)frame.mainPanel.getComponent(1)).loadData();
                    ((FeesPanel)frame.mainPanel.getComponent(3)).loadData();

                } catch(Exception ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage());
                }
            }
        });

        // 🔄 CLEAR
        clear.addActionListener(e -> {
            id.setText("");
            name.setText("");
            phone.setText("");
            room.setText("");
            paid.setText("");
        });
    }
}