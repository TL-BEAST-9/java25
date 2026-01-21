import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteTrade {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://127.0.0.1:3306/tmp123?characterEncoding=utf8",
            "root",
            "Lotuscse@#wces"
        );

        PreparedStatement ps = con.prepareStatement("DELETE FROM trade WHERE tid = ?");

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Trade ID to delete: ");
        int tid = sc.nextInt();

        ps.setInt(1, tid);
        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Trade record with ID " + tid + " deleted successfully.");
        } else {
            System.out.println("No trade found with ID " + tid + ".");
        }

        sc.close();
        ps.close();
        con.close();
    }
}
