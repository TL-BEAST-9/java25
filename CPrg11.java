public class CPrg11
{
    public static void main(String[] args)
    {
        int i=0, n=args.length;
        if(n==0)
        {
            System.out.println("Arguments not provided, provide the arguments");
            return;
        }
        while(i<n)
        {
            System.out.println(args[i]);
            i++;
        }
    }
}