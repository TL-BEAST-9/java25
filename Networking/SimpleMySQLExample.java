import java.sql.*;

public class SimpleMySQLExample {
    public static void main(String[] args) {
        // Database connection parameters
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root"; // use your MySQL username
        String password = "Lotuscse@#wces"; // use your MySQL password

        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to database
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to the database!");

            // Insert one record
            String insertQuery = "INSERT INTO students (name, marks) VALUES (?, ?)";
            PreparedStatement insertStmt = conn.prepareStatement(insertQuery);
            insertStmt.setString(1, "John");
            insertStmt.setInt(2, 85);
            insertStmt.executeUpdate();

            System.out.println("Record inserted!");

            // Retrieve and display all records
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM students");

            System.out.println("ID\tName\tMarks");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + "\t" + rs.getString("name") + "\t" + rs.getInt("marks"));
            }

            // Close the connection
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
