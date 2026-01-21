import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.imageio.*;

public class Image1 extends Frame
{
	Image img;
	Image1()
	{
		super("Image");
		try
		{
			img = ImageIO.read(new File("img1.jpeg.png"));		
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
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
		Image1 a = new Image1();
	}
}