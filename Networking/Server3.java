
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Server3
{
    public static void main(String[] args) throws Exception
    {
        ServerSocket ss=new ServerSocket(5555);
        System.out.println("Server Started");

        Socket s=ss.accept(); // Server is waiting for client

        DataInputStream dis=new DataInputStream(s.getInputStream());
        DataOutputStream dos=new DataOutputStream(s.getOutputStream());

        String str=dis.readUTF(); //reads file name send by client

        File f=new java.io.File(str);

        boolean res=f.exists();

        dos.writeBoolean(res);

        if(res==false)
        {
            System.out.println("Source File not Found");

            dos.close();
            dis.close();
            s.close();
            return;
        }

        FileInputStream fis=new FileInputStream(f);

        int val=0;
       
        while (true) 
        { 
            val=fis.read();// reads a byte from file
            dos.writeInt(val); //sends byte to the client

            if(val==-1)
            break;
        }
        fis.close();
        dos.close();
        dis.close();
        s.close();

    }
}

