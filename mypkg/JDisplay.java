package mypkg;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class JDisplay extends JDialog implements ActionListener {

    JButton bt, bp,bs,bts,bb;
    JTable jt;
    JScrollPane jsp;
    JPanel p, q;
    int i = 0;
    Connection con;
    PreparedStatement pt,ps,pts;

    ResultSet rs;
    DefaultTableModel dtm;
    String[] thead = new String[]{ //Table Heading
        "Trade ID", "Name", "Status"
    };

    String shead[]=new String[]{    // studnet heading
       "Roll No","Name","City","Trade Id","Trade Name"
    };

    
    String[] tshead = new String[]{ //Table Heading
        "Trade Name","Roll No","Name","City"
    };


    Object[][] data = null;

    public JDisplay(JFrame frm, String title, boolean state, Connection con) {
        super(frm, title, state);
        this.con = con;
        bt = new JButton("Trade");
        bs=new JButton("Student");
        bts=new JButton("Trd Stu");
        bp = new JButton("Print");
        bb=new JButton("Back");
        bt.addActionListener(this);
        bs.addActionListener(this);
        bts.addActionListener(this);
        bb.addActionListener(this);
        bp.addActionListener(this);
        p = new JPanel();
        p.add(bt);
        p.add(bs);
        p.add(bts);
        p.add(bp);
        p.add(bb);
        add(p, BorderLayout.NORTH);
        try {
            pt = con.prepareStatement("select * from trade");
            ps=con.prepareStatement("select a.rno,a.snm,a.cnm,a.tid,b.tnm from student a,Trade b where a.tid=b.tid");
            pts=con.prepareStatement("select b.tnm ,a.rno,a.snm,a.cnm from student a,Trade b where a.tid=b.tid order by b.tnm");

        } catch (Exception e) {
        }
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(600, 600);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        JButton b = (JButton) e.getSource();
        if (b == bp) {
            try {
                jt.print();
            } catch (Exception e1) {
            }
        }
        if (b == bt) {
            try {
                dtm = new DefaultTableModel(data, thead);
                rs = pt.executeQuery();
                i = 0;
                while (rs.next()) {
                    dtm.insertRow(i, new String[]{"" + rs.getInt(1), rs.getString(2), "" + rs.getBoolean(3)});
                    i++;
                }
                jt = new JTable(dtm);
                q = new JPanel(new BorderLayout()); 
                jsp = new JScrollPane(jt);
                q.add(jsp, BorderLayout.CENTER);    
                add(q, BorderLayout.CENTER);
                setVisible(true);
            } catch (Exception e2) {
            }
        }
      
        if(b==bs)
        {
            dtm=new DefaultTableModel(data,shead);
            try {
                rs=ps.executeQuery();
                int i=0;
                while(rs.next())
                {
                   dtm.insertRow(i, new String[]{""+rs.getInt(1),rs.getString(2),rs.getString(3),""+rs.getInt(4),rs.getString(5)});
                   i++;
                }
                jt=new JTable(dtm);
                q=new JPanel();
                jsp=new JScrollPane(jt);
                q.add(jsp);
                add(q,BorderLayout.CENTER);
                setVisible(true);
            } catch (Exception e1) {
                System.out.println(""+e1);
            }
        }
        
        if(b==bts)
        {
            dtm=new DefaultTableModel(data,tshead);
            int flg=0; String t1="",t2="";            
            try {
                rs=pts.executeQuery();
                i=0;
                while(rs.next())
               {
                // dtm.insertRow(i, new String[]{rs.getString(1),""+rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4)});
                   if(flg==0)
                   {
                     t1=rs.getString(1);                     
                   }
                   else                   
                    t2=rs.getString(1);
                   
                   if(flg==0)
                   {
                       dtm.insertRow(i, new String[]{t1,""+rs.getInt(2),rs.getString(3),rs.getString(4)});  flg=1;                     
                   }
                   else
                   {
                      if(t1.equals(t2))
                      {
                          dtm.insertRow(i, new String[]{"",""+rs.getInt(2),rs.getString(3),rs.getString(4)});
                      }
                      else
                      {
                          dtm.insertRow(i, new String[]{t2,""+rs.getInt(2),rs.getString(3),rs.getString(4)});
                        }
                        t1=t2;
                   }
                   i++;
               }
               q=new JPanel();
               jt=new JTable(dtm);
               jsp=new JScrollPane(jt);
               q.add(jsp);
               add(q,BorderLayout.CENTER);
               setVisible(true);
               

            }
             catch (Exception e1) {
                // TODO: handle exception
            }
        }


    }
}