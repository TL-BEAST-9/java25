/*import javax.swing.JOptionPane;

public class Matrix2//Ragged Array
{
    public static void main(String[] args) {
        int[][] x = new int[3][];
        int i = 0, j = 0;
        String s = "Matrix\n";
        for(i = 0; i < 3; i++) {
            x[i] = new int[3];
            for(j = 0; j < 3; j++) {
                try {
                    x[i][j] = Integer.parseInt(JOptionPane.showInputDialog(null, "x[" + i + "][" + j + "]"));
                } catch(Exception e) {
                    j--;
                    continue;
                }
            }
        }
        for(int k = 0; k < 3; k++) {
            s = s + java.util.Arrays.toString(x[k]) + "\n";
        }
        JOptionPane.showMessageDialog(null, s);
    }
}*/

import java.util.*;
import javax.swing.*;

public class Matrix2 // Ragged Array
{
	public static void main(String []args)
	{
		int [][]x = new int [3][3];
        x[0]=new int[2];
        x[1]=new int[4];
        x[2]=new int[5];
		int i=0, j=0;
		while(i < 3)
		{
			while(j < x[i].length)
			{
				try
				{
					x[i][j] = Integer.parseInt(JOptionPane.showInputDialog(null, "x["+i+"]["+j+"]")); 
				}
				catch(Exception e)
				{continue;}
				j++;
			}
			i++;
		}
		String s = "Matrix\n";
		for(i=0; i<3; i++)
			s = s+Arrays.toString(x[i])+"\n";
		JOptionPane.showMessageDialog(null, s);
	}
}
