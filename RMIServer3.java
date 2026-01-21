import java.rmi.Naming;
import java.rmi.Remote;
import java.rmi.server.UnicastRemoteObject;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

interface Inter3 extends Remote
{
    public boolean isValid(int id, String pwd) throws Exception;
    public void deposit(int no, int amount) throws Exception;
    public int getBalance(int no) throws Exception;
    public void withdraw(int no, int amount) throws Exception;
    public boolean isValidAccount(int no) throws Exception;
    public int getOpeningBalance(int no) throws Exception;
}

class InterImpl3 extends UnicastRemoteObject implements Inter3
{
    Connection con;
    PreparedStatement ps1, ps2, ps3, ps4;
    ResultSet rs;
    InterImpl3() throws Exception
    {
        super();
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bank?characterEncoding=utf8", "root", "Lotuscse@#wces");
            ps1 = con.prepareStatement("select * from login where id=? and pwd=?");
            ps2 = con.prepareStatement("select * from account where ano=?");
            ps3 = con.prepareStatement("insert into transaction values(?,?)");
            ps4 = con.prepareStatement("select sum(tamt) from transaction where tno=?");
        }
        catch(Exception e){
            System.out.println("" + e);
        }
    }

    public boolean isValid(int id, String pwd) throws Exception
    {
        boolean res = false;
        try
        {
            ps1.setInt(1, id);
            ps1.setString(2, pwd);
            rs = ps1.executeQuery();
            res = rs.next();
        }
        catch(Exception e){}
        return res;
    }

    public boolean isValidAccount(int no) throws Exception
    {
        boolean res = false;
        try
        {
            ps2.setInt(1, no);
            rs = ps2.executeQuery();
            res = rs.next();
        }
        catch(Exception e){}
        return res;
    }

    // Fixed method name from 'deposite' to 'deposit'
    public void deposit(int no, int amount) throws Exception
    {
        try
        {
            ps3.setInt(1, no);
            ps3.setInt(2, amount);
            ps3.executeUpdate();
        }
        catch(Exception e){}
    }

    public void withdraw(int no, int amount) throws Exception
    {
        try
        {
            ps3.setInt(1, no);
            ps3.setInt(2, -amount);
            ps3.executeUpdate();
        }
        catch(Exception e){}
    }

    public int getOpeningBalance(int no) throws Exception
    {
        int obal = 0;
        try
        {
            ps2.setInt(1, no);
            rs = ps2.executeQuery();
            if(rs.next())
                obal = rs.getInt(3);
        }
        catch(Exception e1){}
        return obal;
    }

    public int getBalance(int no) throws Exception
    {
        int bal = 0;
        try
        {
            ps4.setInt(1, no);
            rs = ps4.executeQuery();
            if(rs.next())
                bal = rs.getInt(1);
        }
        catch(Exception e){}
        return bal;
    }
}

public class RMIServer3 
{
    public static void main(String args[]) throws Exception
    {
        InterImpl3 obj = new InterImpl3();
        Naming.rebind("abc123", obj);
        System.out.println("Server is ready...");
    }    
}