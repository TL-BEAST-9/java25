import java.util.*;
import javax.swing.*;

public class String10 {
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
        int i=0;
        // The line 'int i=0, n=a.size();' is used to get the size of the ArrayList 'a' and store it in the variable 'n'.
        // This is done to dynamically determine the size of the array 'b' that will be created based on the number of elements in 'a'.
        int n = a.size(); // This line is equivalent to the original line, but without the unused variable 'i'.
        String[] b = new String[n]; // Creation of the array 'b' with size 'n'
        b = a.toArray(b); // Copies the elements of ArrayList 'a' to the array 'b'
        JOptionPane.showMessageDialog(null, Arrays.toString(b));
        Arrays.sort(b);
        JOptionPane.showMessageDialog(null, "Sorted array is: " + Arrays.toString(b));
    }
}