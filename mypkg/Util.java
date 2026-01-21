package mypkg;

import javax.swing.*;

public class Util
{
    public static void display(String str)
    {
        JOptionPane.showMessageDialog(null, str);
    }
    public static int iInput(String str)
    {
        int no=0;
        try
        {
            no = Integer.parseInt(JOptionPane.showInputDialog(null,str));
        }
        catch(Exception e){}
        return no;
    }
    public static double dInput(String str)
    {
        double val = 0.0;
        try
        {
            val= Double.parseDouble(JOptionPane.showInputDialog(null, str));
        }
        catch(Exception e){}
        return val;
    }
    public static int oInput(String title, String msg, String[] choice)
    {
        int res= JOptionPane.showOptionDialog(null, msg, title, JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE, null, choice, 0);
        return res;
    }
    public static String sInput(String msg)
    {
        String str= JOptionPane.showInputDialog(null, msg);
        return str;
    }
}