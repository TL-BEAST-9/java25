
import java.net.DatagramPacket;
import java.net.DatagramSocket;


public class Server7
{
    public static void main(String[] args) throws Exception{
        DatagramSocket ds=new DatagramSocket(5123);
        System.out.println("Server Started");
        byte[] rd=new byte[1024];
        DatagramPacket dp=null;
        while (true) { 
            dp=new DatagramPacket(rd,rd.length);
            ds.receive(dp);
            String str=new String(dp.getData(),0,dp.getLength());
            System.out.println(str);
            if(str.equals("Bye"))
            break;
        }
    }
}