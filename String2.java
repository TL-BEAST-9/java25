import java.util.*;
import javax.swing.*;
public class String2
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
        }
    }
}