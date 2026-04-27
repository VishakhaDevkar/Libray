package Library;

import java.awt.*;
import java.sql.ResultSet;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewBooks extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewBooks() {

        setTitle("View Books");
        getContentPane().setBackground(Color.white);
        setLayout(null);

        JLabel l1 = new JLabel("ALL BOOKS AVAILABLE");
        l1.setFont(new Font("Arial", Font.BOLD, 20));
        l1.setBounds(230, 20, 300, 30);
        add(l1);

        model = new DefaultTableModel();
        model.addColumn("Book ID");
        model.addColumn("Book Name");
        model.addColumn("Author");
        model.addColumn("Publisher");
        model.addColumn("Quantity");

        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(50, 80, 650, 300);
        add(sp);

        loadBooks();

        setSize(750, 450);
        setLocation(350, 150);
        setVisible(true);
    }

    public void loadBooks() {
        try {
            Conn c = new Conn();

            String query = "SELECT * FROM Books";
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