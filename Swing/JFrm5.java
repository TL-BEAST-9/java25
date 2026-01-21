
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JFrame; 
import javax.swing.JPanel; 

class MyPanel extends JPanel
{
    int x,y;
    MyPanel()
    {
        super(); 
        setBorder(BorderFactory.createLineBorder(Color.RED,5));
        addMouseListener(new MouseAdapter()
        {
            public void mouseClicked(MouseEvent e)
            {
                x=e.getX();
                y=e.getY();
                draw();
            }
        });
    }
    void draw()
    {
        Graphics g=getGraphics();
        g.drawOval(x,y,20,20);
    }
    
}

public class JFrm5 extends JFrame 
{
    MyPanel pan;
    public JFrm5()
    {
        super("Border");
        pan=new MyPanel();
        add(pan); 
        setSize(400,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setVisible(true);
    }

    public static void main(String[] args) {
        new JFrm5(); 
    }
}