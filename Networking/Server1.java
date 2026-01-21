import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Server1
{
    public static void main(String[] args) throws Exception
    {
        ServerSocket ss=new ServerSocket(5051);
        System.out.println("Server Started");

        Socket s=ss.accept(); //server is waiting for client

        DataOutputStream dos=new DataOutputStream(s.getOutputStream());
        DataInputStream dis=new DataInputStream(s.getInputStream());

        String str="Welcome";

        dos.writeUTF(str); //send message to client

        str=dis.readUTF();

        System.out.println("From client"+str);

        dos.close();
    }
}