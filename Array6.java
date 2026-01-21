import java.io.*;
import java.util.Arrays;

// This class is named Array6
public class Array6
{
    // The main method is the entry point of the program
    public static void main(String[] args) {
        {
            // An array of integers is created with a size of 5
            int[] a= new int[5];
            // A BufferedReader object is created and initialized to null
            BufferedReader br=null;
            // A try-catch block is used to handle any exceptions that may occur
            try
            {
                // The BufferedReader object is initialized with an InputStreamReader object that reads from the standard input stream
                br=new BufferedReader(new InputStreamReader(System.in));
            }
            catch(Exception e){}
            
            // A variable i is initialized to 0
            int i=0;
            // A while loop is used to iterate over the elements of the array
            while(i<a.length)
            {
                // The value of the current element is read from the user
                System.out.println("A["+i+"]:");
                try
                {
                    a[i]=Integer.parseInt(br.readLine());
                }
                // If an exception occurs while reading the value, the loop continues
                catch(Exception e)
                {
                     continue;
                }
                // The loop counter is incremented
                i++;
            }
            // The elements of the array are printed
            System.out.println("Data:"+Arrays.toString(a));
            // The elements of the array are sorted in ascending order
            Arrays.sort(a);
            // The sorted elements of the array are printed
            System.out.println("Data:"+Arrays.toString(a));
            // The user is prompted to enter a search value
            int sv=0;
            System.out.println("Enter Search Value:");
            try
            {
                 // The search value is read from the user
                 sv=Integer.parseInt(br.readLine());   
            }
            // If an exception occurs while reading the search value, the program exits
            catch(Exception e){return;}
            // The search value is searched in the array
            int res=Arrays.binarySearch(a,sv);
            // If the search value is not found in the array, a message is printed
            if(res<0)
            System.out.println("Not Found");
            // If the search value is found in the array, a message is printed
            else
            System.out.println("Found");
            // A copy of the array is created
            int[]b=Arrays.copyOf(a,a.length);
            // The copy of the array is printed
            System.out.println("Data:"+Arrays.toString(b));
            // An array of integers is created with a size of 10 and all elements are initialized to 100
            int[]c= new int[10];
            Arrays.fill(c,100);
            // The elements of the array are printed
            System.out.println("Data:"+Arrays.toString(c));
        }
    }
}