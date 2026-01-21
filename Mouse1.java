import java.awt.*;
import java.awt.event.*;
class Mouse1 extends  Frame implements MouseListener,MouseMotionListener
{
	String str;
	int x,y;
	Mouse1()
	{
		super("Mouse");
		addMouseListener(this);
		addMouseMotionListener(this);
		str="Move";
		addWindowListener(new WindowAdapter()
			{
				public void windowClosing(WindowEvent e)
				{	
					System.exit(0);
				}
			});
		setVisible(true);
		setSize(800, 800);
	}
	public void mousePressed(MouseEvent e)
	{
		str="Pressed";
		x=e.getX();
		y=e.getY();
		repaint();	
	}
	public void mouseReleased(MouseEvent e)
	{
		str="Released";
		x=e.getX();
		y=e.getY();
		repaint();
	}
	public void mouseClicked(MouseEvent e)
	{
		str="Clicked";
		x=e.getX();
		y=e.getY();
		repaint();
	}
	public void mouseEntered(MouseEvent e)
	{
		str="Entered";
		x=100;
		y=100;
		repaint();
	}
	public void mouseExited(MouseEvent e)
	{
		str="Exited";
		x=200;
		y=200;
		repaint();
	}
	public void mouseMoved(MouseEvent e)
	{
		str="Moved";
		x=e.getX();
		y=e.getY();
		repaint();
	}
	public void mouseDragged(MouseEvent e)
	{
		str="Dragged";
		x=e.getX();
		y=e.getY();
		repaint();
	}
	public void paint(Graphics g)
	{
		g.drawString(str,x,y);
	}
	public static void main(String[]args)
	{
		Mouse1 a=new Mouse1();
	}

}