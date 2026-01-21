import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import mypkg.ExStudent;
import mypkg.StuAdd;
import mypkg.StuDel;
import mypkg.StuDisplay;
import mypkg.StuMod;

public class DialogApp5 extends Frame implements ActionListener
{
    Button ba,bdisp,bm,bdel;
    LinkedList<ExStudent>ls;
    StuAdd objAdd;
    StuMod objMod;
    StuDisplay objDisplay;
    StuDel objDel;

    DialogApp5()
    {
        super("Student Data");
        ls=new LinkedList<ExStudent>();
        ba=new Button("Add");
        bdisp=new Button("Display");
        bm=new Button("Mod");
        bdel=new Button("Del");
        ba.addActionListener(this);
        bdisp.addActionListener(this);
        bdel.addActionListener(this);
        setLayout(null);
        ba.setBounds(50,50,100,20);
        bm.addActionListener(this);
        bdisp.setBounds(160,50,100,20);
        bm.setBounds(50,90,100,20);
        bdel.setBounds(160,90,100,20);
        add(ba);
        add(bdisp);
        add(bm);
        add(bdel);
        addWindowListener(new WindowAdapter()
        {
            public void windowClosing(WindowEvent e)
            {
                close();
                System.exit(0);
            }
             public void windowOpening(WindowEvent e)
            {
                open();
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
        if(b==bdel)
        objDel=new StuDel((Frame)null, "Delete",ls,true);
    }
     void open()
     {
        ObjectInputStream ois=null;
        try
        {
            ois=new ObjectInputStream(new FileInputStream("stu.tat"));
            ls=(LinkedList<ExStudent>)ois.readObject();
            ois.close();
        }
        catch(Exception e){}
     }
     void close()
     {
        ObjectOutputStream oos=null;
        try
        {
            oos=new ObjectOutputStream(new FileOutputStream("stu.tat"));
            oos.writeObject(ls);
            oos.close();
        }
        catch(Exception e){}
     }
    public static void main(String[] args)
    {
        DialogApp5 a=new DialogApp5();
    }

}
