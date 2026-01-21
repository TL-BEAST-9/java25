import java.util.*;
import javax.swing.*;

public class Matrix4
{
	public static void main(String []args)
	{
		int [][]x = new int [3][3];
		int [][]y = new int [3][3]; // Declare a second matrix for addition
		int [][]sum = new int [3][3]; // Declare a matrix to store the sum
		int [][]difference = new int [3][3]; // Declare a matrix to store the difference
		int [][]product = new int [3][3]; // Declare a matrix to store the product
		int i=0, j=0;
		String s = "Result of Operation\n"; // Initialize a string to display the result of the operation

		// Input and operation logic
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
					// Subtract corresponding elements of x and y and store in difference matrix
					difference[i][j] = x[i][j] - y[i][j]; 
					// Multiply corresponding elements of x and y and store in product matrix
					product[i][j] = x[i][j] * y[i][j]; 
				}
				catch(Exception e) // Handle any exceptions that occur during input
				{continue;} // Skip to the next iteration if an exception occurs
			}
		}

		// Display the result of operation in a message dialog
		for(i=0; i<3; i++) // Loop through each row of the result matrix
			s = s+Arrays.toString(sum[i])+"\n"; // Convert row to string and append to s
			s = s+Arrays.toString(difference[i])+"\n"; // Convert row to string and append to s
			s = s+Arrays.toString(product[i])+"\n"; // Convert row to string and append to s
		JOptionPane.showMessageDialog(null, s);
	}
}