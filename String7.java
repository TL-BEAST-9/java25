import java.util.*;
import javax.swing.*;

public class String7 {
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
        String snm = JOptionPane.showInputDialog(null, "Search String");
        JOptionPane.showMessageDialog(null,a.contains(snm));
        Iterator<String> iterator = a.iterator();
        while(iterator.hasNext())
        {
            str = iterator.next();
            JOptionPane.showMessageDialog(null, str);
        }
    }
}