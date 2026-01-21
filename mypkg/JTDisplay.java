package mypkg;
import java.awt.BorderLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public  class JTDisplay extends JDialog implements ActionListener{
    JLabel l1,l2,l3;
    JTextField t1,t2,t3;
    JButton b1,b2,b3,b4;
    String ps1;
    Statement st;
    Connection con;
    ResultSet rs;
    int no;
    String nm;
    boolean state;

    public JTDisplay(Frame frm,String title,boolean state,Connection con) 
    {
        super(frm,title,state);
        this.con=con;
        l1=new JLabel("Trade Id");
        l2=new JLabel("Name");
        l3=new JLabel("State");
        t1=new JTextField(10);
        t2=new JTextField(20);
        t3=new JTextField(10);
        t1.setEditable(false);
        t2.setEditable(false);
        t3.setEditable(false);
        b1=new JButton("|<");
        b2=new JButton("<<");
        b3=new  JButton(">>");
        b4=new  JButton(">|");
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        JPanel p=new JPanel();
        p.setLayout(new GridLayout(3,2,5,5));
        p.add(l1);
        p.add(t1);
        p.add(l2);
        p.add(t2);
        p.add(l3);
        p.add(t3);
        add(p,BorderLayout.CENTER);
        JPanel q=new JPanel();
        q.add(b1);
        q.add(b2);
        q.add(b3);
        q.add(b4);
        add(q, BorderLayout.SOUTH);
        setSize(400,300);
        setResizable(false);
        try {
            ps1="select * from trade";
            st=con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
            rs=st.executeQuery(ps1);
        } catch (Exception e) {}
        addWindowListener(new WindowAdapter()
        {
            public  void windowClosing(WindowEvent e)
            {
                setVisible(false);
            }
        });
        setVisible(true);
    }
    
    public  void actionPerformed(ActionEvent e)
    {
        JButton b=(JButton)e.getSource();
        try {
            if(b==b1)
            {
                if(rs.first()==false)
                    return;
            }
            if(b==b2)
            {
                if(rs.previous()==false)
                    return;
            }
            if(b==b3)
            {
                if(rs.next()==false)
                return;
            }
            if(b==b4)
            {
                if(rs.last()==false)
                return;
            }
            no=rs.getInt(1);
            nm=rs.getString(2);
            state=rs.getBoolean(3);
            t1.setText(""+no);
            t2.setText(nm);
            t3.setText(""+state);
        } catch (Exception e1){}
    }
}
