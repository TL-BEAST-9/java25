import java.awt.*;
import java.awt.event.*;

public class Mouse4 extends Frame implements MouseListener, MouseMotionListener
{
	int x, y;
	Mouse4()
	{
		super("Mouse");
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
		x = e.getX();
		y = e.getY();
		repaint();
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
		Mouse4 a = new Mouse4();
	}
}