import java.rmi.Remote;
import java.rmi.server.UnicastRemoteObject;

interface inter1 extends Remote
{
    public int getNumber(int limit) throws Exception;
}
class InterImpl1 extends UnicastRemoteObject implements inter1
{
    InterImpl1() throws Exception
    {
        super();
    }
    public int getNumber(int limit) throws Exception
    {
        return (int)(Math.random()*limit);
    }
}
public class RMIServer1
{
    public static void main(String[] args)throws Exception
    {
        InterImpl1 obj=new InterImpl1();
        java.rmi.Naming.rebind("abc",obj); //Naming the object
        System.out.println("Server Started");
}
}