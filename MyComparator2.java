import java.util.*;
import javax.swing.*;


class Accounts implements Comparable <Accounts>, Comparator <Accounts>
{
    int no;
    String nm;
    int Openbal;
    Accounts()
    {
        no=0;
        nm= new String();
        Openbal=0;
    }
    public String toString()
    {
        String s="\nAccount Data\nNumber:"+no+"\nName:"+nm+"\nOpening Balance:"+Openbal;
        return s;
    }
    void display()
    {
        JOptionPane.showMessageDialog(null, toString());
    }
    void setData()
    {
        try
        {
            no= Integer.parseInt(JOptionPane.showInputDialog(null,"Account Number"));
            nm=JOptionPane.showInputDialog(null,"Name");
            Openbal= Integer.parseInt(JOptionPane.showInputDialog(null,"Opening Balance"));
        }
        catch(Exception e){}
    }
    public int compareTo(Accounts a)
    {
        return no-a.no;
    }
    public int compare(Accounts a, Accounts b)
    {
        return (a.nm).compareTo(b.nm);
    }
    public static Comparator<Accounts>OpenBalance =new Comparator<Accounts> ()
    {
        public int compare(Accounts a,Accounts b)
        {
            return -1*(a.Openbal - b.Openbal);
        }
    };
    
   
}
public class MyComparator2
{
    public static void main(String[] args)
    {
        Accounts[] a= new Accounts[5];
        for(int i=0; i<5; i++)
        {
            a[i]=new Accounts();
            a[i].setData();
        }
        JOptionPane.showMessageDialog(null,Arrays.toString(a));
        Arrays.sort(a); 
        JOptionPane.showMessageDialog(null,Arrays.toString(a));
        Arrays.sort(a, new Accounts()); 
        JOptionPane.showMessageDialog(null,Arrays.toString(a));
         Arrays.sort(a, Accounts.OpenBalance); 
        JOptionPane.showMessageDialog(null,Arrays.toString(a));
    }
}
