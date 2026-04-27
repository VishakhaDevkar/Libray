package Library;

import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class SearchBook extends JFrame implements ActionListener {

    JLabel l1;
    JTextField tf1;
    JButton b1;
    JTable table;
    DefaultTableModel model;

    public SearchBook() {

        setTitle("Search Book");
        getContentPane().setBackground(Color.white);
        setLayout(null);

        l1 = new JLabel("Enter Book Name:");
        l1.setFont(new Font("Tahoma", Font.BOLD, 16));
        l1.setBounds(50, 30, 200, 30);
        add(l1);

        tf1 = new JTextField();
        tf1.setBounds(220, 30, 200, 30);
        add(tf1);

        b1 = new JButton("Search");
        b1.setBounds(450, 30, 100, 30);
        add(b1);

        model = new DefaultTableModel();
        model.addColumn("Book ID");
        model.addColumn("Book Name");
        model.addColumn("Author");
        model.addColumn("Publisher");
        model.addColumn("Quantity");

        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(50, 90, 650, 300);
        add(sp);

        b1.addActionListener(this);

        setSize(750, 450);
        setLocation(350, 150);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        model.setRowCount(0);

        try {
            Conn c = new Conn();

            String bookname = tf1.getText();

            String query = "SELECT * FROM Books WHERE bookname LIKE '%" + bookname + "%'";
            ResultSet rs = c.stmt.executeQuery(query);

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("bookid"),
                        rs.getString("bookname"),
                        rs.getString("author"),
                        rs.getString("publisher"),
                        rs.getInt("quantity")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
