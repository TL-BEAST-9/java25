import java.io.*;
public class KBD4
{
    public static void main(String[] args) {
        {
            InputStreamReader isr=null;
            BufferedReader br=null;
            try
            {
                isr=new InputStreamReader(System.in);
                br=new BufferedReader(isr);
            }
            catch(Exception e){}
            int no=0, tot=0, i=1;
            String str="";
            while(i<=10)
            {
                System.out.println("Enter Number:");
            
                try
                {
                    no=Integer.parseInt(br.readLine());
                }
                catch(Exception e){no=0;}
         
                 tot+= no;
                 i++;
            }
           
            System.out.println("Sum of digits: "+tot);
        }
    }
}