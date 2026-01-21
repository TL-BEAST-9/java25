import java.io.*;
public class Array1
{
    public static void main(String[] args) {
        {
            BufferedReader br=null;
            try
            {
                br=new BufferedReader(new InputStreamReader(System.in));
            }
            catch(Exception e){}
            int[]x=null; //x is a refrence variable, refer to an array
            x=new int[5]; // memory allocation
            int i=0;
            while(i<x.length)
            {
                System.out.println("Data:");
                try
                {
                    x[i]=Integer.parseInt(br.readLine());
                }
                catch(Exception e)
                {
                    x[i]=0;
                }
                i++;
            }
           String s="Data\n";
           for(i=0;i<x.length;i++)
           s=s+" "+x[i];
            System.out.println(s);
        }
    }
}