import java.util.*;
import javax.swing.*;

public class String9 {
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
       a.remove(2);
       JOptionPane.showMessageDialog(null,a.toString());
    }
}