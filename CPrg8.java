public class CPrg8
{
    public static void main(String[] args)
    {
        int a=-1,b=1,c=0;
        int i=1;
        String s="Series\n";
        for(i=1;i<=10;i++)
        {
            c=a+b;
            s=s+" "+c;
            a=b;
            b=c;
        }
        System.out.println(s);
    }
}