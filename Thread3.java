class Thrd3 implements Runnable
{
    int no;

    Thrd3(int n)
    {
        no=n;
    }

    public void run()
    {
        int i=1;

        while(i<=no)
        {
        System.out.println("Welcome 3"+i);
       

        try
        {
            Thread.sleep(1000);
        }
        catch(Exception e){}
         i++;
        }
    }
}

public class Thread3
{
    public static void main(String[] args) {
        System.out.println("Main Start");
        Thrd3 a=new Thrd3(5);
        Thread th=new Thread(a);
        th.start();
        System.out.println("Main Ends");
    }
}