import java.io.*;

class RByte
{
    public static void main(String[] args) 
    {
        int val=0;
        FileInputStream fis= null;
        try
        {
            fis=new FileInputStream("abc.that");
        }
        catch(Exception e){}
        while (true) { 
           try
           {
            val= fis.read();
           }
           catch(Exception e){}
           if(val==-1)
           break;
           System.out.println(val);
           }
        
        try
        {
            fis.close();
        }
        catch(Exception e){}
    }
}
/*Homework 
  1) Create a file containing 100 random numbers these numbers must be unique in the range 0 to 999 not necessarily ordered.
  2) Divide the numbers from num.tat file into 2 files odd numbers stored in odd.tat similary for even numbers. 
  3) having avilability of 2 ordered binary files namely odd.tat and even.tat define a procedure to mearge this filr to create a NewData.tat orderd file.*/