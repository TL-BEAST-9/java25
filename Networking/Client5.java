import java.io.*;
import java.net.*;


public class Client5
{
  Socket s;
  DataInputStream dis;
  String str;

  Client5()
  {
    try {
        s=new Socket("localhost",4834);
         dis=new DataInputStream(s.getInputStream());

         while (true) { 
             str=dis.readUTF();
             System.out.println(str);

             if(str.equals("Bye")){
                break;
             }

         }


    } 
    catch (Exception e) { }
  }


  public static void main(String[] args) {
      Client5 a=new Client5();
  }
}