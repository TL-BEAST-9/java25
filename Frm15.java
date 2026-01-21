import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


public class Frm15 extends Frame implements ActionListener,ItemListener
{
    Label l1;
    Checkbox c1,c2,c3,c4,c5,c6;
    Button b1,b2;

    Frm15()
    {
        super("Checkbox");

        l1=new Label("Area");
        
        c1=new Checkbox("North");
        c2=new Checkbox("South");
        c3=new Checkbox("East");
        c4=new Checkbox("West");
        c5=new Checkbox("Central");
        c6=new Checkbox("Clear");

        c6.addItemListener(this);

        b1=new Button("Ok");
        b2=new Button("Exit");

        b1.addActionListener(this);
        b2.addActionListener(this);

        setLayout(new FlowLayout());

        add(l1);
        add(c1);
        add(c2);
        add(c3);
        add(c4);
        add(c5);
        add(c6);
        add(b1);
        add(b2);

        setSize(300,300);

        setVisible(true);
    }    

        public void itemStateChanged(ItemEvent e)
        {
            c1.setState(false);
            c2.setState(false);
            c3.setState(false);
            c4.setState(false);
            c5.setState(false);
        }

        public void actionPerformed(ActionEvent e)
        {
            Button b=(Button)e.getSource();
            if(b==b2)
            System.exit(0);

            String s="Area\n";

            if(c1.getState())
            s += c1.getLabel() + "\n";
            if(c2.getState())
            s += c2.getLabel() + "\n";
            if(c3.getState())
            s += c3.getLabel() + "\n";
            if(c4.getState())
            s += c4.getLabel() + "\n";
            if(c5.getState())
            s += c5.getLabel() + "\n";

            JOptionPane.showMessageDialog(null, s);
        }

    public static void main(String[] args)
    {
        new Frm15();
    }
}