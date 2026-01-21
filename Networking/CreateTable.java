import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CreateTable {
    public static void main(String [] args)throws Exception{
        Class.forName("com.mysql.cj.jdbc.Driver"); //installation of driver manager 
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/tmp123", "root", "Lotuscse@#wces");//Connection
        Statement st = con.createStatement();
        String sql = "create table Trade(tid int(3) PRIMARY KEY, tnm varchar(20),tstate boolean)";

        st.executeUpdate(sql);
        System.out.println("Table Created");
    }
}