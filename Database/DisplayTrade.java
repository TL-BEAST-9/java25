import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DisplayTrade {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://127.0.0.1:3306/tmp123?characterEncoding=utf8",
            "root",
            "Lotuscse@#wces"
        );
        PreparedStatement ps = con.prepareStatement("SELECT * FROM trade");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            int tid = rs.getInt("tid");              
            String tnm = rs.getString("tnm");        
            boolean tstate = rs.getBoolean("tstate"); 
                                
            System.out.println("Trade ID: " + tid + ", Name: " + tnm + ", State: " + tstate);
        }

        rs.close();
        ps.close();
        con.close();
    }
}