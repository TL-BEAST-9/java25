import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;
import javax.swing.tree.*;
import mypkg.*;
import java.sql.*;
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
    static Connection con;
    static
    {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
           con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/tmp123?characterEncoding=utf8", "root", "shivtej");//Connection
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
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
        DefaultMutableTreeNode b1=new DefaultMutableTreeNode("Display");
        DefaultMutableTreeNode b2=new DefaultMutableTreeNode("B2");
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
                            md=new JTMod((JFrame)null,"Modify",true,con);
                        if(t.isLeaf()&&t==a3)
                            del=new JTDel((JFrame)null,"Delete",true,con);
                        if(t.isLeaf()&&t==b1)
                            disp=new JTDisplay((JFrame)null,"Display",true,con);
                        if(t.isLeaf()&&t==c1)
                            sa=new JSAdd((JFrame)null,"Add Student",true,con);
                        if(t.isLeaf()&&t==c2)
                            sm=new JSMod((JFrame)null,"Mod Student",true,con);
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
    public static void main(String[]args)
    {
        MyApplication a=new MyApplication();
    }
}