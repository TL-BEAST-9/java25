
import java.awt.Color;

import javax.swing.BorderFactory;
import javax.swing.JFrame; 
import javax.swing.JPanel; 

class MyPanel extends JPanel
{
    MyPanel()
    {
        super(); 
        setBorder(BorderFactory.createLineBorder(Color.RED,5));
    }
    
}

public class JFrm4 extends JFrame 
{
    MyPanel pan;
    public JFrm4()
    {
        super("Border");
        pan=new MyPanel();
        add(pan); 
        setSize(400,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setVisible(true);
    }

    public static void main(String[] args) {
        new JFrm4(); 
    }
}