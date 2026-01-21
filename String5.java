import java.util.ArrayList;
import javax.swing.JOptionPane;

public class String5 {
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
    }
}