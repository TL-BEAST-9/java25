import mypkg.Util;
class Quick implements Runnable
{
    static  int[]arr;
    int l,r;
    static 
    {
        arr=new int [10];
    }
    Quick()
    {
        l=0;
        r=9;
    }
    public Quick(int a, int b) {
       l=a;
       r=b;
    }
    
    void input()
    {
        int i=0;
        while(i<10)
        {
            arr[i]=Util.iInput("Data");
            i++;
        }
    }

    void display()
    {
        String s="Data\n";
        for (int i = 0; i < 10; i++) 
            s=s+" "+arr[i];
        Util.display(s);
    }

    void pivot()
    {
        if(arr[l]>arr[r])
        {
            int tmp=arr[l];
            arr[l]=arr[r];
            arr[r]=tmp;
        }
    }

    synchronized int partition()
    {
        pivot();
        int i=l,j=r+1,k=arr[l];
        do{
            do ++i;while(arr[i]<k);
            do --j;while(arr[j]>k);
            if(i<j)
            {
                int tmp=arr[i];
                arr[i]=arr[j];
                arr[j]=tmp;
            }
        }while(i<j);
        int tmp=arr[j];
        arr[j]=arr[l];
        arr[l]=tmp;
        return j;
    }

    synchronized void quick()
    {
        int k=0;
        if(l<r)
        {
            k=partition();
            Thread a=new Thread(new Quick(l, k-1));
            a.start();
            try
            {
                a.join();
            }
            catch(Exception e){}
            Thread b=new Thread(new Quick(k+1, r));
            b.start();
            try
            {
                b.join();
            }
            catch(Exception e){}
        }
    }

    public  void run()
    {
        quick();
    }

    public static void main(String[] args) {
         Quick a=new Quick();
         a.input();
         a.display();
         Thread th=new Thread(a);
         th.start();
         try
         {
            th.join();
         }
         catch(Exception e){}
         a.display();
    }

}