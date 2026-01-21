import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.tree.DefaultMutableTreeNode;


class JFrm9 extends JFrame
{
    JTree tr;
    JLabel l1; 
    JFrm9()
    {
        super("Tree");
        l1=new JLabel("Choice");
        DefaultMutableTreeNode top=new DefaultMutableTreeNode("Options");
        DefaultMutableTreeNode a=new DefaultMutableTreeNode("A");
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
                l1.setText("Selection is"+e.getPath());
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
        JFrm9 a=new JFrm9();
    }
}
