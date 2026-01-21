/*class Shared
{
    int no;

    Shared(int n)
    {
        no=n;
    }
    synchronized void table()
    {
        System.out.println("Table \n");
        for (int i = 0; i <= 10; i++) {
            System.out.println(" "+no * i);
        }
    }
}
public class TSync0 extends Thread
{
    Shared obj;
    TSync0(Shared a)
    {
        obj=a;
        start(); 
    }
    public void run() 
    {
        obj.table();
    }
    public static void main(String[] args)
    {
        TSync0 a=new TSync0(new Shared(3)); 
        TSync0 b=new TSync0(new Shared(5)); 
    }
}*/

// Using Synchronised method 
/* key to sync is the conceprt of the monitor. A moniter is  an object that is used as a mutually exclusive log
  only on ethread can own a moniter at a given  time when a thread aquires a log it is said to have entered the moniter.
  All other threades attempting to enter the locked moniter will be suspended until jthe first thread exits the moniter
  these other threads are said to be waiting for the moniter a thread that owns the moniter can reenter the same moniter 
  if it so desired*/

class Shared
{
     void table(int no)
    {
        System.out.println("Table \n");
        for (int i = 0; i <= 10; i++) {
            System.out.println(" "+no * i);
        }
    }
}
public class TSync0 extends Thread
{
    Shared obj;
    int no;
    TSync0(Shared a, int n)
    {
        obj=a;
        no=n;
        start(); 
    }
    public void run() 
    {
        obj.table(no);
    }
    public static void main(String[] args)
    {
        Shared Obj = new Shared();
        TSync0 a=new TSync0(Obj,3); 
        TSync0 b=new TSync0(Obj,5); 
    }
}