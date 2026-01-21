import java.io.*;
import java.net.Socket;

public class Client6 extends Thread
{
    DataInputStream dis;
    DataOutputStream dos;
    BufferedReader br;
    Socket s;
    String str;
    String cnm;

    Client6(String cnm)throws Exception
    {
        super("cnm");
        this.cnm=cnm;
        s=new Socket("Localhost",8234);
        dos=new DataOutputStream(s.getOutputStream());
        dis=new DataInputStream(s.getInputStream());
        br=new BufferedReader(new InputStreamReader(System.in));
        dos.writeUTF(cnm); //sends client name to the server
        start();
    }
    public void run()
    {
        try
        {
            chat();// Call a method to handle chat functionality
        }
        catch(Exception e){}
    }
    synchronized void chat() throws Exception
    {
        while (true) { // Use a loop to keep chatting until "Bye" is received
            System.err.println("Message to Server :");
            str = br.readLine();
            dos.writeUTF(str); // Sends message to server
            if (str.equals("Bye")) {
                break; // Exit the chat method
            }
            str = dis.readUTF();
            System.out.println("From server: " + str);
        }
    }
    public static void main(String[] args)throws Exception {
        if(args.length!=1)
        return;

        Client6 a=new Client6(args[0]);
    }
}        