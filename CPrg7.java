public class CPrg7
{
    public static void main(String[] args)
    {
        int j=1;
        int i=1;
        String s="Table\n";
        for(i=1;i<=10;i++)
        {
            j=2;
            do{
                s=s+" "+(i*j);
                j++;
            }
            while(j<=10);
            s=s+"\n";
        }
    
        
            System.out.println(s);
        
    }
}