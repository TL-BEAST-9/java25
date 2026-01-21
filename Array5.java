import java.io.*;
import java.util.Arrays;
public class Array5
{
    public static void main(String[] args) {
        {
            int[] a= new int[5];
            BufferedReader br=null;
            try
            {
                br=new BufferedReader(new InputStreamReader(System.in));
            }
            catch(Exception e){}
            
            int i=0;
            while(i<a.length)
            {
                System.out.println("A["+i+"]:");
                try
                {
                    a[i]=Integer.parseInt(br.readLine());
                }
                catch(Exception e)
                {
                     continue;
                }
                i++;
            }
            System.out.println("Data:"+Arrays.toString(a));
            Arrays.sort(a);
            System.out.println("Data:"+Arrays.toString(a));
            int sv=0;
            System.out.println("Enter Search Value:");
            try
            {
                 sv=Integer.parseInt(br.readLine());   
            }
            catch(Exception e){return;}
            int res=Arrays.binarySearch(a,sv);
            if(res<0)
            System.out.println("Not Found");
            else
            System.out.println("Found");
            int[]b=Arrays.copyOf(a,a.length);
            System.out.println("Data:"+Arrays.toString(b));
        }
    }
}