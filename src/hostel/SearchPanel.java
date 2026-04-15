package hostel;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;

public class SearchPanel extends JPanel {

    JTextField searchField;
    JTable table;
    DefaultTableModel model;

    public SearchPanel(Dashboard frame) {

        setLayout(new BorderLayout());
        setBackground(new Color(230,235,245));

        // 🔥 TOP PANEL (GRADIENT SEARCH BAR)
        JPanel top = new JPanel(){
            protected void paintComponent(Graphics g){
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(
                        0,0,new Color(52,152,219),
                        getWidth(),0,new Color(155,89,182)
                );
                g2.setPaint(gp);
                g2.fillRect(0,0,getWidth(),getHeight());
            }
        };

        top.setPreferredSize(new Dimension(100,80));
        top.setLayout(new FlowLayout(FlowLayout.CENTER,20,20));

        JLabel lbl = new JLabel("Search Student");
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 20));

        searchField = new JTextField(20);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        searchField.setBorder(BorderFactory.createEmptyBorder(8,10,8,10));

        JButton btn = new JButton("Search");
        btn.setBackground(new Color(46,204,113));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        top.add(lbl);
        top.add(searchField);
        top.add(btn);

        add(top, BorderLayout.NORTH);

        // 🔥 TABLE
        model = new DefaultTableModel(
                new String[]{"ID","Name","Course","Hostel","Room","Paid","Remaining"},0);

        table = new JTable(model);

        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setSelectionBackground(new Color(41,128,185));

        // HEADER STYLE SAME AS VIEW
        JTableHeader th = table.getTableHeader();
        th.setPreferredSize(new Dimension(100, 35));

        th.setDefaultRenderer(new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {

                JLabel lbl = new JLabel(value.toString());
                lbl.setOpaque(true);
                lbl.setBackground(new Color(30, 60, 90));
                lbl.setForeground(Color.WHITE);
                lbl.setFont(new Font("Segoe UI", Font.BOLD, 15));
                lbl.setHorizontalAlignment(JLabel.CENTER);
                lbl.setBorder(BorderFactory.createEmptyBorder(8,10,8,10));

                return lbl;
            }
        });

        // ZEBRA
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){
            public Component getTableCellRendererComponent(JTable table,Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int col){
                Component c = super.getTableCellRendererComponent(
                        table,value,isSelected,hasFocus,row,col);

                if(!isSelected){
                    if(row%2==0) c.setBackground(new Color(245,248,252));
                    else c.setBackground(Color.WHITE);
                }

                return c;
            }
        });

        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        add(sp, BorderLayout.CENTER);

        // 🔥 BUTTON ACTION
        btn.addActionListener(e -> search());
    }

    void search() {

        try {
            model.setRowCount(0);

            Connection con = DBConnection.getConnection();

            PreparedStatement pst = con.prepareStatement(
                    "SELECT * FROM student WHERE student_name LIKE ?"
            );

            pst.setString(1, "%" + searchField.getText() + "%");

            ResultSet rs = pst.executeQuery();

            while(rs.next()){
                model.addRow(new Object[]{
                        rs.getInt("student_id"),
                        rs.getString("student_name"),
                        rs.getString("course"),
                        rs.getString("hostel_name"),
                        rs.getInt("room_no"),
                        rs.getInt("paid_fee"),
                        rs.getInt("remaining_fee")
                });
            }

        } catch(Exception e){
            JOptionPane.showMessageDialog(this,e.getMessage());
        }
    }
}