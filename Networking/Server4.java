import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;

public class Server4 extends Frame implements ActionListener, Runnable
{
    Label l1,l2;
    TextArea t1,t2;
    Button b1,b2;
    Thread th;
    ServerSocket ss;
    Socket s;

    DataInputStream dis;
    DataOutputStream dos;

    Server4()
    {
        super("Server");

        l1=new Label("From Client");
        l2=new Label("To Client");

        t1=new TextArea("",10,17, TextArea.SCROLLBARS_BOTH);
        t2=new TextArea("",10,17, TextArea.SCROLLBARS_BOTH);

        b1=new Button("Send");
        b2=new Button("Clear");

        b1.addActionListener(this);
        b2.addActionListener(this);

        setLayout(null);

        l1.setBounds(50,50,100,20);
        t1.setBounds(50,80,150,100);
        l2.setBounds(50,190,100,20);
        t2.setBounds(50,220,150,100);
        b1.setBounds(50,330,70,20);
        b2.setBounds(50,360,70,20);

        add(l1);
        add(t1);
        add(l2);
        add(t2);
        add(b1);
        add(b2);

        setSize(250,400);
        setLocation(50,50);

         addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        });
        setVisible(true);

        try
        {
            ss=new ServerSocket(60,60);
            s=ss.accept();

            dos=new DataOutputStream(s.getOutputStream());
            dis=new DataInputStream(s.getInputStream());

             th=new Thread(this);
             th.start();
        }
        catch(Exception e){}

    }
    public void actionPerformed(ActionEvent e)
    {
        Button b=(Button)e.getSource();
        if(b==b2)
        t2.setText("");
        else
        {
        try {
            dos.writeUTF(t2.getText()); // sends msg to client
        } catch (Exception e1) {}
        }
    }

    public void run()
    {
        while (true) { 
            try
            {
                String str=dis.readUTF(); //reads msg send by client
                str=t1.getText()+"\n"+str;

                t1.setText(str);
            }
            catch (Exception e) {
               
            }
        }
    }
}