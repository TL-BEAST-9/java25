import java.awt.*;
import java.awt.event.*;
import java.util.*;
import mypkg.ExStudent;
import mypkg.StuAdd;
import mypkg.StuDisplay;
import mypkg.StuMod;

public class DialogApp3 extends Frame implements ActionListener
{
    Button ba, bdisp,bm;
    LinkedList<ExStudent>ls;
    StuAdd objAdd;
    StuMod objMod;
    StuDisplay objDisplay;

    DialogApp3()
    {
        super("Student Data");
        ls=new LinkedList<ExStudent>();
        ba=new Button("Add");
        bdisp=new Button("Display");
        bm=new Button("Mod");
        ba.addActionListener(this);
        bdisp.addActionListener(this);
        setLayout(null);
        ba.setBounds(50,50,100,20);
        bm.addActionListener(this);
        bdisp.setBounds(160,50,100,20);
        bm.setBounds(50,90,100,20);
        add(ba);
        add(bdisp);
        add(bm);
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
        if(b==bm)
        objMod=new StuMod((Frame)null, "Mod",ls,true);
    }
    public static void main(String[] args)
    {
        DialogApp3 a=new DialogApp3();
    }

}
