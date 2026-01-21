import java.util.*;
import javax.swing.*;

public class String8 {
    public static void main(String[] args) {
        ArrayList<String> a = new ArrayList<>();
        String str = "";
        while (true) {
            str = JOptionPane.showInputDialog(null, "Enter a string (type 'stop' to exit):");
            if (str.equalsIgnoreCase("stop")) {
                break;
            }
            a.add(str);
        }
        JOptionPane.showMessageDialog(null, "You entered: " + a.toString());
        String snm = JOptionPane.showInputDialog(null, "Search String");
        Iterator<String> iterator = a.iterator();
        while(iterator.hasNext())
        {
            str = iterator.next();
            JOptionPane.showMessageDialog(null, str);
        }
        ListIterator<String> c=a.listIterator();
        while(c.hasNext())
        {
            JOptionPane.showMessageDialog(null,c.next());
        }
        while(c.hasPrevious())
        {
            JOptionPane.showMessageDialog(null,c.previous());
        }
    }
}