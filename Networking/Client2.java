import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.Socket;

public class Client2
{
    public static void main(String[] args) throws Exception
    {
        if(args.length != 1)
            return;

        String cnm = args[0];
        Socket s = new Socket("localhost", 6666);
        //Socket s = new Socket("Localhost", 2025);
        DataOutputStream dos = new DataOutputStream(s.getOutputStream());
        DataInputStream dis = new DataInputStream(s.getInputStream());
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        dos.writeUTF(cnm);

        while(true)
        {
            String str = dis.readUTF();
            System.out.println("Message from server:" + str);
            if(str.equals("bye"))
                break;
            System.out.println("Message to server:");
            str = br.readLine();
            dos.writeUTF(str);
            if(str.equals("bye"))
                break;
        }
        dos.close();
        dis.close();
    }
}


