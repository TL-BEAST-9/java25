
import javax.swing.JOptionPane;


class Emp1
{
    int no;
    String nm;
    Emp1()
    {
        no=0;
        nm=new String();
    }
    public String toString()
    {
        String s= "Employee Data \n No:"+ no + "\n Name:" + nm ;
        return s;
    }
    void display()
    {
         JOptionPane.showMessageDialog(null, toString());
    }
    void setData(int n)
    {
        no=n;
        nm=JOptionPane.showInputDialog(null,"Name");
    }
}
class NewEmp1 extends Emp1
{
    int salary;
    NewEmp1()
    {
        super();
        salary=0;
    }
    public String toString()
    {
        String s= super.toString()+"\n Salary:"+salary;
        return s;
    }
    void display()
    {
         JOptionPane.showMessageDialog(null, toString());
    }
    void setData(int n)
    {
        super.setData(n);
    try
    {
        salary=Integer.parseInt(JOptionPane.showInputDialog(null,"Salary"));
    }
    catch(Exception e){}
}
}
public class SInh1
{
    public static void main(String[] args)
    {
        Emp1 a= new Emp1();
        a.setData(101);
        a.display();
        NewEmp1 b=new NewEmp1();
        b.setData(102);
        b.display();
        a= new NewEmp1();
        a.setData(103);
        a.display();
    }
}