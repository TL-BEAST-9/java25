import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement; // Added import for PreparedStatement
import java.util.Scanner; // Added import for Scanner

public class TradeAdd {
    public static void main(String [] args)throws Exception{
        Class.forName("com.mysql.jdbc.Driver"); 
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/tmp123?characterEncoding=utf8", "root", "Lotuscse@#wces");//Connection
        PreparedStatement ps = con.prepareStatement("insert into trade values(?,?,?)");
        int no; 
        String nm; 
        boolean state = true;
        Scanner s = new Scanner(System.in);
        while (true) { 
            System.out.println("Trade ID:");
            no = s.nextInt();
            System.out.println("Trade Name:"); 
            nm = s.next(); 
            ps.setInt(1, no); 
            ps.setString(2, nm); 
            ps.setBoolean(3, state);
            ps.executeUpdate();
            System.out.println("Row inserted");
            con.close();
            ps.close();
        }
    }
}