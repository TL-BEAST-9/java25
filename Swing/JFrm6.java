
import javax.swing.ImageIcon;
import javax.swing.JFrame; 
import javax.swing.JLabel;


public class JFrm6 extends JFrame 
{
    JLabel l1;
    JFrm6()
    {
        super("Images on Label");
        l1=new JLabel(new ImageIcon("Img.png"));
        add(l1);
        setSize(400,400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new JFrm6(); 
    }
}