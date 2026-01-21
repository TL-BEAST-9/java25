package mypkg;

import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class StuDisplay extends Dialog implements ActionListener
{
    LinkedList<ExStudent>ls; 
    int i,n;
    ExStudent obj;
    Label l1,l2,l3;
    TextField t1,t2,t3;
    
    Button bf,bp,bn,bl;
    Panel p,q;
    
    public StuDisplay(Frame f, String t, LinkedList<ExStudent>s, boolean b)
    {
        super(f,t,b);
        ls=s;
        obj=null;
        i=0;
        n=ls.size();

        l1=new Label("Roll No");
        l2=new Label("Name");
        l3=new Label("Marks");
        t1=new TextField(20);
        t2=new TextField(20);
        t3=new TextField(20);
        t1.setEditable(false);
        t2.setEditable(false);
        t3.setEditable(false);
        p=new Panel();
        p.setLayout(new GridLayout(3,2,5,5));
        p.add(l1);
        p.add(t1);
        p.add(l2);
        p.add(t2);
        p.add(l3);
        p.add(t3);
        add(p, BorderLayout.CENTER);
        bf=new Button("<");
        bp=new Button("<<");
        bn=new Button(">>");
        bl=new Button(">");
        bf.addActionListener(this);
        bp.addActionListener(this);
        bn.addActionListener(this);
        bl.addActionListener(this);
        q=new Panel();
        q.add(bf);
        q.add(bp);
        q.add(bn);
        q.add(bl);
        add(q, BorderLayout.SOUTH);
        addWindowListener(new WindowAdapter()
        {
            public void windowClosing(WindowEvent e)
            {
                setVisible(false);
            }
        });
        setSize(400,300);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent e)
    {
        Button b=(Button)e.getSource();
        if(b==bf)
        i=0;
        if(b==bl)
        i=n-1;
        if(b==bp)
        {
            if(--i<0)
            i=0;
        }
        if(b==bn)
        {
            if(++i>=n)
            i=n-1;
        }
        obj=ls.get(i);
        t1.setText(""+obj.getNo());
        t2.setText(obj.getName());
        t3.setText(""+obj.getMarks());
    }
}

