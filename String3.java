import java.util.*;
import javax.swing.*;
public class String3
{
    public static void main(String[] args) {
        {
            String[] a=new String[5];
            int i=0;
            while(i<a.length)
            {
                a[i]=JOptionPane.showInputDialog(null,"city Name");
                i++;
            }
            JOptionPane.showMessageDialog(null,Arrays.toString(a));
            Arrays.sort(a);
            JOptionPane.showMessageDialog(null,Arrays.toString(a));
            String cnm=JOptionPane.showInputDialog(null," search city Name");
            int result = Arrays.binarySearch(a,cnm);
            if(result < 0)
                JOptionPane.showMessageDialog(null,"Not Found");
            else
                JOptionPane.showMessageDialog(null,"Found");
        }
    }
}