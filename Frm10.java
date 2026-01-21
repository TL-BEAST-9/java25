import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import mypkg.ExStudent;

class Frm10 extends Frame implements ActionListener, FocusListener
{
	Panel p, q;
	Button ba, bm, bd;
	Label l1, l2, l3;
	TextField t1, t2, t3;
	int no;
	double mrk;
	String nm;
	ExStudent obj;
	LinkedList<ExStudent>ls;
	Frm10()
	{
		super("Student");
		l1 = new Label("Roll No.:");
		l2 = new Label("Name:");
		l3 = new Label("Marks:");
		t1 = new TextField("10");
		t2 = new TextField("30");
		t3 = new TextField("10");
		t1.addFocusListener(this);
		t3.addFocusListener(this);
		
		p = new Panel();
		p.setLayout(new GridLayout(3, 2, 5 , 5));
		p.add(l1);
		p.add(t1);
		p.add(l2);
		p.add(t2);
		p.add(l3);
		p.add(t3);
		add(p, BorderLayout.CENTER);
		
		ba = new Button("Add");
		bm = new Button("Modify");
		bd = new Button("Delete");
		ba.addActionListener(this);
		bm.addActionListener(this);
		bd.addActionListener(this);
		
		q = new Panel();
		q.setLayout(new GridLayout(1, 3 , 5, 5));
		q.add(ba);
		q.add(bm);
		q.add(bd);
		add(q, BorderLayout.SOUTH);
		
		ls = new LinkedList<ExStudent>();
		obj = new ExStudent();
		
		addWindowListener(new WindowAdapter()
		{
			public void windowClosing(WindowEvent e)
			{
				save();
				System.exit(0);
			}
			public void windowOpened(WindowEvent e)
			{
				open();
			}
		});
		setSize(300, 400);
		setResizable(false);
		setVisible(true);
	}
	boolean search(int a)
	{
		int i = 0, n = ls.size(); 
		while(i < n)
		{
			obj = ls.get(i);
			if(obj.getNo() == a)
				break;
			i++;
		}
		if(i == n)
			obj = null;
		if(i == n)//not found
			return false;
		else
			return true;
	}
	public void focusGained(FocusEvent e)
	{
		TextField t = (TextField)e.getSource();
		if(t == t1)
		{
			ba.setEnabled(false);
			bm.setEnabled(false);
			bd.setEnabled(false);
		}
	}
	public void focusLost(FocusEvent e)
	{
		TextField t = (TextField)e.getSource();
		if(t == t1)
		{
			try
			{
				no = Integer.parseInt(t1.getText());
			}
			catch(Exception e1)
			{
				t1.requestFocus();
				return;
			}
			if(no <= 0)
			{
				t1.requestFocus();
				return;
			}
			if(search(no)== true)
			{
				ba.setEnabled(false);
				bm.setEnabled(true);
				bd.setEnabled(true);
				t2.setText(obj.getName());
				t3.setText(""+obj.getMarks());
			}
			else
			{
				ba.setEnabled(true);
				bm.setEnabled(false);
				bd.setEnabled(false);
			}
		}
		if(t == t2)
		{
			try
			{
				mrk = Double.parseDouble(t3.getText());
			}
			catch(Exception e2)
			{
				t3.requestFocus();
				return;
			}
			if(mrk < 0.0 || mrk > 10.0)
			{
				t3.requestFocus();
				return;
			}
			nm = t2.getText();
		}
	}
	public void actionPerformed(ActionEvent e)
	{
		Button b = (Button)e.getSource();
		if(b == ba)
		{
			obj = new ExStudent(no, nm, mrk);
			ls.add(obj);
		}
		if(b == bm)
			obj.setData(no, nm, mrk);
		if(b == bd)
			ls.remove(obj);
		t1.requestFocus();
	}
	public void open()
	{
		ObjectInputStream ois = null;
		FileInputStream fis = null;
		try
		{
			fis = new FileInputStream("Result.dat");
			ois = new ObjectInputStream(fis);
			ls = (LinkedList<ExStudent>)ois.readObject();
			ois.close();
			fis.close();
		}
		catch(Exception e){}
	}
	public void save()
	{
		ObjectOutputStream oos = null;
		FileOutputStream fos = null;
		try
		{
			fos = new FileOutputStream("Result.dat");
			oos = new ObjectOutputStream(fos);
			oos.writeObject(ls);
			oos.close();
			fos.close();
		}
		catch(Exception e){}
	}
		public static void main(String[] args)
	{
		Frm10 a = new Frm10();
	}
}