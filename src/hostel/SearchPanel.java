package hostel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class SearchPanel extends JPanel {

    JTextField searchField;
    JTable table;
    DefaultTableModel model;

    public SearchPanel(Dashboard frame) {

        setLayout(new BorderLayout());

        // 🔵 TOP PANEL (Stylish)
        JPanel top = new JPanel();
        top.setBackground(new Color(30,144,255));

        JLabel title = new JLabel("Search Student");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        searchField = new JTextField(15);
        JButton searchBtn = new JButton("Search");

        top.add(title);
        top.add(searchField);
        top.add(searchBtn);

        add(top, BorderLayout.NORTH);

        // 📋 TABLE
        model = new DefaultTableModel(
            new String[]{"ID","Name","Phone","Course","Hostel"},0
        );

        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // 🔍 SEARCH LOGIC
        searchBtn.addActionListener(e -> searchData());
    }

    void searchData() {
        try {
            model.setRowCount(0);

            Connection con = DBConnection.getConnection();

            String input = searchField.getText();

            PreparedStatement pst = con.prepareStatement(
                "SELECT * FROM student WHERE LOWER(student_name) LIKE ?"
            );

            pst.setString(1, "%" + input.toLowerCase() + "%");

            ResultSet rs = pst.executeQuery();

            while(rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("phone"),
                    rs.getString("course"),
                    rs.getString("hostel_name")
                });
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}