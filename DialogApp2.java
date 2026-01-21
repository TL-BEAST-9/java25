import mypkg.StuAdd;
import mypkg.StuDisplay;
import mypkg.ExStudent;
import java.util.*;
import java.awt.*;
import java.awt.event.*;

public class DialogApp2 extends Frame implements ActionListener
{
    Button ba, bdisp;
    LinkedList<ExStudent>ls;
    StuAdd objAdd;
    StuDisplay objDisplay;

    DialogApp2()
    {
        super("Student Data");
        ls=new LinkedList<ExStudent>();
        ba=new Button("Add");
        bdisp=new Button("Display");
        ba.addActionListener(this);
        bdisp.addActionListener(this);
        setLayout(null);
        ba.setBounds(50,50,100,20);
        bdisp.setBounds(160,50,100,20);
        add(ba);
        add(bdisp);
        addWindowListener(new WindowAdapter()
        {
            public void windowClosing(WindowEvent e)
            {
                System.exit(0);
            }
        });
        setSize(310,150);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e)
    {
        Button b=(Button)e.getSource();
        if(b==ba)
        objAdd=new StuAdd((Frame)null, "Add",ls,true);
        if(b==bdisp)
        objDisplay=new StuDisplay((Frame)null, "Display",ls,true); 
    }
    public static void main(String[] args)
    {
        DialogApp2 a=new DialogApp2();
    }

}
