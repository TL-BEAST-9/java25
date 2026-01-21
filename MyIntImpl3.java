import javax.swing.*;
interface SetGet
{
    void set(int pos,int d);
    int get(int pos);
}

interface Size
{
    int size=5;
}
interface IStack
{
    void push();
    void pop();
    void display();
    void menu();
}

interface IQueue
{
    void insert();
    void remove();
    void display();
    void menu();
}

class ArrayData implements Size,SetGet
{
    int[]arr;
    ArrayData()
    {
        arr=new int[size];
    }
    public void set(int pos,int d)
    {
        arr[pos]=d;
    }
    public int get(int pos)
    {
        return arr[pos];
    }
}

class MyStack extends ArrayData implements IStack
{
    int top;
    MyStack()
    {
        super();
        top=-1;
    }
    public void pop()
    {
        if(top!=-1)
            top--;
    }
    public void push()
    {
        if(top==size-1)
            JOptionPane.showMessageDialog(null,"Overflow");
        int d=0;
        try{
            d=Integer.parseInt(JOptionPane.showInputDialog(null,"Data"));
        }
        catch(Exception e){}
        set(++top,d);
    }
    public void display()
    {
        String s="Stack";
        if(top==-1)
            s=s+"Empty";
        else
        {
            for(int i=top;i>=0;i--)
                s=s+" "+get(i);
        }
        JOptionPane.showMessageDialog(null,s);
    }

    public void menu()
    {
        String []choice=new String[]{"push","pop","display","exit"};
        while(true)
        {
            int opt=JOptionPane.showOptionDialog(null,"Choose One","Stack",JOptionPane.PLAIN_MESSAGE,JOptionPane.YES_NO_OPTION,null,choice,0);
            if(opt==3)
                break;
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

class MyQueue extends ArrayData implements IQueue
{
    int front, rear;
    MyQueue()
    {
        super();
        front=rear=-1;
    }
    public void insert()
    {
        if(rear==size-1)
            JOptionPane.showMessageDialog(null,"Overflow");
        int d=0;
        try{
            d=Integer.parseInt(JOptionPane.showInputDialog(null,"Data"));
        }
        catch(Exception e){}
        if(front==-1)
            front++;
        set(++rear,d);
    }
    public void remove()
    {
        if(front==-1)
            JOptionPane.showMessageDialog(null,"Underflow");
        else
        {
            front++;
            if(front>rear)
                front=rear=-1;
        }
    }
    public void display()
    {
        String s="Queue";
        if(front==-1)
            s=s+"Empty";
        else
        {
            for(int i=rear;i>=front;i--)
                s=s+" "+get(i);
        }
        JOptionPane.showMessageDialog(null,s);
    }

    public void menu()
    {
        String []choice=new String[]{"insert","remove","display","exit"};
        while(true)
        {
            int opt=JOptionPane.showOptionDialog(null,"Choose One","Queue",JOptionPane.PLAIN_MESSAGE,JOptionPane.YES_NO_OPTION,null,choice,0);
            if(opt==3)
                break;
            switch(opt) 
            {
                case 0:
                    insert();
                    break;
                case 1:
                    remove();
                    break;
                case 2:
                    display();
            }
        }
    }
}
public class MyIntImpl3
{
    public static void main(String[]args)
    {
        MyStack a=new MyStack();
        a.menu();
        MyQueue b=new MyQueue();
        b.menu();
    }
}