import javax.swing.JOptionPane;
public class DStudent2
{
    int rno;
    String nm;
    double mrk;
    DStudent2()
    {
        rno=0;
        nm=new String();
        mrk=0.0;
    }
    DStudent2(int a, String b, double c)
    {
        rno=a;
        nm=b;
        mrk=c;
    }
    public String toString()
    {
        String s="Roll No:"+rno+"\nName:"+nm+"\nMarks:"+mrk;
        return s;
    }
    void display()
    {
        //JOptionPane.showMessageDialog(null, toString());
        JOptionPane.showMessageDialog(null, "Data\n"+this);
    }
    void setData(int a)
    {
        rno=a;
        try
        {
            nm=JOptionPane.showInputDialog(null, "Name");
            mrk=Double.parseDouble(JOptionPane.showInputDialog(null,"Marks"));
        }
        catch(Exception e){}
    }
    public static void main(String[] args) {
        DStudent2 a=null;
        a=new DStudent2();
        a.setData(101);
        a.display();
        DStudent2 b=a;
        b.display();
        DStudent2 c= new DStudent2();
        c.setData(1);
        String s="Roll No:"+c.rno+"\nName:"+c.nm+"\nMarks:"+c.mrk;
        JOptionPane.showMessageDialog(null,s);

    }
}