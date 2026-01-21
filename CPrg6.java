public class CPrg6
{
    public static void main(String[] args)
    {
        int no =(int)(Math.random()*100);
        int i=1;
        System.out.println("Table");
        while(i<=10)
        {
            System.out.print(" "+(no*i));
            i++;
        }
    }
}