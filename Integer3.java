import java.util.*;
import javax.swing.JOptionPane;

public class Integer3
{
    public static void main(String[] args)
   {
     int  val=0, i=0, n=0, tot=0;
     LinkedList<Integer> ls= new LinkedList<Integer>();
     while(true)
     {
        try
        {
             val=Integer.parseInt(JOptionPane.showInputDialog(null, "Value: "));
        }
        catch(Exception e){continue;}
        if(val==0)
        {
            break;
        }
        ls.add(val);
     } 
     JOptionPane.showMessageDialog(null, "Data: " + ls);
     n=ls.size();
     JOptionPane.showMessageDialog(null, "Number of integers in the list: " + "size"+n);
     while(i<n)
     {
        JOptionPane.showMessageDialog(null, "Data "+ ls.get(i));
        i++;
     }
     for(i=0;i<n;i++)
     tot += (ls.get(i)).intValue();
     JOptionPane.showMessageDialog(null, "Total: " + tot);
    } 

}
//Find max, min, conversion of Linked list to array of int, sort & use the binary search.