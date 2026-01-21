import java.awt.*;
import java.awt.event.*;

class Frm14 extends Frame implements ActionListener
{
    TextField t1;
    Button[] btn;
    String p,q;
    int v1,v2, res,flg;
    char ch,opr;
    Panel pan;

    Frm14()
    {
        super("Calculator");
        t1=new TextField(10);
        t1.setEditable(false);
        add(t1, BorderLayout.NORTH);
        flg=0;
        p="";
        q="";
        String[]cap = new String[]{"1","2","3","+","4","5","6","-","7","8","9","*","C","0","=","/"};
        int i=0, n=cap.length;
        pan=new Panel();
        pan.setLayout(new GridLayout(4,4,5,5));
        btn = new Button[n]; 

        while(i<n)
        {
            btn[i]=new Button(cap[i]);
            btn[i].addActionListener(this);
            pan.add(btn[i]);
            i++;
        }
        add(pan, BorderLayout.CENTER);
        
        addWindowListener(new WindowAdapter()
        {
            public void windowClosing(WindowEvent e)
            {
                System.exit(0);
            }
        });
        
        setSize(400,300);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        ch=(e.getActionCommand()).charAt(0);

        if(ch=='C')
        {
            p="";
            q="";
            flg=0;
            t1.setText("");
            return;
        }

        if(ch=='=')
        {
            if(flg==1)
            {
                try
                {
                    v2=Integer.parseInt(p);
                }
                 catch(Exception e1){}
                res=comp();
                t1.setText(""+res);
                p=""; q=""; flg=0;
            }
            return;
        }

        if(ch=='+'||ch=='-'||ch=='*'||ch=='/')
        {
            if(flg==0)
            {
                try
                {
                    v1=Integer.parseInt(p);
                }
                catch(Exception e1){}
                opr=ch;
                p="";
                flg=1;
            }
            else
            {
                try
                {
                    v2=Integer.parseInt(p);
                }
                catch(Exception e2){}
                res=comp();
                v1=res;
                opr=ch;
                p="";
            }
            return;
        }
        p=p+ch;
        t1.setText(p);
    }
    
    public int comp()
    {
        int r=0;
        switch(opr)
        {
            case '+': r=v1+v2; break;
            case '-': r=v1-v2; break;
            case '*': r=v1*v2; break;
            case '/': 
                if(v2 != 0) {
                    r=v1/v2;
                } else {
                    t1.setText("Error");
                }
                break;
        }
        return r;
    }
    public static void main(String[] args) {
         Frm14 a=new Frm14();
    }
}
