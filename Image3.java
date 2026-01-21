import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.imageio.*;
import mypkg.MyPanel;

public class Image3 extends Frame
{
	Image img;
	MyPanel pan;
	Image3()
	{
		super("Image");
		pan = new MyPanel();
		try
		{
			img = (Image)(ImageIO.read(new File("img1.jpeg.png")));
			
		}
		catch(Exception e){}
		pan.setImage(img);
		add(pan);
		setSize(400, 400);
		addWindowListener(new WindowAdapter()
		{
			public void windowClosing(WindowEvent e)
			{
				System.exit(0);
			}
		});
		setVisible(true);
	}
	public void paint(Graphics g)
	{
		g.drawImage(img, 20, 20, 360, 360, this);
	}
	public static void main(String[] args)
	{
		Image3 a = new Image3();
	}
}