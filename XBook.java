import mypkg.Util;

public class XBook
{
    int no;
    String nm;
    double price;
    XBook()
    {
        no=0;
        price=0.0;
        nm= new String();
    }
    public String toString()
    {
        String s= "\nBook Data\n No:"+no+"\nName:"+nm+"\nPrice:"+price;
        return s;
    }
    void display()
    {
        Util.display(toString());
    }
    void setData()
    {
        no=Util.iInput("Book Id");
        nm=Util.sInput("Book Name");
        price=Util.dInput("Book Price");
    }
    public static void main(String[] args)
    {
        XBook book = new XBook();
        book.setData();
        book.display();
    }
}