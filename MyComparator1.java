import java.util.*;
import javax.swing.*;


class XStudent implements Comparable <XStudent>, Comparator <XStudent>
{
    int no;
    String nm;
    String tnm;
    XStudent()
    {
        no=0;
        nm= new String();
        tnm=new String();
    }
    public String toString()
    {
        String s="\nData\nRoll No:"+no+"\nName:"+nm+"\nTrade:"+tnm;
        return s;
    }
    void display()
    {
        JOptionPane.showMessageDialog(null, toString());
    }
    public int compareTo(XStudent t)
    {
        return no-t.no;
    }
    public int compare(XStudent a, XStudent b)
    {
        return (a.nm).compareTo(b.nm);
    }
    void setData()
    {
        try
        {
            no= Integer.parseInt(JOptionPane.showInputDialog(null,"Roll No"));
            nm=JOptionPane.showInputDialog(null,"Name");
            tnm=JOptionPane.showInputDialog(null,"Trade name");
        }
        catch(Exception e){}
    }
    public static Comparator<XStudent>Trade =new Comparator<XStudent> ()
    {
        public int compare(XStudent a,XStudent b)
        {
            return (a.tnm).compareTo(b.tnm);
        }
    };
     public static Comparator<XStudent>TradeNo =new Comparator<XStudent> ()
    {
        public int compare(XStudent a,XStudent b)
        {
            int res= (a.tnm).compareTo(b.tnm);
            if (res==0)
            {
                return (a.no)-(b.no);
            }
            return res;
        }
    };
}
public class MyComparator1
{
    public static void main(String[] args)
    {
        XStudent[] a= new XStudent[5];
        for(int i=0; i<5; i++)
        {
            a[i]=new XStudent();
            a[i].setData();
        }
        JOptionPane.showMessageDialog(null,Arrays.toString(a));
        Arrays.sort(a); 
        JOptionPane.showMessageDialog(null,Arrays.toString(a));
        Arrays.sort(a, new XStudent()); 
        JOptionPane.showMessageDialog(null,Arrays.toString(a));
         Arrays.sort(a, XStudent.Trade); 
        JOptionPane.showMessageDialog(null,Arrays.toString(a));
        Arrays.sort(a, XStudent.TradeNo); 
        JOptionPane.showMessageDialog(null,Arrays.toString(a));
    }
}