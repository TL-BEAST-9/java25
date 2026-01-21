public class CPrg16
{
    public static void main(String[] args)
    {
        int no=0, pc=0,nc=0,oc=0,i=0,n=args.length,zc=0;
        if(n==0)
        {
            System.out.println("Arguments are not provided");
            return;
        }
        for (i=0;i<n;i++)
        {
            try
            {
                no=Integer.parseInt(args[i]);
                if(no==0)
                zc++;
                else
                {
                    if(no>0)
                    pc++;
                    else
                    nc++;
                }
            }
            catch(Exception e)
            {
                oc++;
            }
        }
        System.out.println("Positive Count: " + pc);
        System.out.println("Negative Count: " + nc);
        System.out.println("Zero Count: " + zc);
        System.out.println("Other Count: " + oc);
    }
}
