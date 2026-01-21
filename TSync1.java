class Shared
{
    synchronized  void table(int no)
    {
        System.out.println("Table \n");
        for (int i = 0; i <= 10; i++) {
            System.out.println(" "+no * i);
        }
    }
}
public class TSync1 extends Thread
{
    Shared obj;
    int no;
    TSync1(Shared a, int n)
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
        TSync1 a=new TSync1(Obj,3); 
        TSync1 b=new TSync1(Obj,5); 
    }
}

/*Using Sync method

Sync is easy in java, because all objects have theri own implecite moniter associated with them to enter an objects moniter 
just for the method that has been modified with sync. keyword while the thread is inside the sync method all other threads that 
try to call it on the same instants have to wait to exit the moniter and reliquish controll of the object to the next waiting thread, 
The owner of the moniter simply returns on the synchronised methods */