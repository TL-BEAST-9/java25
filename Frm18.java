import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Frm18 extends JFrame implements ActionListener
{
    Label l1;
    List obj;
    Button b1,b2,b3,b4;

    Frm18()
    {
        super("List");

        l1=new Label("City");
        obj=new List(10, true);

        b1=new Button("Add");
        b2=new Button("Remove");
        b3=new Button("Rem All");
        b4=new Button("Exit");

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);

        setLayout(null);

        l1.setBounds(50,50,100,20);
        obj.setBounds(50,70,100,100);

        b1.setBounds(170,80,100,20);
        b2.setBounds(170,110,100,20);   
        b3.setBounds(170,140,100,20);
        b4.setBounds(170,170,100,20);

        add(l1);
        add(obj);
        add(b1);
        add(b2);
        add(b3);
        add(b4);

        setSize(320,240);
        setVisible(true);

    }


    public void actionPerformed(ActionEvent e) 
    {
        Button b=(Button) e.getSource();
        
        if(b==b1)
        {
            String str=JOptionPane.showInputDialog("City Name");
            obj.add(str);
        }
        else if(b==b2)
        {
            int[] indexes=obj.getSelectedIndexes();

            for(int i = indexes.length - 1; i >= 0; i--)
            obj.delItem(indexes[i]);
        }
        else if(b==b3)
        {
            obj.clear();
        }
        else if(b==b4)
        {
            System.exit(0);
        }
    }

    public static void main(String[] args) 
    {
        new Frm18();
    }
}