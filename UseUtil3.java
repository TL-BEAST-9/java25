
import mypkg.Util;


public class UseUtil3
{
    public static void main(String[] args)
    {
         int no = Util.iInput("Enter Roll No");
        String nm = Util.sInput("Enter Name");
        double mrk = Util.dInput("Enter Marks");
        String s = "Roll No: " + no + " \nName: " + nm + " \nMarks: " + mrk;
        Util.display(s);
    }
}
 