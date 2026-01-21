package mypkg;
import java.io.*;
import mypkg.Util;
import WCE.IComp;
import WCE.IDataIO;
import java.util.*;
// compile the WCE package first then come to the mypkg then the use the this commands set CLASSPATH=d:\;d:\java25\;

public class Account implements Serializable, IDataIO, IComp
{
    int no;
    String nm;
    int opn;
    LinkedList<Integer>ls;
    boolean state;
    public Account()
    {
        no=0;
        opn=0;
        nm=new String();
        state=true;
        ls=new LinkedList<Integer>();
    }
    public void setData(int a)
    {
        nm=Util.sInput("Enter Name");
        opn=Util.iInput("Enter Opening balance");
        state= true;
    }
    public String toString()
    {
        String s="Account Data\nNo:"+no+"Name:"+nm+"\nOpening Balance:"+opn+"\nTransaction:"+ls+"\nState:"+state;
        return s;
    }
    public void display()
    {
        Util.display(toString());
    }
    public int balance()
    {
        int amt=opn;
        int i=0; int n=ls.size();
        while(i<n)
        {
            amt+=ls.get(i);
            i++;
        }
        return amt;
    }
    public int getNo()
    {
        return no;
    }
    public int getBalance()
    {
        return balance();
    }
    public void depo()
    {
        int amt= Util.iInput("\nEnter Deposite Amount:");
        if(amt<=0)
        {
            Util.display("Invalid Depo.");
            return;
        }
        ls.add(amt);
    }
    public void with()
    {
        int wamt= Util.iInput("Withdraw Amount:");
        if(wamt<=0)
        {
            Util.display("Invalid");
            return;
        }
        int bal= balance();
        if(bal-wamt<=0)
        {
            Util.display("invalid");
            return;
        }
        ls.add(-wamt);
    }
}

