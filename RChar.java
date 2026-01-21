import java.io.*;

class RChar
{
    public static void main(String[] args)
    {
        int val=0;
        FileReader fr=null;
        try
        {
            fr=new FileReader("abc.txt");
        }
        catch(Exception e){}
        System.out.println("Read Characters");
        while(true)
        {
            try
            {
                val=fr.read();
            }
            catch(Exception e1){}
            
                if(val==-1)
                break;
                 System.out.println((char)val);
        }
        try
        {
            fr.close();
        }
        catch(Exception e){}
    }        
}