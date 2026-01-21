import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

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

class JStudent extends JDialog implements ActionListener
{
    JLabel l1,l2;
    JTextField t1,t2;
    JButton b1,b2;

    JStudent(JFrame frm,String title,Boolean state)
    {
        l1=new JLabel("No");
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
        JButton b=(JButton) e.getSource();
        if(b==b2)
        {
        setVisible(false);
        }
        else
        {
        String str=("Roll No:"+t1.getText()+"\nName:"+t2.getText());
        JOptionPane.showMessageDialog(null,str);
        }
    }
}


public class JFrm10 extends JFrame
{
    JTree tr;
    JLabel l1; 
    JStudent sd;
    JFrm10()
    {
        super("Tree");
        l1=new JLabel("Choice");
        DefaultMutableTreeNode top=new DefaultMutableTreeNode("Options");
        DefaultMutableTreeNode a=new DefaultMutableTreeNode("Student");
        DefaultMutableTreeNode a1=new DefaultMutableTreeNode("A1");
        DefaultMutableTreeNode a2=new DefaultMutableTreeNode("A2");
        DefaultMutableTreeNode a3=new DefaultMutableTreeNode("A3");

        a.add(a1);
        a.add(a2);
        a.add(a3);

        DefaultMutableTreeNode b=new DefaultMutableTreeNode("B");
        DefaultMutableTreeNode b1=new DefaultMutableTreeNode("B1");
        DefaultMutableTreeNode b2=new DefaultMutableTreeNode("B2");

        b.add(b1);
        b.add(b2);
        top.add(a);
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
                    if(t.isLeaf() && t==a1)
                    {
                        sd=new JStudent((JFrame)null,"Student",true);
                        sd.setVisible(true);
                    }
                }
                l1.setText("Path"+e.getPath());
            }
        });
        JScrollPane jsp=new JScrollPane(tr);
        add(jsp,BorderLayout.CENTER);
        add(l1,BorderLayout.SOUTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400,400);
        setVisible(true);
    }
    public static void main(String[] args) {
        JFrm10 a=new JFrm10();
    }
}
