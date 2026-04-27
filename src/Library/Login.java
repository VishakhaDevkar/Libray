package Library;

import java.awt.Color;
import java.sql.ResultSet;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Login extends JFrame implements ActionListener {

    JButton b1, b2, b3;
    JPasswordField pf2;
    JTextField tf1;

    public Login() {

        setTitle("Library Management System");
        getContentPane().setBackground(Color.white);
        setLayout(null);

        // Heading
        JLabel l1 = new JLabel("Welcome To Library Management System");
        l1.setFont(new Font("Arial", Font.BOLD, 22));
        l1.setBounds(50, 40, 600, 40);
        add(l1);

        // Student ID
        JLabel l2 = new JLabel("Enter Student ID:");
        l2.setFont(new Font("Tahoma", Font.BOLD, 18));
        l2.setBounds(120, 150, 200, 30);
        add(l2);

        tf1 = new JTextField();   // FIXED
        tf1.setBounds(320, 150, 200, 30);
        add(tf1);

        // Password
        JLabel l3 = new JLabel("Enter Password:");
        l3.setFont(new Font("Tahoma", Font.BOLD, 18));
        l3.setBounds(120, 200, 200, 30);
        add(l3);

        pf2 = new JPasswordField();   // FIXED
        pf2.setBounds(320, 200, 200, 30);
        add(pf2);

        // Buttons
        b1 = new JButton("Login");
        b1.setBounds(150, 270, 100, 30);
        add(b1);

        b2 = new JButton("Clear");
        b2.setBounds(275, 270, 100, 30);
        add(b2);

        b3 = new JButton("Sign Up");
        b3.setBounds(400, 270, 100, 30);
        add(b3);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);

        // Frame settings
        setSize(650, 400);
        setLocation(300, 150);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new Login();
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        try {

        	if (ae.getSource() == b1) {

        	    String sid = tf1.getText();
        	    String pass = new String(pf2.getPassword());

        	    // Validation for empty fields
        	    if (sid.equals("") || pass.equals("")) {
        	        JOptionPane.showMessageDialog(null, "Please Enter Student ID and Password!");
        	        return;
        	    }

        	    try {
        	        Conn c = new Conn();

        	        String query = "SELECT * FROM Signup WHERE studentid='" + sid + "' AND password='" + pass + "'";
        	        ResultSet rs = c.stmt.executeQuery(query);

        	        if (rs.next()) {
        	            JOptionPane.showMessageDialog(null, "Login Successful!");

        	            this.setVisible(false);
        	            new Home();

        	        } else {
        	            JOptionPane.showMessageDialog(null, "Invalid Student ID or Password!");
        	        }

        	    } catch (Exception e) {
        	        e.printStackTrace();
        	    }
        	}

            else if (ae.getSource() == b2) {
                tf1.setText("");
                pf2.setText("");
            }

            else if (ae.getSource() == b3) {
                this.setVisible(false);
                new Signup();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}	