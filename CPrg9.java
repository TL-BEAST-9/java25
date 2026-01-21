

public class CPrg9
{
    public static void main(String[] args)
    {
        int n=25,j=1;
        int i=1;
        String s="Pattern\n";
        for(i=1;i<=n;i++)
        {
            for(j=1;j<=n;j++)
            {
                if(i==1||i==n||i+j==n+1)
                     s=s+"*";
                else
                    s=s+=" ";

            }
            s=s+"\n";
        }
    
        
            System.out.println(s);
        
    }
}