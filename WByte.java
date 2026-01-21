import java.io.*;
import mypkg.Util;

class WByte
{
    public static void main(String[] args) 
    {
        int val=0;
        FileOutputStream fos= null;
        try
        {
            fos=new FileOutputStream("abc.that");
        }
        catch(Exception e){}
        while (true) { 
            val= Util.iInput("Enter Number");
            if(val==0)
            break;
            try
            {
                fos.write(val);
            }
            catch(Exception e){}
        }
        try
        {
            fos.close();
        }
        catch(Exception e){}
    }
}