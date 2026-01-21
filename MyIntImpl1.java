import javax.swing.*;

interface DataIO
{
    void setData(int no);
    void display();
}
class DBook1 implements DataIO
{
    int id;
    String nm;
    DBook1()
    {
        id=0;
        nm=new String();
    }
    public void setData(int no)
    {
        id=no;
        nm=JOptionPane.showInputDialog(null,"Book Name");
    }
    public String toString()
    {
        String s="Book Data\nID:"+id+"\nName:"+nm;
        return s;
    }
    public void display()
    {
        JOptionPane.showMessageDialog(null,toString());
    }
}
public class MyIntImpl1
{
    public static void main(String[] args) {
        DBook1 a=new DBook1();
        a.setData(101);
        a.display();
    }
}