
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;


public class Client7
{
    public static void main(String[] args) throws Exception{
        DatagramPacket sp; //send packet
       
        byte[] sd=new byte[1024];
        DatagramSocket ds=new DatagramSocket();
        Scanner s=new Scanner(System.in);
        while (true) { 
            
            System.out.println("Message to server");
            String str=s.nextLine(); //accets data from keyborad
            sd=str.getBytes(); // converts string to array of bytes
            sp=new DatagramPacket(sd,sd.length,InetAddress.getByName("127.0.0.1"),5123);
            ds.send(sp);
            if(str.equals("Bye"))
            break;
        }
    }
}