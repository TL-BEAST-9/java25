import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class ModifyTrade {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://127.0.0.1:3306/tmp123?characterEncoding=utf8",
            "root",
            "Lotuscse@#wces"
        );

        PreparedStatement selectStmt = con.prepareStatement("SELECT * FROM trade WHERE tid = ?");
        PreparedStatement updateStmt = con.prepareStatement("UPDATE trade SET tnm = ?, tstate = ? WHERE tid = ?");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Trade ID to modify: ");
        int tid = sc.nextInt();

        selectStmt.setInt(1, tid);
        ResultSet rs = selectStmt.executeQuery();

        if (rs.next()) {
            System.out.println("Record found: ");
            System.out.println("Current Name: " + rs.getString("tnm"));
            System.out.println("Current State: " + rs.getBoolean("tstate"));

            System.out.print("Enter new trade name: ");
            String newName = sc.next();
            System.out.print("Enter new state (true/false): ");
            boolean newState = sc.nextBoolean();

            updateStmt.setString(1, newName);
            updateStmt.setBoolean(2, newState);
            updateStmt.setInt(3, tid);
            int rows = updateStmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Record updated successfully.");
            } else {
                System.out.println("Update failed.");
            }
        } else {
            System.out.println("Trade ID not found.");
        }
        rs.close();
        sc.close();
        selectStmt.close();
        updateStmt.close();
        con.close();
    }
}
