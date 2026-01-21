import java.awt.*;
import java.awt.event.*;


class PanA extends Panel implements ActionListener
{
    Label l1,l2;
    TextField t1,t2;
    Button b1,b2;

    PanA()
    {
        super();

        l1=new Label("Number");
        l2=new Label("Name");

        t1=new TextField(10);
        t2=new TextField(20);

        b1=new Button("Ok");
        b2=new Button("Clear");

        b1.addActionListener(this);
        b2.addActionListener(this);

        setLayout(new GridLayout(3,2,5,5));

        add(l1);
        add(t1);
        add(l2);
        add(t2);
        add(b1);
        add(b2);

        setSize(300,300);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        Button b=(Button) e.getSource();

        if(b==b1)
        {
            System.out.println("Number"+t1.getText()+"\nName"+t2.getText());
        }
        t2.setText(null);
        t1.setText(null);

        t1.requestFocus();
    }
}

class PanB extends Panel implements AdjustmentListener, ActionListener
{
    Label l1,l2;
    TextField t1,t2;
    Scrollbar s1;
    Button b1,b2;

    PanB()
    {
        super();

        l1=new Label("Number");
        l2=new Label("age");

        t1=new TextField(10);
        t2=new TextField(10);

        s1=new Scrollbar(Scrollbar.HORIZONTAL,0,2,0,100);

        s1.addAdjustmentListener(this);

        b1=new Button("Ok");
        b2=new Button("Clear");

        b1.addActionListener(this);
        b2.addActionListener(this);

        t2.setEditable(false);

        setLayout(null);

        l1.setBounds(50,50,100,20);
        t1.setBounds(170,50,80,20);
        l2.setBounds(50,90,100,20);
        t2.setBounds(170,80,90,20);
        s1.setBounds(170,130,100,20);
        b1.setBounds(50,170,80,20);
        b2.setBounds(170,170,80,20);

        add(l1);
        add(t1);
        add(l2);
        add(t2);
        add(s1);
        add(b1);
        add(b2);
        
        setSize(300,300);
        setVisible(true);
    }

    public void adjustmentValueChanged(AdjustmentEvent e)
    {
        t2.setText(String.valueOf(s1.getValue()));
    }                                                                       

    public void actionPerformed(ActionEvent e)
    {
        Button b=(Button) e.getSource();

        if(b==b1)
        {
            System.out.println("Roll No"+t1.getText()+"\nAge"+t2.getText());
        }
        t1.setText(null);
        t2.setText(null);

        s1.setValue(10);
    }
}

class PanC extends Panel implements ActionListener
{
    CheckboxGroup cg1,cg2;
    Checkbox c1,c2,c3,c4;
    Checkbox c5,c6,c7,c8;
    Button b1,b2;

    PanC()
   {
        super();
        cg1=new CheckboxGroup();

        c1=new Checkbox("CSE",cg1,false);
        c2=new Checkbox("IT",cg1,false);
        c3=new Checkbox("ELECTRICAL",cg1,false);
        c4=new Checkbox("MECH",cg1,false);

        cg2=new CheckboxGroup();

        c5=new Checkbox("I",cg2,false);
        c6=new Checkbox("II",cg2,false);
        c7=new Checkbox("III",cg2,false);
        c8=new Checkbox("IV",cg2,false);

        b1=new Button("Ok");
        b2=new Button("Clear");

        b1.addActionListener(this);
        b2.addActionListener(this);

        setLayout(new FlowLayout());
        
        add(new Label("Trade"));
        add(new Label("Year"));

        add(c1);
        add(c2);
        add(c3);
        add(c4);
        add(c5);
        add(c6);
        add(c7);
        add(c8);

        add(b1);
        add(b2);

        setSize(300,300);
        setVisible(true);
   }

   public void actionPerformed(ActionEvent e)
   {
        Button b=(Button)e.getSource();

        if(b==b1)
        {
            Checkbox p=cg1.getSelectedCheckbox();
            Checkbox q=cg2.getSelectedCheckbox();

            String s="Trade:"+p.getLabel()+"\nYear:"+q.getLabel();

            System.out.println(s);
        }
   }
}

public class Frm21 extends Frame implements ActionListener
{
    Panel main;
    PanA obja;
    PanB objb;
    PanC objc;
    CardLayout cl;
    Button ba,bb,bc;

    Frm21()
    {
        super("CardLayout");

        ba=new Button("Student");
        bb=new Button("Age");
        bc=new Button("Trade");

        ba.addActionListener(this);
        bb.addActionListener(this);
        bc.addActionListener(this);

        Panel s=new Panel();

        s.add(ba);
        s.add(bb);
        s.add(bc);

        add(s, BorderLayout.SOUTH);

        obja=new PanA();
        objb=new PanB();
        objc=new PanC();

        cl=new CardLayout(20,20);

        main=new Panel();

        main.setLayout(cl);
        
        main.add(obja,"Stu");
        main.add(objb,"age");
        main.add(objc,"trd");

        add(main,BorderLayout.CENTER);

         addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        });

        setSize(400,400);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        Button b=(Button) e.getSource();

        if(b==ba)
        {
            cl.show(main, "Stu");
        }
        else if(b==bb)
        {
            cl.show(main, "age");
        }
        else if(b==bc)
        {
            cl.show(main, "trd");
        }
    }

    public static void main(String[] args)
    {
        new Frm21();
    }
}