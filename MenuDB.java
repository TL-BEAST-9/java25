import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.sql.*;
import java.util.*;
import mypkg.Util;
import mypkg.DatabaseConnection;

class Student implements Serializable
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

class ExStudent extends Student implements Serializable
{
     double mrk;
    public ExStudent()
    {
        super();
        mrk = 0.0;
    }
    public void setData(int a)
    {
        super.setData(a);
        mrk = Util.dInput("Enter marks");
    }
    public String toString()
    {
        String s = super.toString() + "\nMarks: " + mrk;
        return s;
    }
    public void display()
    {
        Util.display(toString());
    }
    public double getMarks()
    {
        return mrk;
    }
    public ExStudent(int a, String b, double m)
    {
        super(a, b);
        mrk = m;
    }
    public void setData(int a, String b, double m)
    {
        super.setData(a, b);
        mrk = m;
    }
}

class StuAdd extends Dialog implements ActionListener, FocusListener
{
    int no;
    double mrk;
    String nm;
    Label l1,l2,l3;
    TextField t1,t2,t3;
    Button b1,b2;
    LinkedList<ExStudent>ls;
    ExStudent obj;

    public StuAdd(Frame p, String t, LinkedList<ExStudent>k, boolean State)
    {
        super(p,t,State);
        ls=k;
        obj=null;
        l1=new Label("Roll No");
        l2=new Label("Name");
        l3=new Label("Marks");
        t1=new TextField(10);
        t2=new TextField(20);
        t3=new TextField(30);
        t1.addFocusListener(this);
        b1=new Button("add");
        b2=new Button("Back");
        b1.addActionListener(this);
        b2.addActionListener(this);
        setLayout(new GridLayout(4,2,5,5));
        add(l1);
        add(t1);
        add(l2);
        add(t2);
        add(l3);
        add(t3);
        add(b1);
        add(b2);
        setSize(400,300);
        setVisible(true);
    }
    public boolean serach(int no)
    {
        int i=0, n=ls.size();
        while(i<n)
        {
            obj=ls.get(i);
            if(obj.getNo()==no)
            break;
            i++;
        }
        return(i!=n);
    }
    public void focusGained(FocusEvent e)
    {
        b1.setEnabled(false);
    }
    public void focusLost(FocusEvent e)
    {
        try
        {
            no=Integer.parseInt(t1.getText());
        }
        catch(Exception e1)
        {
            t1.requestFocus();
            return;
        }
        if(serach(no)==true) //Record Exits
        {
            t1.requestFocus();
            return;
        }
        b1.setEnabled(true);
    }
    public void actionPerformed(ActionEvent e)
    {
        Button b=(Button)e.getSource();
        if(b==b2)
        setVisible(false);
        else
        {
            try
            {
                no=Integer.parseInt(t1.getText());
                nm=t2.getText();
                mrk=Double.parseDouble(t3.getText());
                obj=new ExStudent(no,nm,mrk);
                ls.add(obj);
            }
            catch(Exception e1){}
            setVisible(false);
        }
    }
}

class StuMod extends Dialog implements ActionListener, FocusListener
{
    int no;
    double mrk;
    String nm;
    Label l1,l2,l3;
    TextField t1,t2,t3;
    Button b1,b2;
    LinkedList<ExStudent>ls;
    ExStudent obj;

    public StuMod(Frame p, String t, LinkedList<ExStudent>k, boolean State)
    {
        super(p,t,State);
        ls=k;
        obj=null;
        l1=new Label("Roll No");
        l2=new Label("Name");
        l3=new Label("Marks");
        t1=new TextField(10);
        t2=new TextField(20);
        t3=new TextField(30);
        t1.addFocusListener(this);
        b1=new Button("Mod");
        b2=new Button("Back");
        b1.addActionListener(this);
        b2.addActionListener(this);
        setLayout(new GridLayout(4,2,5,5));
        add(l1);
        add(t1);
        add(l2);
        add(t2);
        add(l3);
        add(t3);
        add(b1);
        add(b2);
        setSize(400,300);
        setVisible(true);
    }
    public boolean serach(int no)
    {
        int i=0, n=ls.size();
        while(i<n)
        {
            obj=ls.get(i);
            if(obj.getNo()==no)
            break;
            i++;
        }
        return(i!=n);
    }
    public void focusGained(FocusEvent e)
    {
        b1.setEnabled(false);
    }
    public void focusLost(FocusEvent e)
    {
        try
        {
            no=Integer.parseInt(t1.getText());
        }
        catch(Exception e1)
        {
            t1.requestFocus();
            return;
        }
        if(serach(no)==false) //Record Exits
        {
            t1.requestFocus();
            return;
        }
        t1.setText(""+obj.getNo());
        t2.setText(""+obj.getName());
        t3.setText(""+obj.getMarks());
        b1.setEnabled(true);
    }
    public void actionPerformed(ActionEvent e)
    {
        Button b=(Button)e.getSource();
        if(b==b2)
        setVisible(false);
        else
        {
            try
            {
                no=Integer.parseInt(t1.getText());
                nm=t2.getText();
                mrk=Double.parseDouble(t3.getText());
                obj.setData(no,nm,mrk);
            }
            catch(Exception e1){}
            setVisible(false);
        }
    }
}

class StuDel extends Dialog implements ActionListener,FocusListener
{
	int no;
	double mrk;
	String nm;
	Label l1,l2,l3;
	TextField t1,t2,t3;
	Button b1,b2;
	LinkedList<ExStudent>ls;
	ExStudent obj;
	public StuDel(Frame p,String t,LinkedList<ExStudent>k,boolean state)
	{
		super(p,t,state);
		ls=k;
		obj=null;
		l1=new Label("Roll No:");
		l2=new Label("Name:");
		l3=new Label("Marks:");
		t1=new TextField(10);
		t2=new TextField(30);
		t3=new TextField(10);
		t2.setEditable(false);
		t3.setEditable(false);
		t1.addFocusListener(this);
		b1=new Button("Del");
		b2=new Button("Back");
		b1.addActionListener(this);
		b2.addActionListener(this);
		setLayout(new GridLayout(4,2,5,5));
		add(l1);
		add(t1);
		add(l2);
		add(t2);
		add(l3);
		add(t3);
		add(b1);
		add(b2);
		setSize(400,300);
		setVisible(true);
	}
	public boolean search(int no)
	{
		int i=0,n=ls.size();
		while(i<n)
		{
			obj=ls.get(i);
			if(obj.getNo()==no)
				break;
			i++;
		}
		return(i!=n);
	}
	public void focusGained(FocusEvent e)
	{
		b1.setEnabled(false);
		
	}
	public void focusLost(FocusEvent e)
	{
		try
		{
			no=Integer.parseInt(t1.getText());
		}
		catch(Exception e1)
		{
			t1.requestFocus();
			return;
		}
		if(search(no)==false)//Record Exist
		{
			t1.requestFocus();
			return;
		}
		t1.setText(""+obj.getNo());
		t2.setText(obj.getName());
		t3.setText(""+obj.getMarks());
		b1.setEnabled(true);
	}
	public void actionPerformed(ActionEvent e)
	{
		Button b=(Button)e.getSource();
		if(b==b2)
		{
			setVisible(false);
		}
		else
		{
			try
			{
				ls.remove(obj);			
			}
			catch(Exception e2){}
			setVisible(false);
		}
	}
}

class StuDisplay extends Dialog implements ActionListener
{
    LinkedList<ExStudent>ls; 
    int i,n;
    ExStudent obj;
    Label l1,l2,l3;
    TextField t1,t2,t3;
    
    Button bf,bp,bn,bl;
    Panel p,q;
    
    public StuDisplay(Frame f, String t, LinkedList<ExStudent>s, boolean b)
    {
        super(f,t,b);
        ls=s;
        obj=null;
        i=0;
        n=ls.size();

        l1=new Label("Roll No");
        l2=new Label("Name");
        l3=new Label("Marks");
        t1=new TextField(20);
        t2=new TextField(20);
        t3=new TextField(20);
        t1.setEditable(false);
        t2.setEditable(false);
        t3.setEditable(false);
        p=new Panel();
        p.setLayout(new GridLayout(3,2,5,5));
        p.add(l1);
        p.add(t1);
        p.add(l2);
        p.add(t2);
        p.add(l3);
        p.add(t3);
        add(p, BorderLayout.CENTER);
        bf=new Button("<");
        bp=new Button("<<");
        bn=new Button(">>");
        bl=new Button(">");
        bf.addActionListener(this);
        bp.addActionListener(this);
        bn.addActionListener(this);
        bl.addActionListener(this);
        q=new Panel();
        q.add(bf);
        q.add(bp);
        q.add(bn);
        q.add(bl);
        add(q, BorderLayout.SOUTH);
        addWindowListener(new WindowAdapter()
        {
            public void windowClosing(WindowEvent e)
            {
                setVisible(false);
            }
        });
        setSize(400,300);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent e)
    {
        Button b=(Button)e.getSource();
        if(b==bf)
        i=0;
        if(b==bl)
        i=n-1;
        if(b==bp)
        {
            if(--i<0)
            i=0;
        }
        if(b==bn)
        {
            if(++i>=n)
            i=n-1;
        }
        obj=ls.get(i);
        t1.setText(""+obj.getNo());
        t2.setText(obj.getName());
        t3.setText(""+obj.getMarks());
    }
}


public class MenuDB extends Frame implements ActionListener
{
    MenuBar mb;
    Menu mf,ms,mx,mr;
    MenuItem mf1,mf2;
    MenuItem ms1;
    MenuItem mr1,mr2,mr3;
    MenuItem mx1,mx2;
    LinkedList<ExStudent> ls;

    MenuDB()
    {
        super("Menu with DB");

        ls = new LinkedList<>();

        mf1=new MenuItem("Open");
        mf2=new MenuItem("Close");
        
        mf1.addActionListener(this);
        mf2.addActionListener(this);

        mf=new Menu("File");
        mf.add(mf1);
        mf.add(mf2);

        mr1=new MenuItem("Add");
        mr2=new MenuItem("Mod");
        mr3=new MenuItem("Del");

        mr1.addActionListener(this);
        mr2.addActionListener(this);
        mr3.addActionListener(this);

        mr=new Menu("Record");
        mr.add(mr1);
        mr.add(mr2);
        mr.add(mr3);
    
        mx1=new MenuItem("No");
        mx2=new MenuItem("Yes");

        mx2.addActionListener(this);

        mx=new Menu("Exit");
        mx.add(mx1);
        mx.add(mx2);

        ms1=new MenuItem("Display");

        ms1.addActionListener(this);

        ms=new Menu("Student");
        ms.add(ms1);

        mb=new MenuBar();
        mb.add(mr);
        mb.add(ms);
        mb.add(mf);
        mb.add(mx);

        setMenuBar(mb);

        setSize(400,400);
        setVisible(true);

    }

    void loadFromDB() {
    ls.clear();
    try (Connection con = mypkg.DatabaseConnection.getConnection()) {
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM exstudent");
        while (rs.next()) {
            int r = rs.getInt("rno");
            String name = rs.getString("name");
            double m = rs.getDouble("marks");
            ls.add(new ExStudent(r, name, m));
        }
        rs.close();
    } catch (Exception e) {
        System.out.println("Load Error: " + e);
    }
}

void saveToDB() {
    try (Connection con = mypkg.DatabaseConnection.getConnection()) {
        PreparedStatement ps = con.prepareStatement("DELETE FROM exstudent");
        ps.executeUpdate();  

        ps = con.prepareStatement("INSERT INTO exstudent VALUES (?, ?, ?)");
        for (ExStudent s : ls) {
            ps.setInt(1, s.getNo());
            ps.setString(2, s.getName());
            ps.setDouble(3, s.getMarks());
            ps.executeUpdate();
        }
    } catch (Exception e) {
        System.out.println("Save Error: " + e);
    }
}


    public void actionPerformed(ActionEvent e)
    {
        MenuItem a=(MenuItem)e.getSource();

        if(a == mf1)
        loadFromDB();
        if(a == mf2)
        saveToDB();
        if(a==mr1)
        new StuAdd((Frame)null, "Add",ls,true);
        if(a==mr2)
        new StuMod((Frame)null, "Mod",ls,true);
        if(a==mr3)
        new StuDel((Frame)null, "Delete",ls,true);
        if(a==ms1)
        new StuDisplay((Frame)null, "Display",ls,true);
        if(a==mx2)
        System.exit(0);
        System.out.println(a.getLabel());

    }

    public static void main(String[] args)
    {
        MenuDB a=new MenuDB();
    }
}
