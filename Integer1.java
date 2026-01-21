import java.util.*;
import javax.swing.JOptionPane;

public class Integer1
{
    public static void main(String[] args)
   {
     int  val=0, i=0;
     LinkedList<Integer> ls= new LinkedList<Integer>();
     while(true)
     {
        try
        {
             val=Integer.parseInt(JOptionPane.showInputDialog(null, "Value: "));
        }
        catch(Exception e){continue;}
        if(val==0)
        {
            break;
        }
        ls.add(val);
     } 
     JOptionPane.showMessageDialog(null, "Data: " + ls);
    } 

}
