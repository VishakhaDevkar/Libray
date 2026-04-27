package Library;

import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.time.LocalDate;
import javax.swing.*;

public class ReturnBook extends JFrame implements ActionListener {

    JLabel l1, l2;
    JTextField tf1, tf2;
    JButton b1;

    public ReturnBook() {

        setTitle("Return Book");
        getContentPane().setBackground(Color.white);
        setLayout(null);

        l1 = new JLabel("Enter Student ID:");
        l1.setFont(new Font("Tahoma", Font.BOLD, 16));
        l1.setBounds(50, 50, 200, 30);
        add(l1);

        tf1 = new JTextField();
        tf1.setBounds(250, 50, 200, 30);
        add(tf1);

        l2 = new JLabel("Enter Book ID:");
        l2.setFont(new Font("Tahoma", Font.BOLD, 16));
        l2.setBounds(50, 100, 200, 30);
        add(l2);

        tf2 = new JTextField();
        tf2.setBounds(250, 100, 200, 30);
        add(tf2);

        b1 = new JButton("Return Book");
        b1.setBounds(180, 170, 150, 35);
        add(b1);

        b1.addActionListener(this);

        setSize(550, 300);
        setLocation(400, 200);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        String sid = tf1.getText();
        String bid = tf2.getText();

        if (sid.equals("") || bid.equals("")) {
            JOptionPane.showMessageDialog(null, "All Fields are Mandatory!");
            return;
        }

        try {
            Conn c = new Conn();

            String checkQuery = "SELECT * FROM IssuedBooks WHERE studentid='" + sid + "' AND bookid=" + bid + " AND status='Issued'";
            ResultSet rs = c.stmt.executeQuery(checkQuery);

            if (rs.next()) {

                String returnDate = LocalDate.now().toString();

                String updateIssue = "UPDATE IssuedBooks SET status='Returned', returndate='" + returnDate + "' " +
                        "WHERE studentid='" + sid + "' AND bookid=" + bid + " AND status='Issued'";

                c.stmt.executeUpdate(updateIssue);

                String updateBook = "UPDATE Books SET quantity=quantity+1 WHERE bookid=" + bid;
                c.stmt.executeUpdate(updateBook);

                JOptionPane.showMessageDialog(null, "Book Returned Successfully!");

            } else {
                JOptionPane.showMessageDialog(null, "No Issued Record Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new ReturnBook();
    }
}