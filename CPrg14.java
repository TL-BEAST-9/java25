public class CPrg14
{
    public static void main(String[] args)
    {
        int no=0, tot=0;
        if(args.length!=1)
        {
            System.out.println("Arguments not provided");
            return;
        }
        try
        {
             no=Integer.parseInt(args[0]);
        }
        catch(Exception e)
        {
            System.out.println("Invalid");
            return;
        }
        while(no>0)
        {
            tot+=(no%10);
            no/=10;
        }
        System.out.println("Digit Sum:"+tot);
    }
}