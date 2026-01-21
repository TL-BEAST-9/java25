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
        int tot = arr[0], i = 1;
        while(i < size)
        {
            tot += arr[i++];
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
        int i = 0;
        while(i < size)
        {
            try
            {
                arr[i] = Integer.parseInt(JOptionPane.showInputDialog(null, "Data:"));
            }
            catch(Exception e)
            {
                continue;
            }
            i++;
        }
    }
}

public class AbstractDemo
{
    public static void main(String[] args) 
    {
        Comp a = new Comp();
        a.setData();
        a.display();
    }
}