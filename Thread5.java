class Thrd5 implements Runnable
{
    String nm;
    int no;

    Thrd5(String tnm, int n)
    {
        no=n;
        nm=tnm;
    }

    public void run()
    {
        int i=1;

        while(i<=no) 
        {
            System.out.println(nm+" "+i);
            i++; 
            try
            {
                Thread.sleep(1000);
            }
            catch(Exception e){}
        }
    }
}

public class Thread5
{
    public static void main(String[] args) {
        System.out.println("Main Start");
        Thrd5 a=new Thrd5("A",5); 
        Thread th=new Thread(a);
        Thrd5 b=new Thrd5("B",6); 
        Thread t1=new Thread(b);
        th.start(); 
        t1.start();
        try
        {
            th.join();
            t1.join();
        }
        catch(Exception e1){}
        System.out.println("Main Ends");
    }
}