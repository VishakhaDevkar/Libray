package Library;

import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;

public class Conn {

   Connection con;
   Statement stmt;

    public Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Librarymanagement",
                    "root",
                    "vish@123"
            );
            System.out.println("Connected DB: " + con.getCatalog());
            stmt=con.createStatement();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}