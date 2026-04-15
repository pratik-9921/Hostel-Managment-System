package hostel;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;

public class FeesPanel extends JPanel {

    JTable table;
    DefaultTableModel model;

    public FeesPanel(Dashboard frame) {

        setLayout(new BorderLayout());
        setBackground(new Color(245,250,255));

        // TITLE
        JLabel title = new JLabel("Fees Management", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(new Color(0,150,136));
        title.setPreferredSize(new Dimension(100,60));

        add(title, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[]{"ID","Name","Total","Paid","Remaining"},0);

        table = new JTable(model);

        table.setRowHeight(32);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setSelectionBackground(new Color(0,150,136));

        // 🔥 HEADER STYLE (FINAL FIX)
        JTableHeader th = table.getTableHeader();
        th.setPreferredSize(new Dimension(100, 35));

        th.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {

                JLabel lbl = new JLabel(value.toString());
                lbl.setOpaque(true);
                lbl.setBackground(new Color(0, 100, 90)); // dark teal
                lbl.setForeground(Color.WHITE);
                lbl.setFont(new Font("Segoe UI", Font.BOLD, 15));
                lbl.setHorizontalAlignment(JLabel.CENTER);
                lbl.setBorder(BorderFactory.createEmptyBorder(8,10,8,10));

                return lbl;
            }
        });

        // 🔥 REMAINING COLOR LOGIC
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){
            public Component getTableCellRendererComponent(JTable table,Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int col){

                Component c = super.getTableCellRendererComponent(
                        table,value,isSelected,hasFocus,row,col);

                if(!isSelected){

                    if(col==4){
                        int val = Integer.parseInt(value.toString());

                        if(val==0) c.setBackground(new Color(200,255,200));
                        else if(val<5000) c.setBackground(new Color(255,255,200));
                        else c.setBackground(new Color(255,220,220));

                    } else {
                        c.setBackground(row%2==0 ?
                                new Color(250,250,255) : Color.WHITE);
                    }
                }

                return c;
            }
        });

        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        add(sp, BorderLayout.CENTER);

        loadData();
    }

    public void loadData() {

        try {
            model.setRowCount(0);

            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM student");

            while(rs.next()){
                model.addRow(new Object[]{
                        rs.getInt("student_id"),
                        rs.getString("student_name"),
                        rs.getInt("total_fee"),
                        rs.getInt("paid_fee"),
                        rs.getInt("remaining_fee")
                });
            }

        } catch(Exception e){
            JOptionPane.showMessageDialog(this,e.getMessage());
        }
    }
}