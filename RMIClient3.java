
import java.rmi.*;
import mypkg.Util;

interface Inter3 extends Remote
{
    public boolean isValid(int id, String pwd) throws Exception;
    public void deposit(int no, int amount) throws Exception;
    public int getBalance(int no) throws Exception;
    public void withdraw(int no, int amount) throws Exception;
    public boolean isValidAccount(int no) throws Exception;
    public int getOpeningBalance(int no) throws Exception;
}

public class RMIClient3
{
    public static void main(String[] args) throws Exception
    {
        String url = "rmi://localhost/abc123";
        Inter3 ref = (Inter3) Naming.lookup(url);
        int id = Util.iInput("User ID");
        String pwd = Util.sInput("Password");
        if (ref.isValid(id, pwd) == false)
        {
            System.out.println("Invalid User");
            return;
        }
        int no = 0, amt = 0, oamt = 0;
        no = Util.iInput("Account No:");
        if (ref.isValidAccount(no) == false)
        {
            System.out.println("Invalid Account");
            return;
        }
        oamt = ref.getOpeningBalance(no);

        String[] option = new String[]
        {
            "Deposit", "Withdraw", "Bal Enq", "Exit"
        };

        while (true) {
            int opt = Util.oInput("Menu", "Choose Option", option);
            if (opt < 0 || opt > 3) {
                System.out.println("Invalid option. Please try again.");
                continue;
            }
            if (opt == 3) {
                break;
            }
            switch (opt) {
                case 0:
                    amt = Util.iInput("deposit amt");
                    if (amt <= 0) {
                        System.out.println("Amount must be positive.");
                        continue;
                    }
                    ref.deposit(no, amt);
                    break;

                case 1:
                    amt = Util.iInput("Withdraw Amount");
                    if (amt <= 0)
                        continue;
                    ref.withdraw(no, amt);
                    break;

                case 2:
                    amt = ref.getBalance(no);
                    amt = amt + oamt;
                    Util.display("balance:" + amt);
                    break;
            }
        }
    }
}