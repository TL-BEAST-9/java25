import java.awt.*;
import java.awt.event.*;

class MyDialog extends Dialog implements ActionListener
{
    Button btn;
    MyDialog(Frame f, String t, boolean r)
    {
        super(f,t,r);
        btn=new Button("Back");
        btn.addActionListener(this);
        setLayout(new FlowLayout());
        add(btn);
        setSize(500,500);
        setLocation(300,300);
        setResizable(false);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e)
    {
        setVisible(false);
    }
}

public class Frm11 extends Frame implements ActionListener
{
    MyDialog dlg;
    Button btn;
    Frm11()
    {
        super("Dialog");
        btn = new Button("Dialog");
        btn.addActionListener(this);
        setLayout(null);
        btn.setBounds(50, 100, 100, 20);
        add(btn);
        setSize(500, 500);
        setResizable(false);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e)
    {
        dlg = new MyDialog((Frame)null, "Dialog", true);
    }
    public static void main(String[] args) {
        Frm11 a= new Frm11();
    }
}    