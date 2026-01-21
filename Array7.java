import java.util.Arrays;
import javax.swing.*;

public class Array7
{
    
    public static void main(String[] args) {
        {
            String[] a = new String[5];
            int i = 0;
            while(i < a.length)
            {
                a[i] = JOptionPane.showInputDialog(null, "A[" + i + "]:");
                if(a[i].equals("stop"))
                {
                    break;
                }
                i++;
            }
            System.out.println("Data:" + Arrays.toString(a));
            Arrays.sort(a);
            System.out.println("Data:" + Arrays.toString(a));
            String sv = JOptionPane.showInputDialog(null, "Enter Search Value:");
            int res = Arrays.binarySearch(a, sv);
            if(res < 0)
            JOptionPane.showMessageDialog(null, "Not Found");
            else
            JOptionPane.showMessageDialog(null, "Found");
            String[] b = Arrays.copyOf(a, a.length);
            JOptionPane.showMessageDialog(null, "Data:" + Arrays.toString(b));
            String[] c = new String[10];
            Arrays.fill(c, "default");
            JOptionPane.showMessageDialog(null, "Data:" + Arrays.toString(c));
        }
    }
}