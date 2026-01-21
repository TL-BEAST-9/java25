import java.util.Arrays;
import javax.swing.*;

class DBook1 implements Comparable <DBook1>
{
    int bno;
    String bnm;
    int bprice;
    DBook1()
    {
        bno=bprice=0;
        bnm=new String();
    }
    public String toString()
    {
        String s= "\nBook Data\nId:"+bno+"\nName:"+bnm+"\nPrice:"+bprice;
        return s;
    }
    void display()
    {
        JOptionPane.showMessageDialog(null,toString());
    }
    void setData()
    {
        try
        {
            bno=Integer.parseInt(JOptionPane.showInputDialog(null,"No"));
            bnm=JOptionPane.showInputDialog(null,"Name");
            bprice=Integer.parseInt(JOptionPane.showInputDialog(null,"Price"));
        }
        catch(Exception e){}
    }
    public int compareTo(DBook1 a)
    {
        return bno-a.bno;
    }
}
public class UseComparable
{
    public static void main(String[] args) {
        DBook1[] a= new DBook1[5];
        for(int i=0; i<5 ;i++)
        {
            a[i]=new DBook1();
            a[i].setData();
        }
        JOptionPane.showMessageDialog(null,Arrays.toString(a));
        Arrays.sort(a);
        JOptionPane.showMessageDialog(null,Arrays.toString(a));
    }
}