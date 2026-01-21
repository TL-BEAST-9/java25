import java.util.*;
import javax.swing.*;

abstract class Data
{
    final int size = 5;
    int[] arr;
    Data()
    {
        arr = new int[5];
    }
    void set(int pos, int d)
    {
        arr[pos] = d;
    }
    int get(int pos)
    {
        return arr[pos];
    }
    abstract void display();
    
}
class Comp extends Data
{
    Comp()
    {
        super();
    }
    int total()
    {
        int tot = 0;
        for(int i = 0; i < size; i++)
        {
            tot += arr[i];
        }
        return tot;
    }
    int avg()
    {
        return total() / size;
    }
    void display()
    {
        String s = "Data\n" + Arrays.toString(arr) + "\nTotal:" + total() + "\nAvg:" + avg();
        JOptionPane.showMessageDialog(null, s);
    }
    void setData()
    {
        for(int i = 0; i < size; i++)
        {
            try
            {
                arr[i] = Integer.parseInt(JOptionPane.showInputDialog(null, "Data:"));
            }
            catch(Exception e)
            {
                i--; // Retry the current position if input is not a number
            }
        }
    }
}
class MyStack extends Data
{
    int top;
    MyStack()
    {
        super();
        top=-1;
    }
    void push()
    {
        if(top==size-1)
        {
            JOptionPane.showMessageDialog(null,"Overflow");
        }
        else
        {
            int d=0;
            try
            {
                d=Integer.parseInt(JOptionPane.showInputDialog(null,"Data"));
            }
            catch(NumberFormatException e)
            {
                // Ignore non-numeric input
            }
            set(++top,d);
        }
    }
    void pop()
    {
        if(top==-1)
        {
            JOptionPane.showMessageDialog(null,"Underflow");
        }
        else
        {
            top--;
        }
    }
    void display()
    {
        String s="Stack";
        if(top==-1)
        {
            s=s+" Empty";
        }
        else
        {
            for(int i=top;i>=0;i--)
            {
                s=s+" "+get(i);
            }
        }
        JOptionPane.showMessageDialog(null,s);
    }
    void menu()
    {
        String[] option= new String[]{"Push","Pop","Display","Exit"};
        while(true)
        {
            int opt=JOptionPane.showOptionDialog(null, "Choose One:","Stack",JOptionPane.PLAIN_MESSAGE,JOptionPane.YES_NO_OPTION, null, option, 0);
            if(opt==3)
            {
                break;
            }
            switch(opt)
            {
                case 0:
                    push();
                    break;
                case 1:
                    pop();
                    break;
                case 2:
                    display();        
            }
        }
    }
}

public class AbstractDemo1
{
    public static void main(String[] args) 
    {
        Comp a = new Comp();
        a.setData();
        a.display();
        MyStack b=new MyStack();
        b.menu();
    }
}