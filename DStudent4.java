import javax.swing.*;

//Array of Objects class type DStudent4
public class DStudent4
{
    int rno;
    String nm;
    double mrk;
    DStudent4()
    {
        rno=0;
        nm=new String();
        mrk=0.0;
    }
    DStudent4(int a, String b, double c)
    {
        rno=a;
        nm=b;
        mrk=c;
    }
    public String toString()
    {
        String s="\nRoll No:"+rno+"\nName:"+nm+"\nMarks:"+mrk;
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

}