public class CPrg5
{
    // This is the main method where the program execution begins.
    public static void main(String[] args)
    {
        // Generates a random number between 0 and 99 and assigns it to 'no'.
        int no =(int)(Math.random()*100);
        // Initializes a variable 'i' to 1.
        int i=1;
        // Initializes a string 's' with the value "Table\n".
        String s="Table\n";
        // This while loop runs from i=1 to i=10.
        while(i<=10)
        {
            // In each iteration, it appends the product of 'no' and 'i' to the string 's'.
            s=s+" "+(no*i);
            // Increments 'i' by 1.
            i++;
        }
        // Prints the final string 's' to the console.
        System.out.println(s);
    }
}   