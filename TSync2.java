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
public class TSync2 extends Thread
{
    Shared obj;
    int no;
    TSync2(Shared a, int n)
    {
        obj=a;
        no=n;
        start(); 
    }
    public void run() 
    {
        synchronized(obj)
        {
          obj.table(no);
        }
        
    }
    public static void main(String[] args)
    {
        Shared Obj = new Shared();
        TSync2 a=new TSync2(Obj,3); 
        TSync2 b=new TSync2(Obj,5); 
    }
}

/* using sync statement

consider the following imagin thet want to sync acces to objects of a class that was not designed for
mutlithreaded acces that is the class does not use the sync method furthr this class not created by us but by the third party
and do not have acces to the source code thus we can use sync to the appropriate method within the class the solution to this problem 
is simple simply put calls to the method defined by the class inside the sync ed block as shown in above prg */
