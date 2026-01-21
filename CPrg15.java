public class CPrg15
{
    public static void main(String[] args)
    {
        int no=0, tot=0,n=args.length, i=0;
        if(n==0)
        {
            System.out.println("Arguments not provided");
            return;
        }
        for (i=0;i<n;i++)
         {
            try{
                no=Integer.parseInt(args[i]);
            }
            catch(Exception e)
            {
                no=0;
            }
            tot+=no;
         }   
            System.out.println("Total:"+tot);
    }
}