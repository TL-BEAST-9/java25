package mypkg;
 import java.io.*;


public class Student implements Serializable
{
    int rno;
    String nm;
    public Student()
    {
        rno=0;
        nm= new String();
    }
    public void setData(int a)
    {
        rno=a;
        nm=Util.sInput("Name");
    }
    public String toString()
    {
        String s="Roll No:"+rno+"\nName:"+nm;
        return s;
    }
    public void display()
    {
        Util.display(toString());
    }
    public int getNo()
    {
        return rno;
    }
    public String getName()
    {
        return nm;
    }
    public Student(int a, String b)
    {
        rno=a;
        nm=b;
    }
    public void setData(int a, String b)
    {
        rno=a;
        nm=b;
    }
    
}