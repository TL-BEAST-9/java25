class TPriority extends Thread
{   //Priority Thread
    int cnt;
    volatile boolean flg; // Made flg volatile to ensure visibility across threads

    TPriority(String nm, int n)
    {
        super(nm); //Naming to the thread

        cnt=0;
        setPriority(n);
    }

    void tstart()
    {
        flg=true;
        start();
    }

    void tstop()
    {
        flg=false;
    }

    public void run()
    {
        while(flg)
        {
            cnt++;
        }
    }
}

public class Thread10 
{
    public static void main(String[] args) {
        TPriority a=new TPriority("A",3);
        TPriority b=new TPriority("B",5);
        TPriority c=new TPriority("C",7);

        a.tstart();
        b.tstart();
        c.tstart();

        try
        {
            Thread.sleep(1000);
            a.tstop();
            b.tstop();
            c.tstop();

            a.join();
            b.join();
            c.join();
        }
        catch(Exception e)
        {
        }
        System.out.println("A: " + a.cnt);
        System.out.println("B: " + b.cnt);
        System.out.println("C: " + c.cnt);
    }
}

