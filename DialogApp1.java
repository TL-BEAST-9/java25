import java.awt.*;
import java.awt.event.*;
import mypkg.Util;

class MyDialog extends Dialog implements ActionListener
{
    Label l1,l2,l3;
    TextField t1, t2, t3;
    Button b1,b2;
    MyDialog(Frame f, String t, boolean bmode)
    {
        super(f,t,bmode);
        l1=new Label("Roll No");
        l2=new Label("Name");
        l3=new Label("Marks");
        t1=new TextField(10);
        t2=new TextField(30);
        t3=new TextField(10);
        b1=new Button("Ok");
        b2=new Button("Book");
        b1.addActionListener(this);
        b2.addActionListener(this);
        setLayout (new GridLayout(4,2,5,5));
        add(l1);
        add(t1);
        add(l2);
        add(t2);
        add(l3);
        add(t3);
        add(b1);
        add(b2);
        setSize(400, 300);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e)
    {
        Button b=(Button) e.getSource();
        if(b==b2)
        setVisible(false);
        else
        {
            int no=0, mrk=0;
            String nm=" ";
            try
            {
                no=Integer.parseInt(t1.getText());
                nm=t2.getText();
                mrk=Integer.parseInt(t3.getText());
                String s=nm+" has scored "+mrk+" marks in Roll No "+no;
                Util.display(s);
            }
            catch(Exception e1)
            {}
        }
    }
}

public class DialogApp1 extends Frame implements ActionListener
{
    Button b1;
    DialogApp1()
    {
        super("Dialog");
        b1=new Button("Dialog");
        b1.addActionListener(this);
        setLayout(null);
        b1.setBounds(50,100,100,20);
        add(b1);
        addWindowListener(new WindowAdapter()
        {
            public void windowClosing(WindowEvent e)
            {
                System.exit(0);
            }
        });
        setSize(200, 200);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e)
    {
        Button b=(Button)e.getSource();
        if(b==b1)
        {
            new MyDialog((Frame)null,"Dialog",true);
        }
    }
    public static void main(String[] args)
    {
        DialogApp1 k = new DialogApp1();
    }
}
