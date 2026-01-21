import java.util.*;
import javax.swing.JOptionPane;

public class Integer4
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
     int[] arr = new int[ls.size()];
     for(i=0; i<ls.size(); i++)
     {
         arr[i] = ls.get(i);
     }
     Arrays.sort(arr);
     int max = arr[arr.length - 1];
     int min = arr[0];
     JOptionPane.showMessageDialog(null, "Max: " + max);
     JOptionPane.showMessageDialog(null, "Min: " + min);
     int search = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter a number to search: "));
     int index = Arrays.binarySearch(arr, search);
     if(index >= 0)
     {
         JOptionPane.showMessageDialog(null, "Number found at index: " + index);
     }
     else
     {
         JOptionPane.showMessageDialog(null, "Number not found");
     }
    } 

}
/*
//Alternate code
import java.util.*;
import javax.swing.*;
public class int4a {
    public static void main(String[] args) {
        int val=0;
        LinkedList<Integer> ls=new LinkedList<Integer>();
        while (true) { 
            try
            {
                val=Integer.parseInt(JOptionPane.showInputDialog(null,"Value:"));
            }
            catch(Exception e)
            {
                continue;
            }
            if(val==0)
                break;
            ls.add(val);
        }
        JOptionPane.showMessageDialog(null,"Data\n"+ls);
        int i=0,n=ls.size(),min=0,max=0,sum=0;
        while(i<n)
        {
            val=ls.get(i);
            sum+=val;
            if(i==0)
                min=max=val;
            else
            {
                if(val<min)
                    min=val;
                else
                {
                    if(val>max)
                        max=val;
                }
            }
            i++;
        }
        String s="Data:"+ls+"\nSum:"+sum+"\nmin:"+min+"\nMax:"+max;
        JOptionPane.showMessageDialog(null,s);
    }
}
*/
