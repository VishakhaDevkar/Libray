// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package Library;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class Home extends JFrame implements ActionListener {
   JButton b1;
   JButton b2;
   JButton b3;
   JButton b4;
   JButton b5;

   public Home() {
      this.setTitle("Library Dashboard");
      this.getContentPane().setBackground(Color.white);
      this.setLayout((LayoutManager)null);
      JLabel l1 = new JLabel("WELCOME TO LIBRARY DASHBOARD");
      l1.setFont(new Font("Arial", 1, 22));
      l1.setBounds(120, 40, 450, 40);
      this.add(l1);
      this.b1 = new JButton("View Books");
      this.b1.setBounds(200, 120, 200, 35);
      this.add(this.b1);
      this.b2 = new JButton("Search Book");
      this.b2.setBounds(200, 180, 200, 35);
      this.add(this.b2);
      this.b3 = new JButton("Issue Book");
      this.b3.setBounds(200, 240, 200, 35);
      this.add(this.b3);
      this.b4 = new JButton("Return Book");
      this.b4.setBounds(200, 300, 200, 35);
      this.add(this.b4);
      this.b5 = new JButton("Logout");
      this.b5.setBounds(200, 360, 200, 35);
      this.add(this.b5);
      this.b1.addActionListener(this);
      this.b2.addActionListener(this);
      this.b3.addActionListener(this);
      this.b4.addActionListener(this);
      this.b5.addActionListener(this);
      this.setSize(600, 500);
      this.setLocation(350, 150);
      this.setVisible(true);
      this.setDefaultCloseOperation(3);
   }

   public static void main(String[] args) {
      new Home();
   }

   public void actionPerformed(ActionEvent ae) {
      if (ae.getSource() == this.b1) {
         JOptionPane.showMessageDialog((Component)null, "Opening View Books Page...");
         new ViewBooks();
      } else if (ae.getSource() == this.b2) {
         JOptionPane.showMessageDialog((Component)null, "Opening Search Book Page...");
         new SearchBook();
      } else if (ae.getSource() == this.b3) {
         JOptionPane.showMessageDialog((Component)null, "Opening Issue Book Page...");
         new IssueBook();
      } else if (ae.getSource() == this.b4) {
         JOptionPane.showMessageDialog((Component)null, "Opening Return Book Page...");
         new ReturnBook();
      } else if (ae.getSource() == this.b5) {
         JOptionPane.showMessageDialog((Component)null, "Logging Out...");
         this.setVisible(false);
         new Login();
      }

   }
}
