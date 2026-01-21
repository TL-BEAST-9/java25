import java.rmi.Naming;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

interface inter2 extends Remote
{
    public int isPrime(int no) throws RemoteException;
    public int count(int no) throws RemoteException;
}

class InterImpl2 extends UnicastRemoteObject implements inter2
{
    InterImpl2() throws Exception
    {
        super();
    }

    public int isPrime(int no) throws RemoteException
    {
        int i=2;
        while(i<no)
        {
            if(no%i==0)
                break;
            i++;
        }
        return (i==no)?1:0;
    }

    public int count(int no) throws RemoteException
    {
        int cnt=0;
        while(no>0)
        {
            cnt++;
            no/=10;
        }
        return cnt;
    }
}

public class RMIServer2
{
    public static void main(String[] args) throws Exception
    {
        InterImpl1 obj=new InterImpl1();
        Naming.rebind("abc",obj);
        System.out.println("Server is ready...");
    }
}