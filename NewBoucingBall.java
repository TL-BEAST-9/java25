import java.awt.*;
import java.awt.event.*;

class Ball extends Thread 
{
    Panel box;
    static final int xsize=10;
    static final int ysize=10;
    int x,y;
    int count;
    int dx,dy;
    Color cr;
    
    Ball(Panel p)
    {
        super();
        box=p;
        x=0;
        count=0;
        y=(int)(Math.random()*400); //x=column, y=row
        dx=dy=2;

        cr=new Color((int)(Math.random()*255),(int)(Math.random()*255),(int)(Math.random()*255));
        start();
    }

    public void run()
    {
        while (true) { 
             if(count>25)
        {
            break;
        }
            move();
            try
            {
                Thread.sleep(5);
            }
            catch(Exception e){}
        }
    }
    public void move()
    {
        Graphics g=box.getGraphics();
        g.setColor(Color.WHITE);
        g.fillOval(x,y,xsize,ysize);
         g.setColor(cr);
        g.fillOval(x,y,xsize,ysize);
        x+=dx;
        y+=dy;
        Dimension d=box.getSize();

        if(x<0)
        {
            x=0;
            dx=-dx;
            count++;
        }
        if(x+xsize>d.width)
        {
            x=d.width-xsize;
            dx=-dx;
             count++;
        }
        if(y<0)
        {
            y=0;
            dy=-dy;
             count++;
        }
        if(y+ysize>d.height)
        {
            y=d.height-ysize;
            dy=-dy;
             count++;
        }
    }
}

public class NewBoucingBall extends Frame implements ActionListener
{
    Button b1,b2;
    Panel p,q;    

    public NewBoucingBall()
    {
        super("Bouncing ball");
        
        p=new Panel();
        q=new Panel();

        b1=new Button("Start");
        b2=new Button("Exit");

        b1.addActionListener(this);
        b2.addActionListener(this);

        q.add(b1);
        q.add(b2);

        add(q,BorderLayout.SOUTH);
        add(p,BorderLayout.CENTER);

        setSize(400,400);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        Button b=(Button) e.getSource();

        if(b==b1)
        {
            Ball obj=new Ball(p);
        }
        else
        {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new NewBoucingBall();
    }
}