class Thrd6 extends Thread
{
    int no;
    String nm;
    Thrd6(int a, String b)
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
            System.out.println(nm+" "+i);
            try
            {
                Thread.sleep(500);
            }
            catch(Exception e){}
        }
    }
}

public class Thread6
{
    public static void main(String[] args) {
        System.out.println("Main Start");
        Thrd6 a=new Thrd6(10,"A"); 
        Thrd6 b=new Thrd6(15,"B"); 
        a.start(); 
        b.start();
        while(a.isAlive() || b.isAlive());
        System.out.println("Main Ends");
    }
}