
import java.rmi.Naming;

import mypkg.Util;



public class RMIClient2
{
    public static void main(String[] args) throws Exception
    {
        String url = "rmi://localhost/abc";
        inter2 ref = (inter2) Naming.lookup(url);
        int no = 0, opt = 0;

        while (true)
        {
            opt = Util.oInput("Choose One", "RMI", new String[]{"Input", "Prime", "Count", "Exit"});
            if (opt == 3)
                break;

            switch (opt)
            {
                case 0:
                    no = Util.iInput("Enter Number");
                    break;

                case 1:
                    if (ref.isPrime(no) == 1)
                        Util.display("Prime");
                    else
                        Util.display("Not Prime");
                    break;

                case 2:
                    Util.display("Digits: " + ref.count(no));
                    break;
            }
        }
    }
}
