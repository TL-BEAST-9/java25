import java.util.LinkedList;
import javax.swing.JOptionPane;

public class DStudent4Main
{
    LinkedList<DStudent4> ls;
    DStudent4 ref;
    DStudent4Main()
    {
        ls= new LinkedList<DStudent4>();
        ref=null;
    }
    boolean search(int no)
    {
        int i=0, n=ls.size();
        while(i<n)
        {
            ref = ls.get(i);
            if(ref.rno==no)
            break;    
            i++;
        }
        return(i!=n); // Moved return statement inside the method
    }
void add()
  {
    int no=0;
    try
    {
        no= Integer.parseInt(JOptionPane.showInputDialog(null,"Roll No"));
    }
    catch(Exception e)
    {
        return;
    }
    if(search(no)==true)
    {
        JOptionPane.showMessageDialog(null,"Record Exists");
        return;
    }
    ref= new DStudent4();
    ref.setData(no);
    ls.add(ref);
  }
void mod()
{
    int no=0;
    try
    {
        no= Integer.parseInt(JOptionPane.showInputDialog(null,"Roll No"));
    }
    catch(Exception e)
    {
        return;
    }
    if(search(no)==false)
    {
        JOptionPane.showMessageDialog(null,"Record Not Exists");
        return;
    }
    ref.setData(no);
}  
void del()
{
    int no=0;
    try
    {
        no= Integer.parseInt(JOptionPane.showInputDialog(null,"Roll No"));
    }
    catch(Exception e)
    {
        return;
    }
    if(search(no)==false)
    {
        JOptionPane.showMessageDialog(null,"Record Not Exists");
        return;
    }
    ls.remove(ref);
}  
void display()
{
    int i=0, n=ls.size();
    while(i<n)
    {
        ref=ls.get(i);
        ref.display();
        i++;
    }
    return;
}
void menu()
	{
		String[] opt = new String[]{"Add","Modify","Delete","Display","Search","Exit"};
		while(true)
		{
			int choice = JOptionPane.showOptionDialog(null, "Choose One:","Student",JOptionPane.INFORMATION_MESSAGE,JOptionPane.YES_NO_OPTION, null, opt, 0);
			if(choice == 5)
				break;
			switch(choice)
			{
				case 0:
					add();break;
				case 1:
					mod();break;
				case 2:
					del();break;
				case 3:
					display();break;
				case 4:
					int no = 0;
				
				try
				{
					no = Integer.parseInt(JOptionPane.showInputDialog(null, "Roll No.:"));
				}	
				catch(Exception e){}
                if(search(no) == false)
					JOptionPane.showMessageDialog(null, "Not Found");
				else
					JOptionPane.showMessageDialog(null, ref.toString());
			}
			
		}
	}
public static void main(String[] args)
   {
       DStudent4Main a=new DStudent4Main();
       a.menu();
   }


}


