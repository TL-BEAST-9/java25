import java.util.*;
import javax.swing.*;

public class Matrix3
{
	public static void main(String []args)
	{
		int [][]x = new int [3][3];
		int [][]y = new int [3][3]; // Declare a second matrix for addition
		int [][]sum = new int [3][3]; // Declare a matrix to store the sum
		int i=0, j=0;
		String s = "Sum of Matrices\n"; // Initialize a string to display the sum of matrices

		// Input and addition logic
		for(i=0; i<3; i++) // Loop through each row
		{
			for(j=0; j<3; j++) // Loop through each column
			{
				try
				{
					// Prompt user for input for matrix x and store it
					x[i][j] = Integer.parseInt(JOptionPane.showInputDialog(null, "x["+i+"]["+j+"]")); 
					// Prompt user for input for matrix y and store it
					y[i][j] = Integer.parseInt(JOptionPane.showInputDialog(null, "y["+i+"]["+j+"]")); 
					// Add corresponding elements of x and y and store in sum matrix
					sum[i][j] = x[i][j] + y[i][j]; 
				}
				catch(Exception e) // Handle any exceptions that occur during input
				{continue;} // Skip to the next iteration if an exception occurs
			}
		}

		// Display the sum of matrices in a message dialog
		for(i=0; i<3; i++) // Loop through each row of the sum matrix
			s = s+Arrays.toString(sum[i])+"\n"; // Convert row to string and append to s
		JOptionPane.showMessageDialog(null, s);
	}
}