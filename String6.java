// Importing necessary packages for ArrayList and JOptionPane
import java.util.*;
import javax.swing.*;

// Defining the class String6
public class String6 {
    // Main method where the program execution begins
    public static void main(String[] args) {
        // Creating an ArrayList to store strings
        ArrayList<String> a = new ArrayList<>();
        // Initializing an empty string to store user input
        String str = "";
        // Infinite loop to continuously prompt user for input
        while (true) {
            // Displaying a dialog box to get user input
            str = JOptionPane.showInputDialog(null, "Enter a string (type 'stop' to exit):");
            // Checking if the user wants to exit the loop
            if (str.equalsIgnoreCase("stop")) {
                // Breaking the loop if user enters 'stop'
                break;
            }
            // Adding the user input to the ArrayList
            a.add(str);
        }
        // Displaying a message dialog with all the strings entered by the user
        JOptionPane.showMessageDialog(null, "You entered: " + a.toString());
        // Prompting user to enter a string to search
        String snm = JOptionPane.showInputDialog(null, "Search String");
        // Initializing variables for the loop
        int i = 0, n = a.size();
        // Looping through the ArrayList to display each string
        while(i<n)
        {
            // Getting the string at the current index from the ArrayList
            str=a.get(i);
            // Displaying each string in a message dialog
            JOptionPane.showMessageDialog(null, str);
            // Incrementing the index for the next iteration
            i++;
        }
            
    }
}