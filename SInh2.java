import javax.swing.JOptionPane;

class Emp2
{
    int no;
    String nm;
    Emp2()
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
class NewEmp2 extends Emp2
{
    int salary;
    NewEmp2()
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
class Emp3 extends NewEmp2
{
    boolean state;

    Emp3() {
        super();
        state= false;
    }
    public String toString()
    {
        String s=super.toString() +"\nStatus: "+  state;
        return s;
    }
    void display()
    {
        JOptionPane.showMessageDialog(null, toString());
    }
    void setData(int n)
    {
        super.setData(n);
        state=true;
    }
    void delete()
    {
        state=false;
    }
}

public class SInh2
{
    public static void main(String[] args)
    {
        Emp3 a= new Emp3();
        a.setData(101);
        a.display();
        
    }
}