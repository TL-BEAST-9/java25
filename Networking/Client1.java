
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;


public class Client1
{
   public static void main(String[] args) throws Exception
   {
        Socket s=new Socket("Localhost",5051);

        DataOutputStream dos=new DataOutputStream(s.getOutputStream());
        DataInputStream dis=new DataInputStream(s.getInputStream());

        String str=dis.readUTF(); //Reads message send by srever

        System.out.println("From server :"+str);

        str="Thank You";

        dos.writeUTF(str); //sends message to server

        dos.close();
        dis.close();

   }
}