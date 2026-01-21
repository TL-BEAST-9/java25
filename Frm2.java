import java.awt.*;

class Frm2 extends Frame
{
    Frm2(String title)
    {
        super(title);
        setBackground(new Color((int)(Math.random()*252),(int)(Math.random()*251),(int)(Math.random()*255)));
        setSize(400,400);
        setVisible(true);
    }
    public static void main(String[] args)
    {
        Frm2 a=new Frm2("Window");
    }
}