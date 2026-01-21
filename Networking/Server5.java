import java.net.*;
import java.io.*;
import java.util.*;

class Server5 extends Thread {
    ServerSocket ss;
    Socket s;
    BufferedReader br;

    LinkedList<DataOutputStream>ls;
    String str;
    DataOutputStream dos;
    Server5(){
        super("Server");
        try {
            ss=new ServerSocket(4834);
            ls=new LinkedList<DataOutputStream>();
            br=new BufferedReader(new InputStreamReader(System.in));
        } catch (Exception e) {}
            while(true) {
                try{
                    s=ss.accept();
                    dos=new DataOutputStream(s.getOutputStream());
                    ls.add(dos);
                    start();
                }
                catch(Exception e){}
            }
        
        }
    public void run(){
        while (true) { 
            try{
            System.out.println("Msg to client");
            str=br.readLine();
            int i=0;
            int n=ls.size();

            while(i<n)
            {
                try{
               dos=ls.get(i);
               dos.writeUTF(str);
               i++;
                }
                catch(Exception e){}

            }

            
            if(str.equals("Bye"))
              break;
            
            }catch(Exception e){}
        }
    }
    public static void main(String[] args) {
        Server5 a=new Server5();
    }
}