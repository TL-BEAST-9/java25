import java.awt.*;
import java.awt.event.*;

class Menu1 extends Frame implements ActionListener
{
    MenuBar mb;
    Menu mf,me,mx;
    MenuItem mf1,mf2,mf3;
    MenuItem me1,me2,me3,me4;
    MenuItem mx1,mx2;
    Menu1()
    {
        super("Menu");
        mf1=new MenuItem("New");
        mf2=new MenuItem("Open");
        mf3=new MenuItem("Save");
        
        mf1.addActionListener(this);
        mf2.addActionListener(this);
        mf3.addActionListener(this);

        mf=new Menu("File");
        mf.add(mf1);
        mf.add(mf2);
        mf.add(mf3);

        me1=new MenuItem("Cut");
        me2=new MenuItem("Copy");
        me3=new MenuItem("Paste");
        me4=new MenuItem("Select All");

        me1.addActionListener(this);
        me2.addActionListener(this);
        me3.addActionListener(this);
        me4.addActionListener(this);

        me=new Menu("Edit");
        me.add(me1);
        me.add(me2);
        me.add(me3);
        me.add(me4);

        mx1=new MenuItem("No");
        mx2=new MenuItem("Yes");

        mx2.addActionListener(this);

        mx=new Menu("Exit");
        mx.add(mx1);
        mx.add(mx2);

        mb=new MenuBar();
        mb.add(mf);
        mb.add(me);
        mb.add(mx);

        setMenuBar(mb);

        setSize(400,400);
        setVisible(true);

    }

    public void actionPerformed(ActionEvent e)
    {
        MenuItem a=(MenuItem)e.getSource();

        if(a==mx2)
        System.exit(0);
        System.out.println(a.getLabel());
    }

    public static void main(String[] args)
    {
        Menu1 a=new Menu1();
    }
}