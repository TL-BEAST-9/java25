import java.io.*;

// This is a class named Static1
public class Static1
{
    // These are static variables
    static BufferedReader br; // This is a static BufferedReader
    static int no; // This is a static integer variable

    // This is a static block
    static
    {
        try
        {
            br= new BufferedReader(new InputStreamReader(System.in)); // This initializes the BufferedReader with the standard input stream
        }
        catch(Exception e)
        {}
    }

    // This is a static method named input
    static void input()
    {
        System.out.println("Enter No:"); // This prints a message to the console
        try
        {
            no= Integer.parseInt(br.readLine()); // This reads a line from the BufferedReader and parses it as an integer
        }
        catch(Exception e)
        {}
    }

    // This is a static method named display
    static void display()
    {
        System.out.println("No:"+no); // This prints the value of the static integer variable to the console
    }

    // This is the main method
    public static void main(String[] args) 
    {
        
        input(); // This calls the input method
        display(); // This calls the display method
    }
   
}