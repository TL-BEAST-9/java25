class Thrd7 extends Thread
{
    int no;
    String nm;
    Thrd7(int a, String b)
    {
        super(b); //Naming Thread
        nm=b;
        no=a;
    }
    void tstart()
    {
        start();
    }
    public void run()
    {
        for(int i=1;i<=no;i++)
        {
            System.out.print(nm+" "+i);
            try
            {
                Thread.sleep(500);
            }
            catch(Exception e){}
        }
    }
}

public class Thread7
{
    public static void main(String[] args) {
        System.out.println("Main Start");
        Thrd7 a=new Thrd7(10,"A"); 
        Thrd7 b=new Thrd7(15,"B"); 
        a.start(); 
        b.start();
        try
        {
            a.join();
            b.join();
        }
        catch(Exception e){}
        System.out.println("Main Ends");
    }
}