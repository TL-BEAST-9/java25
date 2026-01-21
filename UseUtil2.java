import mypkg.Util;

public class UseUtil2
{
    public static void main(String[] args)
    {
        int no = Util.iInput("Enter No");
        double mrk = Util.dInput("Marks");
        String s = "No: " + no + ", Marks: " + mrk;
        Util.display(s);
    }
}
