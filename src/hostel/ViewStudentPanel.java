package hostel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewStudentPanel extends JPanel {

    JTable table;
    DefaultTableModel model;

    public ViewStudentPanel(Dashboard frame) {

        setLayout(new BorderLayout());

        model = new DefaultTableModel(
            new String[]{"ID","Name","Phone","Course","Hostel","Room"},0
        );

        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);

        loadData();  // first load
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
                    rs.getString("phone"),
                    rs.getString("course"),
                    rs.getString("hostel_name"),
                    rs.getInt("room_no")
                });
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}