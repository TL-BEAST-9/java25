import java.rmi.*;
import java.rmi.server.*;

public class RMIClient1
{
    public static void main(String[] args)throws Exception
    {
        String url="rmi://localhost/abc";
        inter1 ref=(inter1)java.rmi.Naming.lookup(url);
        System.out.println("No:"+ref.getNumber(1000));
    }
}