
import java.io.*;
import mypkg.Util;


class WPData
{
    public static void main(String[] args)
    {
        int no=0;
        String nm=" ";
        double mrk=0.0;
        FileOutputStream fos=null;
        DataOutputStream dos=null;
        try
        {
            fos=new FileOutputStream("stu.dat");
            dos=new DataOutputStream(fos);
        }
        catch(Exception e){}
        while(true)
        {
            no=Util.iInput("Roll Number:");
            if(no==0)
            break;
            nm=Util.sInput("Name:");
            mrk=Util.dInput("Marks:");
            try
            {
                dos.writeInt(no);
                dos.writeUTF(nm);
                dos.writeDouble(mrk);
            }
            catch(Exception e){}
        }
        try
        {
            fos.close();
            dos.close();
        }
        catch(Exception e){}
    }
}