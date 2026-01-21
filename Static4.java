import javax.swing.JOptionPane; // Importing the JOptionPane class from the javax.swing package
public class Static4 
{ // Declaring a public class named Static4
    static int[][] x; static int[][]z; // Declaring two static 2D arrays x and z
    static int[][]y; // Declaring a static 2D array y
    static boolean flgx, flgy, flgz; // Declaring three static boolean variables flgx, flgy, and flgz
    static { // Static block
        x = new int[3][3]; // Initializing the 2D array x with dimensions 3x3
         y = new int[3][3]; // Initializing the 2D array y with dimensions 3x3
          z = new int[3][3]; // Initializing the 2D array z with dimensions 3x3
          flgx=flgy=flgz=false; // Initializing the boolean variables flgx, flgy, and flgz to false
    }

    static void input(int[][] a) { // Static method to input values into a 2D array
        for (int i = 0; i < 3; i++) { // Looping through the rows of the array
            for (int j = 0; j < 3; j++) { // Looping through the columns of the array
                try { // Try block to handle exceptions
                    a[i][j] = Integer.parseInt(JOptionPane.showInputDialog(null,"Data:")); // Getting input from the user and storing it in the array
                } catch (Exception e) { // Catch block to handle exceptions
                    continue; // Continue to the next iteration of the loop if an exception occurs
                }
            }
        }
    }


    static void display(int[][] a) { // Static method to display the values of a 2D array
        String s = "Matrix\n"; // Initializing a string with the title "Matrix"
        for (int i = 0; i < 3; i++) { // Looping through the rows of the array
            for (int j = 0; j < 3; j++) { // Looping through the columns of the array
                s += a[i][j] + " "; // Adding the value of the array at the current position to the string
            }
            s += "\n"; // Adding a new line to the string after each row
        }
        JOptionPane.showMessageDialog(null, s); // Displaying the string in a dialog box
    }

    static void add() // Static method to add two 2D arrays
    {
        if(flgx && flgy) // Checking if both arrays have been input
        {
            for(int i = 0; i < 3; i++) // Looping through the rows of the arrays
            {
                for(int j = 0; j < 3; j++) // Looping through the columns of the arrays
                {
                    z[i][j] = x[i][j] + y[i][j]; // Adding the values of the arrays at the current position and storing the result in the result array
                }
            }
            flgz = true; // Setting the flag for the result array to true
            display(z); // Displaying the result array
        }
        else
        {
            JOptionPane.showMessageDialog(null, "Invalid."); // Displaying an error message if the arrays have not been input
        }
    }

    static void sub() // Static method to subtract one 2D array from another
    {
        if(flgx && flgy) // Checking if both arrays have been input
        {
            for(int i = 0; i < 3; i++) // Looping through the rows of the arrays
            {
                for(int j = 0; j < 3; j++) // Looping through the columns of the arrays
                {
                    z[i][j] = x[i][j] - y[i][j]; // Subtracting the values of the arrays at the current position and storing the result in the result array
                }
            }
            flgz = true; // Setting the flag for the result array to true
            display(z); // Displaying the result array
        }
        else
        {
            JOptionPane.showMessageDialog(null, "Invalid."); // Displaying an error message if the arrays have not been input
        }
    }

    static void multiply() // Static method to multiply two 2D arrays
    {
        if(flgx && flgy) // Checking if both arrays have been input
        {
            for(int i = 0; i < 3; i++) // Looping through the rows of the arrays
            {
                for(int j = 0; j < 3; j++) // Looping through the columns of the arrays
                {
                    for(int k = 0; k < 3; k++) // Looping through the columns of the first array
                    {
                        z[i][j] += x[i][k] * y[k][j]; // Multiplying the values of the arrays at the current position and adding the result to the result array
                    }
                }
            }
            flgz = true; // Setting the flag for the result array to true
            display(z); // Displaying the result array
        }
        else
        {
            JOptionPane.showMessageDialog(null, "Invalid."); // Displaying an error message if the arrays have not been input
        }
    }
    static void menu() // Static method to display a menu and handle user input
    {
        int opt; // Declaring a variable to store the user's choice
        while (true) { // Infinite loop
            String[] options = {"Input X:","Input Y:","Add","Subtract","Multiply","Display X","Display Y","Display Z","Exit"};
            opt = JOptionPane.showOptionDialog(
                null, // parentComponent: This parameter specifies the parent component of the dialog box. In this case, it is set to null, indicating that the dialog box is not associated with a specific parent component.
                "Choose one", // message: This parameter specifies the message to be displayed in the dialog box. In this case, it is set to "Choose one", prompting the user to select an option.
                "Matrix", // title: This parameter specifies the title of the dialog box. In this case, it is set to "Matrix", indicating that the dialog box is related to matrix operations.
                JOptionPane.INFORMATION_MESSAGE, // messageType: This parameter specifies the type of message to be displayed. In this case, it is set to JOptionPane.INFORMATION_MESSAGE, indicating that the dialog box is displaying information to the user.
                JOptionPane.YES_NO_OPTION, // optionType: This parameter specifies the type of options to be displayed in the dialog box. In this case, it is set to JOptionPane.YES_NO_OPTION, indicating that the dialog box will display a set of options for the user to choose from.
                null, // icon: This parameter specifies the icon to be displayed in the dialog box. In this case, it is set to null, indicating that no specific icon is to be displayed.
                options, // options: This parameter specifies the options to be displayed in the dialog box. In this case, it is set to the options array, which contains the list of options for the user to choose from.
                null // initialValue: This parameter specifies the initial value to be selected in the dialog box. In this case, it is set to null, indicating that no option is initially selected.
            ); // Displaying a menu and getting the user's choice
            if(opt == 0) // If the user chooses to input the first array
            {
                input(x); // Call the input method for the first array
                display(x); // Display the first array
                flgx = true; // Set the flag for the first array to true
            }
            else if(opt == 1) // If the user chooses to input the second array
            {
                input(y); // Call the input method for the second array
                display(y); // Display the second array
                flgy = true; // Set the flag for the second array to true
            }
            else if(opt == 2) // If the user chooses to add the arrays
            {
                add(); // Call the add method
            }
            else if(opt == 3) // If the user chooses to subtract the arrays
            {
                sub(); // Call the subtract method
            }
            else if(opt == 4) // If the user chooses to multiply the arrays
            {
                multiply(); // Call the multiply method
            }
            else if(opt == 5) // If the user chooses to display the first array
            {
                if(flgx) // If the first array has been input
                {
                    display(x); // Display the first array
                }
                else
                {
                    JOptionPane.showMessageDialog(null, "X not inputed."); // Display an error message if the first array has not been input
                }
            }
            else if(opt == 6) // If the user chooses to display the second array
            {
                if(flgy) // If the second array has been input
                {
                    display(y); // Display the second array
                }
                else
                {
                    JOptionPane.showMessageDialog(null, "Y not inputed."); // Display an error message if the second array has not been input
                }
            }
            else if(opt == 7) // If the user chooses to display the result array
            {
                if(flgz == true) // If the result array has been calculated
                {
                    display(z); // Display the result array
                }
                else
                {
                    JOptionPane.showMessageDialog(null, "Z not calculated."); // Display an error message if the result array has not been calculated
                }
            }
            else if(opt == 8) // If the user chooses to exit the program
            {
                System.exit(0); // Exit the program
            }
        }
    }

    public static void main(String[] args) { // Main method
        menu(); // Call the menu method
    }
}