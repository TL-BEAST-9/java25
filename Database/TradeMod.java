import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement; // Added import for PreparedStatement
import java.sql.ResultSet;
import java.util.Scanner; // Added import for Scanner

public class TradeMod {
    public static void main(String [] args)throws Exception{
        Class.forName("com.mysql.cj.jdbc.Driver"); 
        Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/tmp123?characterEncoding=utf8", "root", "Lotuscse@#wces");//Connection
        PreparedStatement ps1 = con.prepareStatement("UPDATE trade SET tnm = ?, tstate = true WHERE tid = ?");
        PreparedStatement ps2 = con.prepareStatement("select * from Trade where tid = ?");
        ResultSet rs=null;
        int tid; 
        String tnm; 
        boolean tstate = true;
        Scanner s = new Scanner(System.in);
        while (true) { 
            System.out.println("Trade ID:");
            tid = s.nextInt();
            if(tid==0)
            break;
            ps2.setInt(1,tid);
            rs=ps2.executeQuery();
            if(rs.next()==false)
            {
                System.out.println("Record Not Exists");
                continue;
            }
            tstate=rs.getBoolean(3);
            if(tstate==false)
            {
                System.out.println("Record Deleted...Cant modify");
                continue;
            }
            System.out.println("Trade Name:"); 
            tnm = s.next(); 
            ps1.setString(1, tnm); 
            ps1.setInt(2, tid); 
            ps1.executeUpdate();
            System.out.println("Record Modified");
        }
        con.close();
        ps1.close();
    }
}