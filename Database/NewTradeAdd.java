import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement; // Added import for PreparedStatement
import java.sql.ResultSet;
import java.util.Scanner; // Added import for Scanner

public class NewTradeAdd {
    public static void main(String [] args)throws Exception{
        Class.forName("com.mysql.cj.jdbc.Driver"); 
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/tmp123?characterEncoding=utf8", "root", "Lotuscse@#wces");//Connection
        PreparedStatement ps1 = con.prepareStatement("insert into trade values(?,?,?)");
        PreparedStatement ps2 = con.prepareStatement("select * from Trade where tid = ?");
        ResultSet rs=null;
        int no; 
        String nm; 
        boolean state = true;
        Scanner s = new Scanner(System.in);
        while (true) { 
            System.out.println("Trade ID:");
            no = s.nextInt();
            if(no==0)
            break;
            ps2.setInt(1,no);
            rs=ps2.executeQuery();
            if(rs.next()==true)
            {
                System.err.println("Record Exists");
                continue;
            }
            System.out.println("Trade Name:"); 
            nm = s.next(); 
            ps1.setInt(1, no); 
            ps1.setString(2, nm); 
            ps1.setBoolean(3, state);
            ps1.executeUpdate();
            System.out.println("Row inserted");
        }
        con.close();
        ps1.close();
    }
}