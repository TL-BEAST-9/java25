import java.io.*;
import java.net.*;
public class Client3 
{
    public static void main(String[] args) throws Exception {
        Socket s=new Socket("LocalHost",5555);
        DataOutputStream dos =new DataOutputStream(s.getOutputStream());
        DataInputStream dis=new DataInputStream(s.getInputStream());
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter file name to be copied");
        String str=br.readLine();
        dos.writeUTF(str);//sends File name to server
        boolean result=dis.readBoolean();
        if(result==false)
        {
            System.out.println("Source file not found");

            dos.close();
            dis.close();
            s.close();
        }
        System.out.println("Enter Destination file name");
        str=br.readLine();
        FileOutputStream fos=new FileOutputStream(str);
        int val=0;
        while (true) { 
            val=dis.readInt();
            fos.write(val);
            if(val==-1)
            break;

        }
        dos.close();
        dis.close();
        fos.close();
        s.close();
    }    
}