import java.awt.*;
import java.awt.event.*;

public class Mouse5 extends Frame implements MouseListener, MouseMotionListener
{
	int x, y, w, h, flg;
	Mouse5()
	{
		super("Mouse");
		flg = 0;
		addMouseListener(this);
		addMouseMotionListener(this);
		addWindowListener(new WindowAdapter()
		{
			public void windowClosing(WindowEvent e)
			{
				System.exit(0);
			}
		});
		setSize(400, 400);
		setVisible(true);
	}
	public void mousePressed(MouseEvent e)
	{
		
	}
	public void mouseReleased(MouseEvent e)
	{
		
	}
	public void mouseClicked(MouseEvent e)
	{
		if(flg == 0)
		{
			x = e.getX();
			y = e.getY();
			flg = 1;
		}
		else
		{
			w = e.getX()-x;
			h = e.getY()-y;
			flg = 0;
			repaint();
		}
	}
	public void mouseEntered(MouseEvent e)
	{
		
	}
	public void mouseExited(MouseEvent e)
	{
		
	}
	public void mouseMoved(MouseEvent e)
	{
		
	}
	public void mouseDragged(MouseEvent e)
	{
		
	}
	public void paint(Graphics g)
	{
		g.drawRect(x, y, 20, 20);
		g.setColor(new Color((int)(Math.random()*255), (int)(Math.random()*255), (int)(Math.random()*255)));
		g.fillRect(x, y, 20, 20);
	}
	public static void main(String []args)
	{
		Mouse5 a = new Mouse5();
	}
}