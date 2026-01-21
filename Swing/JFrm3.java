import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
class JFrm3 extends JFrame implements ActionListener
{
    JLabel l1,l2;
    JButton b1,b2;
    JTextField t1;
    JPasswordField t2;
    String id,pw;
    JFrm3()
    {
        super("Login");
        l1=new JLabel("Use ID");
        l2=new JLabel("Password");
        t1=new JTextField(20);
        t2=new JPasswordField(20);  //setEcoChar in awt for TextField
        b1=new JButton("Login");
        b2=new JButton("Exit");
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
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
    
    public void actionPerformed(ActionEvent e)
    {
        JButton b=(JButton)e.getSource();
        if(b==b2)
            System.exit(0);
        else
        {
            id=t1.getText();
            pw=new String(t2.getPassword());
            if(id.equals("operator")&&pw.equals("Abc#1234"))
                JOptionPane.showMessageDialog(null,"Valid");
            else
                JOptionPane.showMessageDialog(null,"Invalid");
        }
    }

    public static void main(String[]args)
    {
        JFrm3 a=new JFrm3();
    }
}