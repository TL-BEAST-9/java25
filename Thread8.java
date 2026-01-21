import java.awt.*;
import java.awt.event.*;

class ThreadA extends Thread{
    Graphics g;
    boolean flg;
    ThreadA(Graphics g)
    {
        super();
        this.g=g;
    }   
    void tStart()
    {
        flg=true;
        start();
    }
    void tStop()
    {
        flg=false;
    }
    public void run()
    {
        while(flg)
        {
            int a=(int)(Math.random()*400);
            int b=(int)(Math.random()*400);
            int r1=(int)(Math.random()*255);
            int g1=(int)(Math.random()*255);
            int b1=(int)(Math.random()*255);
            g.setColor(new Color(r1,b1,g1));
            g.fillOval(a, b, 20, 20);
            try{
                Thread.sleep(500);
            }
            catch(Exception e){}
        }
    }
}
class ThreadB extends Thread{
    Graphics g;
    boolean flg;
    ThreadB(Graphics g)
    {
        super();
        this.g=g;
    }   
    void tStart()
    {
        flg=true;
        start();
    }
    void tStop()
    {
        flg=false;
    }
    public void run()
    {
        while(flg)
        {
            int a=(int)(Math.random()*400);
            int b=(int)(Math.random()*400);
            int r1=(int)(Math.random()*255);
            int g1=(int)(Math.random()*255);
            int b1=(int)(Math.random()*255);
            g.setColor(new Color(r1,b1,g1));
            g.fillRect(a, b, 20, 20);
            try{
                Thread.sleep(1000);
            }
            catch(Exception e){}
        }
    }
}
public class Thread8 extends Frame
{
  ThreadA a;
  ThreadB b;
  boolean flg;

  Thread8()
  {
    super("Thread");
    flg=false;
    addMouseListener(new MouseAdapter()
    {
      public void mouseClicked(MouseEvent e)
      {
        if(flg==false)
        {
           begin();
            flg=true;
        }
        else
        {
           end();
            flg=false;
        }
      }
    });
    addWindowListener(new WindowAdapter() {
        public void windowClosing(WindowEvent e) {
            System.exit(0);
        }
    });
    setSize(420,420);
    setVisible(true);
  }
  void begin()
  {
    a = new ThreadA(getGraphics());
    b = new ThreadB(getGraphics());
    a.tStart();
    b.tStart();
  }
  void end()
  {
    a.tStop();
    b.tStop();
  }

  public static void main(String[] args) {
    Thread8 thread8 = new Thread8();
  }
}