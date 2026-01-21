import java.io.*;

class WChar
{
    public static void main(String[] args)
    {
        int val=0;
        FileWriter fw=null;
        try
        {
            fw=new FileWriter("abc.txt");
        }
        catch(IOException e){}
        System.out.println("Type Characters");
        while(true)
        {
            try
            {
                val=System.in.read();
            }
            catch(IOException e1){}
            if((char)val=='*')
            break;
            try
            {
                fw.write(val);
            }
            catch(IOException e3){}
        }
        try
        {
            fw.close();
        }
        catch(IOException e4){}
    }
}