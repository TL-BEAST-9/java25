import java.awt.*;
import java.awt.event.*;
import java.io.*;

class Frm13 extends Frame implements ActionListener
{
    TextArea ta;
    Button bn, bo, bs, bx;
    String str;
    Panel pan;
    FileDialog fd;
    File f;

    Frm13()
    {
        super("Editor");
        ta = new TextArea("", 10, 70, TextArea.SCROLLBARS_BOTH);
        
        add(ta, BorderLayout.CENTER);
        
        bn = new Button("New");
        bo = new Button("Open");
        bs = new Button("Save");
        bx = new Button("Exit");
        
        bn.addActionListener(this);
        bo.addActionListener(this);
        bs.addActionListener(this);
        bx.addActionListener(this);

        pan = new Panel();
        pan.add(bn);
        pan.add(bo);
        pan.add(bs);
        pan.add(bx);

        add(pan, BorderLayout.SOUTH);

        setSize(400, 300);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e)
    {
        Button b = (Button) e.getSource();
        if(b == bn)
        {
            ta.setText("");
            str = "";
        }

        if(b == bo)
        {
            open();
        }

        if(b == bs)
        {
            save();
        }

        if(b == bx)
        {
            System.exit(0);
        }
    }

    void open()
    {
        fd = new FileDialog((Frame) null, "Open", FileDialog.LOAD);
        fd.setVisible(true);

        f = new File(fd.getDirectory() + fd.getFile());

        FileInputStream fis = null;
        int val = 0;
        str = "";
        try
        {
            fis = new FileInputStream(f);
            while (true) 
            { 
                val = fis.read();
                if(val == -1)
                break;
                str = str + (char) val;
            }
            fis.close();
        }
        catch(Exception e){}
        ta.setText(str);
    }

    void save()
    {
        fd = new FileDialog((Frame) null, "Save", FileDialog.SAVE);
        fd.setVisible(true);

        f = new File(fd.getDirectory() + fd.getFile());

        FileOutputStream fos = null;

        str = ta.getText();
        int i = 0, n = str.length();
        char[] b = new char[n];
        b = str.toCharArray();

        try
        {
            fos = new FileOutputStream(f);
            while(i < n)
            {
                fos.write(b[i++]);
            }
            fos.close();
        }
        catch(Exception e){}
    }

    public static void main(String[] args) {
        Frm13 a = new Frm13();
    }
}