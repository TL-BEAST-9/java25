import javax.swing.JOptionPane;
public class DStudent1
{
    int rno;
    String nm;
    double mrk;
    DStudent1()
    {
        rno=0;
        nm=new String();
        mrk=0.0;
    }
    DStudent1(int a, String b, double c)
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
        DStudent1 student = new DStudent1();
        student.setData(1);
        student.display();

    }
}