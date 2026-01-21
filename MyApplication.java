import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JTree;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.tree.DefaultMutableTreeNode;

import javax.swing.JOptionPane;
import javax.swing.JPasswordField;

import mypkg.JDisplay;
import mypkg.JSAdd;
import mypkg.JSDel;
import mypkg.JSMod;
import mypkg.JTAdd;
import mypkg.JTDel;
import mypkg.JTDisplay;
import mypkg.JTMod;
class JStudent extends JDialog implements ActionListener
{
    JLabel l1,l2;
    JTextField t1,t2;
    JButton b1,b2;
    JStudent(JFrame frm,String title,Boolean state)
    {
        super(frm,title,state);
        l1=new JLabel("Number");
        l2=new JLabel("Name");
        t1=new JTextField(10);
        t2=new JTextField(20);
        b1=new JButton("Ok");
        b2=new JButton("Back");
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
    }
    public void actionPerformed(ActionEvent e)
    {
        JButton b=(JButton)e.getSource();
        if(b==b2)
            setVisible(false);
        else
        {
            String str="Roll No: "+t1.getText()+"\nName: "+t2.getText();
            JOptionPane.showMessageDialog(null,str);
        }
    }
}
public class MyApplication extends JFrame
{
    JTree tr;
    JLabel l1;
    JStudent sd;
    JTAdd ad;
    JTDel del;
    JTMod md;
    JTDisplay disp;
    JSAdd sa;
    JSMod sm;
    JSDel sdel;
    JDisplay js;
    static Connection con;
    static
    {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
           con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/tmp123?characterEncoding=utf8", "root", "Lotuscse@#wces");//Connection
        }
        catch(Exception e)
        {}
    }
    MyApplication()
    {
        super("Tree");
        l1=new JLabel("Choice");
        DefaultMutableTreeNode top=new DefaultMutableTreeNode("Options");
        DefaultMutableTreeNode a=new DefaultMutableTreeNode("Trade");
        DefaultMutableTreeNode a1=new DefaultMutableTreeNode("Add");
        DefaultMutableTreeNode a2=new DefaultMutableTreeNode("Modify");
        DefaultMutableTreeNode a3=new DefaultMutableTreeNode("Delete");
        a.add(a1);
        a.add(a2);
        a.add(a3);

        DefaultMutableTreeNode c=new DefaultMutableTreeNode("Student");
        DefaultMutableTreeNode c1=new DefaultMutableTreeNode("Add");
        DefaultMutableTreeNode c2=new DefaultMutableTreeNode("Modify");
        DefaultMutableTreeNode c3=new DefaultMutableTreeNode("Delete");
        c.add(c1);
        c.add(c2);
        c.add(c3);
        
        DefaultMutableTreeNode b=new DefaultMutableTreeNode("Trade Display");
        DefaultMutableTreeNode b1=new DefaultMutableTreeNode("Display Trade");
        DefaultMutableTreeNode b2=new DefaultMutableTreeNode("Display Trade Table");
        b.add(b1);
        b.add(b2);
        top.add(a);
        top.add(c);
        top.add(b);
        tr=new JTree(top);
        tr.addTreeSelectionListener(new TreeSelectionListener() 
            {
                public void valueChanged(TreeSelectionEvent e)
                {
                    DefaultMutableTreeNode t=(DefaultMutableTreeNode)tr.getLastSelectedPathComponent();
                    if(t!=null)
                    {
                        Object o=t.getUserObject();
                        if(t.isLeaf()&&t==a1)
                            ad=new JTAdd((JFrame)null,"Add Trade",true,con);
                        if(t.isLeaf()&&t==a2)
                            md=new JTMod((JFrame)null,"Modify Trade",true,con);
                        if(t.isLeaf()&&t==a3)
                            del=new JTDel((JFrame)null,"Delete Trade",true,con);
                        if(t.isLeaf()&&t==b1)
                            disp=new JTDisplay((JFrame)null,"Display Trade",true,con);
                        if(t.isLeaf()&&t==c1)
                            sa=new JSAdd((JFrame)null,"Add Student",true,con);
                        if(t.isLeaf()&&t==c2)
                            sm=new JSMod((JFrame)null,"Mod Student",true,con);
                        if(t.isLeaf()&&t==c3) 
                            sdel=new JSDel((JFrame)null,"Del Student",true,con);  
                        if(t.isLeaf()&&t==b2) 
                            js=new JDisplay((JFrame)null,"Display Student",true,con);       
                    }
                    l1.setText("Path"+e.getPath());
                }
            });
        JScrollPane jsp=new JScrollPane(tr);
        add(jsp,BorderLayout.CENTER);
        add(l1,BorderLayout.SOUTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(300,300);
        setVisible(true);
    }


static class JFrm3 extends JFrame implements ActionListener 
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
            {
                new MyApplication();
            }
            else
            {
                JOptionPane.showMessageDialog(null,"Invalid"); 
            }
        }
    }

}
    public static void main(String[]args)
    {
        new JFrm3();
    }
}    