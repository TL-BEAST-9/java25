class Shared{
    int data,flg;
    synchronized void doWork()
    {
        if(flg==0)
        {
            flg=1;
            try
            {
                wait();
            }
            catch(Exception e){}
        }
        try
        {
            Thread.sleep(1000);
        }
        catch(Exception e){}
        data=(int)(Math.random()*100);
        notify();
    }
    synchronized void table()
    {
        if(flg==1)
        notify();
        else
        flg=1;
        try
        {
            wait();
        }
        catch(Exception e){}
        String s="Table:\n";
        for(int i=1;i<=10;i++)
        s=s+" "+(data*i);
        System.out.println(s);
    }
}

class CT1 extends Thread
{
    Shared obj;
    CT1(Shared a)
    {
        super();
        obj=a;
        start();
    }
    public void run()
    {
        obj.doWork();
    }
}
class CT2 extends Thread
{
    Shared obj;
    CT2(Shared a)
    {
        super();
        obj=a;
        start();
    }
    public void run()
    {
        obj.table();
    }
}
public class WaitAndNotify 
{
    public static void main(String[] args) {
        Shared sh=new Shared();
        CT2 b=new CT2(sh);
        CT1 a=new CT1(sh);
       
    }
}

