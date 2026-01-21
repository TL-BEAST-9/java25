
import javax.swing.ImageIcon;
import javax.swing.JFrame; 
import javax.swing.JLabel;
import javax.swing.JScrollPane;


public class JFrm7 extends JFrame 
{
    JLabel l1;
    JFrm7()
    {
        super("Images on Label");
        l1=new JLabel(new ImageIcon("Img.png"));
        add(new JScrollPane(l1));
        setSize(400,400);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new JFrm7(); 
    }
}