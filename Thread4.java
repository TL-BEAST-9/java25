class Thrd4 implements Runnable
{
    String nm;
    int no;

    Thrd4(String tnm, int n)
    {
        no=n;
        nm=tnm;
    }

    public void run()
    {
        int i=1;

        while(i<=no) // Changed to run indefinitely
        {
            System.out.println(nm+" "+i);
            i++; // Moved inside the loop to increment for each iteration
            try
            {
                Thread.sleep(1000);
            }
            catch(Exception e){}
        }
    }
}

public class Thread4
{
    public static void main(String[] args) {
        System.out.println("Main Star");
        Thrd4 a=new Thrd4("A",5); 
        Thread th=new Thread(a);
        Thrd4 b=new Thrd4("B",6); 
        Thread t1=new Thread(b);
        th.start(); // Added to start thread for "A"
        t1.start();
        System.out.println("Main Ends");
    }
}