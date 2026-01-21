import java.util.*;
import javax.swing.*;

public class integer5 {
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
        Integer []arr=new Integer[n];
        arr=ls.toArray(arr);
        JOptionPane.showMessageDialog(null,Arrays.toString(arr));
        Arrays.sort(arr);
        JOptionPane.showMessageDialog(null,Arrays.toString(arr));
        try
        {
            val=Integer.parseInt(JOptionPane.showInputDialog(null,"Search Value:"));
        }
        catch(Exception e)
        {return;}
        if(Arrays.binarySearch(arr,val)<0)
        JOptionPane.showMessageDialog(null,"Found");
    }
}