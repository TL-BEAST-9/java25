import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class Server2
{
    public static void main(String[] args) throws Exception
    {
        ServerSocket ss = new ServerSocket(2025);
        System.out.println("Server Started");

        Socket s = ss.accept();

        DataOutputStream dos = new DataOutputStream(s.getOutputStream());
        DataInputStream dis = new DataInputStream(s.getInputStream());

        String cnm = dis.readUTF();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        while (true) { 
            System.out.println("Message to :" + cnm + " :");
            String str = br.readLine();

            dos.writeUTF(str); 

            if (str.equals("bye"))
                break;

            str = dis.readUTF(); 

            System.out.println("Message From:" + cnm + ":" + str);

            if (str.equals("bye"))
                break;
        }
        dos.close();
        dis.close();
    }
}