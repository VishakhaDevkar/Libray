package Library;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class Signup extends JFrame implements ActionListener {

    // 15 Labels
    JLabel l1, l2, l3, l4, l5, l6, l7, l8, l9, l10, l11, l12, l13, l14, l15;

    // 7 TextFields (only 5 normal textfields + 2 password fields)
    JTextField tf1, tf2, tf3, tf4, tf7;
    JPasswordField tf5, tf6;

    // 5 RadioButtons
    JRadioButton r1, r2, r3, r4, r5;

    // Buttons
    JButton b1, b2, b3;

    public Signup() {

        setTitle("New Account Application Form");
        getContentPane().setBackground(Color.white);
        setLayout(null);

        // Heading Label
        l1 = new JLabel("NEW USER SIGN UP FORM");
        l1.setFont(new Font("Arial", Font.BOLD, 25));
        l1.setBounds(220, 20, 400, 40);
        add(l1);

        // Label 2 - Name
        l2 = new JLabel("Full Name:");
        l2.setFont(new Font("Tahoma", Font.BOLD, 16));
        l2.setBounds(80, 100, 150, 30);
        add(l2);

        tf1 = new JTextField();
        tf1.setBounds(250, 100, 200, 30);
        add(tf1);

        // Label 3 - Student ID
        l3 = new JLabel("Student ID:");
        l3.setFont(new Font("Tahoma", Font.BOLD, 16));
        l3.setBounds(80, 150, 150, 30);
        add(l3);

        tf2 = new JTextField();
        tf2.setBounds(250, 150, 200, 30);
        add(tf2);

        // Label 4 - Email
        l4 = new JLabel("Email:");
        l4.setFont(new Font("Tahoma", Font.BOLD, 16));
        l4.setBounds(80, 200, 150, 30);
        add(l4);

        tf3 = new JTextField();
        tf3.setBounds(250, 200, 200, 30);
        add(tf3);

        // Label 5 - Phone Number
        l5 = new JLabel("Phone No:");
        l5.setFont(new Font("Tahoma", Font.BOLD, 16));
        l5.setBounds(80, 250, 150, 30);
        add(l5);

        tf4 = new JTextField();
        tf4.setBounds(250, 250, 200, 30);
        add(tf4);

        // Label 6 - Password
        l6 = new JLabel("Password:");
        l6.setFont(new Font("Tahoma", Font.BOLD, 16));
        l6.setBounds(80, 300, 150, 30);
        add(l6);

        tf5 = new JPasswordField();
        tf5.setBounds(250, 300, 200, 30);
        add(tf5);

        // Label 7 - Confirm Password
        l7 = new JLabel("Confirm Password:");
        l7.setFont(new Font("Tahoma", Font.BOLD, 16));
        l7.setBounds(80, 350, 170, 30);
        add(l7);

        tf6 = new JPasswordField();
        tf6.setBounds(250, 350, 200, 30);
        add(tf6);

        // Label 8 - Address
        l8 = new JLabel("Address:");
        l8.setFont(new Font("Tahoma", Font.BOLD, 16));
        l8.setBounds(80, 400, 150, 30);
        add(l8);

        tf7 = new JTextField();
        tf7.setBounds(250, 400, 200, 30);
        add(tf7);

        // Label 9 - Gender
        l9 = new JLabel("Gender:");
        l9.setFont(new Font("Tahoma", Font.BOLD, 16));
        l9.setBounds(80, 450, 150, 30);
        add(l9);

        r1 = new JRadioButton("Male");
        r1.setBackground(Color.white);
        r1.setBounds(250, 450, 80, 30);
        add(r1);

        r2 = new JRadioButton("Female");
        r2.setBackground(Color.white);
        r2.setBounds(340, 450, 100, 30);
        add(r2);

        r3 = new JRadioButton("Other");
        r3.setBackground(Color.white);
        r3.setBounds(450, 450, 80, 30);
        add(r3);

        // Label 10 - Account Type
        l10 = new JLabel("Account Type:");
        l10.setFont(new Font("Tahoma", Font.BOLD, 16));
        l10.setBounds(80, 500, 150, 30);
        add(l10);

        r4 = new JRadioButton("Student");
        r4.setBackground(Color.white);
        r4.setBounds(250, 500, 100, 30);
        add(r4);

        r5 = new JRadioButton("Admin");
        r5.setBackground(Color.white);
        r5.setBounds(360, 500, 100, 30);
        add(r5);

        // Grouping Radio Buttons
        ButtonGroup bg1 = new ButtonGroup();
        bg1.add(r1);
        bg1.add(r2);
        bg1.add(r3);

        ButtonGroup bg2 = new ButtonGroup();
        bg2.add(r4);
        bg2.add(r5);

        // Remaining Labels (11 to 15)
        l11 = new JLabel("Library Name: XYZ Library");
        l11.setFont(new Font("Tahoma", Font.PLAIN, 14));
        l11.setBounds(500, 100, 250, 30);
        add(l11);

        l12 = new JLabel("Fill All Details Carefully");
        l12.setFont(new Font("Tahoma", Font.PLAIN, 14));
        l12.setBounds(500, 150, 250, 30);
        add(l12);

        l13 = new JLabel("Password must be strong");
        l13.setFont(new Font("Tahoma", Font.PLAIN, 14));
        l13.setBounds(500, 200, 250, 30);
        add(l13);

        l14 = new JLabel("Contact Admin if Issue");
        l14.setFont(new Font("Tahoma", Font.PLAIN, 14));
        l14.setBounds(500, 250, 250, 30);
        add(l14);

        l15 = new JLabel("All Fields are Mandatory");
        l15.setFont(new Font("Tahoma", Font.BOLD, 14));
        l15.setBounds(500, 300, 250, 30);
        add(l15);

        // Buttons
        b1 = new JButton("Submit");
        b1.setBounds(200, 580, 100, 35);
        add(b1);

        b2 = new JButton("Clear");
        b2.setBounds(320, 580, 100, 35);
        add(b2);

        b3 = new JButton("Back");
        b3.setBounds(440, 580, 100, 35);
        add(b3);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);

        // Frame settings
        setSize(800, 700);
        setLocation(300, 80);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new Signup();
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        // SUBMIT BUTTON
        if (ae.getSource() == b1) {

            String name = tf1.getText();
            String sid = tf2.getText();
            String email = tf3.getText();
            String phone = tf4.getText();
            String pass = new String(tf5.getPassword());
            String cpass = new String(tf6.getPassword());
            String address = tf7.getText();

            String gender = "";
            if (r1.isSelected()) gender = "Male";
            else if (r2.isSelected()) gender = "Female";
            else if (r3.isSelected()) gender = "Other";

            String type = "";
            if (r4.isSelected()) type = "Student";
            else if (r5.isSelected()) type = "Admin";

            // Validation
            if (name.equals("") || sid.equals("") || email.equals("") || phone.equals("") ||
                    pass.equals("") || cpass.equals("") || address.equals("") ||
                    gender.equals("") || type.equals("")) {

                JOptionPane.showMessageDialog(null, "All Fields are Mandatory!");
                return;
            }

            if (!pass.equals(cpass)) {
                JOptionPane.showMessageDialog(null, "Password Not Matching!");
                return;
            }

            try {
            	Conn c = new Conn();

            	String query = "INSERT INTO Signup(fullname, studentid, email, phone, password, gender, accounttype, address) "
            	        + "VALUES(?,?,?,?,?,?,?,?)";

            	java.sql.PreparedStatement pst = c.con.prepareStatement(query);

            	pst.setString(1, name);
            	pst.setString(2, sid);
            	pst.setString(3, email);
            	pst.setString(4, phone);
            	pst.setString(5, pass);
            	pst.setString(6, gender);
            	pst.setString(7, type);
            	pst.setString(8, address);

            	int row = pst.executeUpdate();

            	if (row > 0) {
            	    JOptionPane.showMessageDialog(null, "Data Inserted Successfully!");
            	} else {
            	    JOptionPane.showMessageDialog(null, "Insert Failed!");
            	}

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error! Data Not Saved. Student ID May Already Exist.");
            }
        }

        // CLEAR BUTTON
        else if (ae.getSource() == b2) {

            tf1.setText("");
            tf2.setText("");
            tf3.setText("");
            tf4.setText("");
            tf5.setText("");
            tf6.setText("");
            tf7.setText("");

            r1.setSelected(false);
            r2.setSelected(false);
            r3.setSelected(false);
            r4.setSelected(false);
            r5.setSelected(false);
        }

        // BACK BUTTON
        else if (ae.getSource() == b3) {
            this.setVisible(false);
            new Login();
        }
    }
}