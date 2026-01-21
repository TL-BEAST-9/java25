import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class Server6 {
    public static void main(String[] args) {
        try (ServerSocket ss = new ServerSocket(8234)) {
            while (true) {
                Socket s = ss.accept();
                DataInputStream dis = new DataInputStream(s.getInputStream());
                String cnm = dis.readUTF(); // reads client name 
                Comm co = new Comm(s, cnm);
            }
        } catch (Exception e) {
           
        }
    }
}

class Comm extends Thread {
    private String cnm;
    private Socket s;
    private BufferedReader br;
    private DataInputStream dis;
    private DataOutputStream dos;

    Comm(Socket s, String cnm) throws Exception {
        super(cnm);
        this.s = s;
        this.cnm = cnm;
        this.dos = new DataOutputStream(s.getOutputStream());
        this.dis = new DataInputStream(s.getInputStream());
        this.br = new BufferedReader(new InputStreamReader(System.in));
        start();
    }

    public void run() {
        try {
            while (true) {
                chat();
            }
        } catch (Exception e) {
            
        }
    }

    synchronized void chat() throws Exception {
        String str = dis.readUTF(); // reads message sent by client
        System.err.println("From " + cnm + ": " + str);
        System.err.print("Message to " + cnm + ": ");
        str = br.readLine();
        dos.writeUTF(str);
    }
}