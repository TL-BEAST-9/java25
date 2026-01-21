// We are using this line to specify the package to which this Java class belongs.
package mypkg;

import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class StuMod extends Dialog implements ActionListener, FocusListener
{
    int no;
    double mrk;
    String nm;
    Label l1,l2,l3;
    TextField t1,t2,t3;
    Button b1,b2;
    LinkedList<ExStudent>ls;
    ExStudent obj;

    public StuMod(Frame p, String t, LinkedList<ExStudent>k, boolean State)
    {
        super(p,t,State);
        ls=k;
        obj=null;
        l1=new Label("Roll No");
        l2=new Label("Name");
        l3=new Label("Marks");
        t1=new TextField(10);
        t2=new TextField(20);
        t3=new TextField(30);
        t1.addFocusListener(this);
        b1=new Button("Mod");
        b2=new Button("Back");
        b1.addActionListener(this);
        b2.addActionListener(this);
        setLayout(new GridLayout(4,2,5,5));
        add(l1);
        add(t1);
        add(l2);
        add(t2);
        add(l3);
        add(t3);
        add(b1);
        add(b2);
        setSize(400,300);
        setVisible(true);
    }
    public boolean serach(int no)
    {
        int i=0, n=ls.size();
        while(i<n)
        {
            obj=ls.get(i);
            if(obj.getNo()==no)
            break;
            i++;
        }
        return(i!=n);
    }
    public void focusGained(FocusEvent e)
    {
        b1.setEnabled(false);
    }
    public void focusLost(FocusEvent e)
    {
        try
        {
            no=Integer.parseInt(t1.getText());
        }
        catch(Exception e1)
        {
            t1.requestFocus();
            return;
        }
        if(serach(no)==false) //Record Exits
        {
            t1.requestFocus();
            return;
        }
        t1.setText(""+obj.getNo());
        t2.setText(""+obj.getName());
        t3.setText(""+obj.getMarks());
        b1.setEnabled(true);
    }
    public void actionPerformed(ActionEvent e)
    {
        Button b=(Button)e.getSource();
        if(b==b2)
        setVisible(false);
        else
        {
            try
            {
                no=Integer.parseInt(t1.getText());
                nm=t2.getText();
                mrk=Double.parseDouble(t3.getText());
                obj.setData(no,nm,mrk);
            }
            catch(Exception e1){}
            setVisible(false);
        }
    }
}




