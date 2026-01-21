public class CPrg13
{
    public static void main(String[] args)
    {
        int no=0, n=args.length, i=1;
        if(n!=1)
        {
            System.out.println("Arguments not provided, provide the arguments");
            return;
        }
        try
        {
            no= Integer.parseInt(args[0]);
        }
        catch(Exception e)
        {
            System.out.println("Invalid");
            return;
        }
        while(i<=10)
        {
            System.out.println(" "+(no*i));
            i++;
        }
    }
}