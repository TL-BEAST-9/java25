import java.io.*;
public class KBD3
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
            int no=0;
            String str="";
            System.out.println("Enter Number:");
            try{
                no=Integer.parseInt(br.readLine());
            }
            catch(Exception e){no=0;}
            int sum = 0;
            while(no != 0) {
                sum += no % 10;
                no /=10;
            }
            //int tot=0;
            /*while(no>0)
            {
                tot+=(no%10);
                no /=10
            }*/
            System.out.println("Sum of digits: "+sum);
        }
    }
}