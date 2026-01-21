import java.util.Arrays;
import javax.swing.*;
//Array of Objects class type DStudent3
public class DStudent3
{
    int rno;
    String nm;
    double mrk;
    DStudent3()
    {
        rno=0;
        nm=new String();
        mrk=0.0;
    }
    DStudent3(int a, String b, double c)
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
    public static void main(String[] args) 
    {
        DStudent3 [] arr= new DStudent3[5];
        int i=0;
        while(i<arr.length)
        {
            arr[i]=new DStudent3();
            arr[i].setData(i+1);
            i++;
        }
        for(i=0;i<arr.length;i++)
        arr[i].display();
        JOptionPane.showMessageDialog(null, Arrays.toString(arr));

    }
}