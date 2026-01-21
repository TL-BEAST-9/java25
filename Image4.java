import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.imageio.*;
import mypkg.MyPanel;

public class Image4 extends Frame implements ActionListener{
    Image []img;
    int index;
    Button bf,bl,bp,bn;
    MyPanel pan;

    Image4()
    {
        super("SlideShow");
        pan=new MyPanel();
        bf=new Button("|<");
        bl=new Button(">|");
        bp=new Button("<<");
        bn=new Button(">>");
        bf.addActionListener(this);
        bn.addActionListener(this);
        bp.addActionListener(this);
        bl.addActionListener(this);

        int i=0;
        img=new Image[10];
        for(i=0;i<10;i++)
        {
            try
            {
                img[i]=ImageIO.read(new File("img"+i+".jpeg"+".png"));

            }
            catch(Exception e){}
        }
      index=0;
      setLayout(null);
      pan.setBounds(50, 50, 300, 300);
      bf.setBounds(50, 370, 70,20);
      bp.setBounds(125, 370, 70, 20);
      bn.setBounds(200,370, 70, 20);
      bl.setBounds(275,370, 70, 20);
      
      add(pan);add(bf);add(bp);add(bn);add(bl);
      pan.setImage(img[index]);
      addWindowListener(new WindowAdapter() {
        public void windowClosing(WindowEvent e)
        {
            System.exit(0);
        }
      });
        setSize(400,400);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent e)
    {
        Button b=(Button)e.getSource();
        if(b==bf)
          index=0;
        if(b==bl)
          index=9;
         if(b==bp)
        {
            if(--index<0)
              index=0;
        }

        if(b==bn)
        {
            if(++index>9)
              index=9;
        }
        pan.setImage(img[index]);
    }

    public static void main(String[] args) {
        Image4 a=new Image4();
    }

}