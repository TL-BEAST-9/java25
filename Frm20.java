import java.awt.*;
import java.awt.event.*;

class Frm20 extends Frame implements ActionListener
{
    Panel pan;
    Button b1,b2,b3,b4,b5,b6,b7,b8,b9;
    GridBagConstraints c;

    public Frm20()
    {
        super("GridBagLayout");

        pan=new Panel();
        pan.setLayout(new GridBagLayout());

        c=new GridBagConstraints();

        c.fill = GridBagConstraints.BOTH; // Components grow in the both directions
        c.insets = new Insets(5,5,5,5); // 5 px margin on all sides

        b1=new Button("Btn # 1");
        b1.addActionListener(this);

        c.gridx=0;
        c.gridy=0;
        c.gridwidth=4;
        c.gridheight=4;
        c.weightx=c.weighty=0.0;
        pan.add(b1,c);

        b2=new Button("Btn # 2");
        b2.addActionListener(this);
        c.gridx=4;
        c.gridy=0;
        c.gridwidth=c.gridheight=1;
        c.weightx=c.weighty=0.0;
        pan.add(b2,c);

        b3=new Button("Btn # 3");
        b3.addActionListener(this);
        c.gridx=4;
        c.gridy=1;
        c.gridwidth=c.gridheight=1;
        c.weightx=c.weighty=0.0;
        pan.add(b3,c);
       
        b4=new Button("Btn # 4");
        b4.addActionListener(this);
        c.gridx=4;
        c.gridy=2;
        c.gridwidth=1;
        c.gridheight=2;
        c.weightx=c.weighty=0.0;
        pan.add(b4,c);

        b5=new Button("Btn # 5");
        b5.addActionListener(this);
        c.gridx=0;
        c.gridy=4;
        c.gridwidth=1;
        c.gridheight=1;
        c.weightx=c.weighty=0.0;
        pan.add(b5,c);

        b6=new Button("Btn # 6");
        b6.addActionListener(this);
        c.gridx=2;
        c.gridy=4;
        c.gridwidth=1;
        c.gridheight=1;
        c.weightx=c.weighty=0.0;
        pan.add(b6,c);

        b7=new Button("Btn # 7");
        b7.addActionListener(this);
        c.gridx=3;
        c.gridy=4;
        c.gridwidth=2;
        c.gridheight=1;
        c.weightx=c.weighty=0.0;
        pan.add(b7,c);

        b8=new Button("Btn # 8");
        b8.addActionListener(this);
        c.gridx=1;
        c.gridy=5;
        c.gridwidth=1;
        c.gridheight=1;
        c.weightx=c.weighty=0.0; 
        pan.add(b8,c);

        b9=new Button("Btn # 9");
        b9.addActionListener(this);
        c.gridx=3;
        c.gridy=5;
        c.gridwidth=1;
        c.gridheight=1;
        c.weightx=c.weighty=0.0;
        pan.add(b9,c);

        add(pan);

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
       System.out.println(e.getActionCommand());
    }

    public static void main(String[] args) {
        new Frm20();
    }
}