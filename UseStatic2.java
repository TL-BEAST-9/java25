import java.io.*;
import java.util.*;

// This is a class named Static1
 class Static2
{
    // These are static variables
    static BufferedReader br; // This is a static BufferedReader
    static int []x; // This is a static integer variable

    // This is a static block
    static
    {
        try
        {
            br= new BufferedReader(new InputStreamReader(System.in)); // This initializes the BufferedReader with the standard input stream
        }
        catch(Exception e)
        {}
        x=new int[5];
    }

    // This is a static method named input
    static void input()
    {
        int i=0;
        while(i<x.length)
        {
            System.out.println("Data:");
            try
            {
               x[i]=Integer.parseInt(br.readLine());
            }
            catch(Exception e){continue;}
            i++;
        }
    }
    static void display()
    {
        System.out.println("data\n"+Arrays.toString(x));
    }
}
public class UseStatic2
{
    public static void main(String[] args)
    {
        Static2.input();
        Static2.display();
    }
}