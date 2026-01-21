import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

class JFrm2 extends JFrame implements ActionListener
{
    JLabel l1,l2;
    JTextField t1,t2;
    JButton b1,b2;
    int no;
    String nm;

    JFrm2()
    {
        super("Frame");
        l1=new JLabel("No. :");
        l2=new JLabel("Name :");
        t1=new JTextField(10);
        t2=new JTextField(20);

        b1=new JButton("Ok");
        b2=new JButton("Clear");

        b1.addActionListener(this);
        b2.addActionListener(this);

        setLayout(new GridLayout(3,2,5,5));

        add(l1);
        add(t1);
        add(l2);
        add(t2);
        add(b1);
        add(b2);

        setSize(400,400);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        JButton b=(JButton) e.getSource();
        if(b==b1)
        try
        {
            no=Integer.parseInt(t1.getText());
            nm=t1.getText();
        }
        catch (Exception ex)
        { }
        else if (b == b2) {
    
            t1.setText("");
            t2.setText("");
        }
    }
    public static void main(String[] args) {
        JFrm2 a=new JFrm2();
    }
}