import java.awt.*;
import java.awt.event.*;
import java.util.*;
public class TClock extends Frame implements ActionListener,Runnable
{
    Thread th;
    String s;
    TextField t1;
    Label l1;
    Date d1;
    Button b1,b2;
    boolean flg;


    public TClock() 
    {
        super("Timer");
        l1=new Label("Time");
        t1=new TextField(20);
        t1.setEditable(false);
        b1=new Button("Start");
        b2=new Button("Stop");
        b1.addActionListener(this);
        b2.addActionListener(this);
        setLayout(new FlowLayout());
        add(l1);
        add(t1);
        add(b1);
        add(b2);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e)
            {
                System.exit(0);
            }
        });
        setSize(400,400);
        setVisible(true);
    }

    public void tstart()
    {
        th=new Thread(this);
        flg=true;
        th.start();        
    }
    
    public void tstop()
    {
        flg=false;
    }

    public void run()
    {
        while (flg) 
        { 
           try
           {
            d1=new Date();
            s=""+d1.getHours()+":"+d1.getMinutes()+":"+d1.getSeconds();
            t1.setText(s);
            Thread.sleep(900);
           }
           catch(Exception e){}           
        }
    }

   public void actionPerformed(ActionEvent e)
   {
      Button b=(Button)e.getSource();
      if(b==b1)
        tstart();
      else
        tstop();            
   }
   
   public static void main(String[] args) {
      TClock a=new TClock();
   }
}