import javax.swing.*;

interface DataIO
{
    void setData(int no);
    void display();
}
class DBook2 implements DataIO
{
    int id;
    String nm;
    DBook2()
    {
        id=0;
        nm=new String();
    }
    public void setData(int no)
    {
        try
        {
            id=no;
            nm=JOptionPane.showInputDialog(null,"Name");
        }
        catch(Exception e){}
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
public class MyIntImpl2
{
    public static void main(String[] args) 
    {
        DataIO a= new DBook2();
        a.setData(101);
        a.display();
    }
}