import java.awt.*;
import java.awt.event.*;

public class Frm22 extends Frame implements  KeyListener
{
    String str,msg;
    int size;
    Color fc,bc;
    Font f;

    Frm22()
    {
        super("KeyListener");
        
        msg="Press F1-Help \n\rF2-Background Color \n\rF3-ForeGround Color \n\rF4-size Plus \n\rF5-Size Minus \n\rF6-Clear \n\rBACK_SPACE-Backspace";

        f=new Font("Arial", 0, 10); //0 for Bold

        size=10;

        str=new String();

        addKeyListener(this);

        requestFocus();

        fc=new Color(0,0,0);
        bc=new Color(255,255,255);

        setSize(400,400);

         addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        });
        setVisible(true);
    }

    public void keyTyped(KeyEvent e)
    {
        str=str+e.getKeyChar();
        repaint();
    }

    public void keyReleased(KeyEvent e)
    {
        // This method is now implemented to satisfy the KeyListener interface
    }

    public void keyPressed(KeyEvent e)
    {
        if(e.getKeyCode()==KeyEvent.VK_F1)
        {
            str=msg;
            repaint();
            return;
        }

        if(e.getKeyCode()==KeyEvent.VK_F2)
        {
            int a=(int)(Math.random()*255);
            int b=(int)(Math.random()*255);
            int c=(int)(Math.random()*255);

            bc=new Color(a,b,c);

            repaint();
            return;
        }

        if(e.getKeyCode()==KeyEvent.VK_F3)// VK=virtual key
        {
            int a=(int)(Math.random()*255);
            int b=(int)(Math.random()*255);
            int c=(int)(Math.random()*255);

            fc=new Color(a,b,c);

            repaint();
            return;
        }

        if(e.getKeyCode()==KeyEvent.VK_F4)
        {
            if(++size>72)
            size=72;

            repaint();
            return;
        }

        if(e.getKeyCode()==KeyEvent.VK_F5)
        {
            if(--size<6)
            size=6;

            repaint();
            return;
        }

        if(e.getKeyCode()==KeyEvent.VK_F6)
        {
            str="";
            fc=new Color(0,0,0);

            bc=new Color(255,255,255);

            size=10;

            repaint();
            return;
        }

        if(e.getKeyCode()==KeyEvent.VK_BACK_SPACE)
        {
            if(!str.isEmpty())
            {
                str=str.substring(0, str.length()-1);
                repaint();
            }
            return;
        }
    }

    public void paint(Graphics g)
    {
        f=new Font("Arial",0,size);

        setBackground(bc);
        
        setForeground(fc);

        g.setFont(f);
        g.drawString(str,50,50);
    }

    public static void main(String[] args)
    {
        new Frm22();
    }
}