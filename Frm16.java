import java.awt.*;
import java.awt.event.*;
import mypkg.Util;

public class Frm16 extends Frame implements ActionListener
{
    Button b1,b2;
    CheckboxGroup cg1,cg2;
    Checkbox c1,c2,c3,c4,c5,c6,c7,c8;
    Label l1,l2;
    
    Frm16()
    {
        super("Radiobutton");

        cg1=new CheckboxGroup();
        c1=new Checkbox("India",cg1,true);
        c2=new Checkbox("Australia",cg1,false);
        c3=new Checkbox("USA",cg1,false);
        c4=new Checkbox("Russia",cg1,false);

        cg2=new CheckboxGroup();
        c5=new Checkbox("Student",cg2,true);
        c6=new Checkbox("Consultant",cg2,false);
        c7=new Checkbox("Businessman",cg2,false);
        c8=new Checkbox("Tourist",cg2,false);

        l1=new Label("Country");
        l2=new Label("Type");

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
        add(l2);
        add(c5);
        add(c6);
        add(c7);
        add(c8);

        add(b1);
        add(b2);

        setSize(300,400);
        setVisible(true);

    }

    public void actionPerformed(ActionEvent e)
    {
        Button b=(Button) e.getSource();

        if(b==b2)
        System.exit(0);
        else
        {
            String s="Country\n";
            s=s+(cg1.getSelectedCheckbox()).getLabel();
            s=s+"\nType\n";
            s=s+(cg2.getSelectedCheckbox()).getLabel();
            Util.display(s);

        }
    }
    public static void main(String[] args) {
        new Frm16();
    }
}