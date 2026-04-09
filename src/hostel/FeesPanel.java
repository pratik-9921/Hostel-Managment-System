package hostel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class FeesPanel extends JPanel {

    JTable table;
    DefaultTableModel model;

    public FeesPanel(Dashboard frame) {

        setLayout(new BorderLayout());

        model = new DefaultTableModel(
            new String[]{"ID","Name","Total Fee","Paid","Remaining"},0
        );

        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);

        loadData();
    }

    public void loadData() {

        try {
            model.setRowCount(0);

            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM student");

            while(rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getInt("total_fee"),
                    rs.getInt("paid_fee"),
                    rs.getInt("remaining_fee")
                });
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}