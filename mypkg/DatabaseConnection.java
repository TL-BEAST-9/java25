package mypkg;

import java.sql.*;

public class DatabaseConnection {
    static Connection con;

    public static Connection getConnection() {
        try {
            if (con == null || con.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb", 
                    "root",                                  
                    "Lotuscse@#wces"                          
                ); 
            }
        } catch (Exception e) {
            System.out.println("DB Connection Error: " + e);
        }
        return con;
    }
}
