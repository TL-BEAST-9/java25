import java.io.*;

class CopyText
{
    public static void main(String[] args)
    {
        int val=0;
        FileReader fr=null;
        FileWriter fw=null;
        try
        {
            fr=new FileReader("abc.txt");
            fw=new FileWriter("pqr.txt");
        }
        catch(Exception e){}
        while(true)
        {
            try
           {
            val=fr.read();
           }
           catch(Exception e){}
           if(val==-1)
           break;
           try
           {
            fw.write(val);
           }
           catch(Exception e){}
        }
        try
        {
            fr.close();
            fw.close();
        }
        catch(Exception e){}
    }
}