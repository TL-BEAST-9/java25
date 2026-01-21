import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.LinkedList;

class DShape implements Serializable
{
    int x,y;
    int w,h;
    Color cr;
    int shp;
    DShape(int a, int b, int c, int d, Color e, int shp)
    {
        x=a; y=b; w=c; h=d; cr=e; this.shp=shp;
    }
    void draw(Graphics g)
    {
        g.setColor(cr);
        if(shp==1)
        g.drawOval(x, y, w, h);
    }
}
public class Mouse6 extends Frame
{
    int x,y,w,h,flg;
    Color cr;
    DShape obj;
    LinkedList<DShape>ls;
    public Mouse6()
    {
        super("Mouse");
        flg=0;
        ls=new LinkedList<DShape>();
        addWindowListener(new WindowAdapter()
        {
            public void windowOpened(WindowEvent e)
            {
                open();
            }
            public void windowClosing(WindowEvent e)
            {
                save();
                System.exit(0);
            }
        });
        addMouseListener(new MouseAdapter()
        {
            public void mouseClicked(MouseEvent e)
            {
                if(flg==0)
                {
                    x=e.getX();
                    y=e.getY();
                    flg=1;
                }
                else
                {
                    w=e.getX()-x;
                    h=e.getY()-y;
                    int r=(int)(Math.random()*255);
                    int g=(int)(Math.random()*255);
                    int b=(int)(Math.random()*255);
                    cr=new Color(r,g,b);
                    obj=new DShape(x,y,w,h,cr,1);
                    ls.add(obj);
                    repaint();
                    flg=0;
                }
            }
        });
        setSize(800,800);
        setVisible(true);
    }
    public void paint(Graphics g)
    {
        int i=0; int n=ls.size();
        while(i<n)
        {
            obj=ls.get(i);
            obj.draw(g);
            i++;
        }
    }
    void open()
    {
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        try {
            fis = new FileInputStream("draw.tat");
            ois = new ObjectInputStream(fis);
            ls = (LinkedList<DShape>) ois.readObject();
            ois.close();
            fis.close();
        } catch (Exception e) 
        {
            e.printStackTrace();
        }
    }
    void save()
    {
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            fos = new FileOutputStream("draw.tat");
            oos = new ObjectOutputStream(fos);
            oos.writeObject(ls);
            oos.close();
            fos.close();
        } catch (Exception e) 
        {
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        Mouse6 a=new Mouse6();
    }
}