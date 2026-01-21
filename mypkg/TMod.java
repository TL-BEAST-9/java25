package mypkg;
import java.awt.Button;
import java.awt.Dialog;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TMod extends Dialog implements ActionListener, FocusListener
{
    Label l1, l2;
    TextField t1, t2;
    Button b1, b2;
    Connection con;
    PreparedStatement ps1, ps2;
    int tid;
    String tnm;
    boolean tstate;
    ResultSet rs;
    
    public TMod(Frame frm, String title, boolean state, Connection con)
    {
        super(frm, title, state);
        this.con = con;
        l1 = new Label("TradeId");
        l2 = new Label("TradeName");
        t1 = new TextField(10);
        t2 = new TextField(20);
        t1.addFocusListener(this);
        b1 = new Button("Modify");
        b2 = new Button("Back");
        b1.addActionListener(this);
        b2.addActionListener(this);
        
        setLayout(new GridLayout(3, 2, 5, 5));
        add(l1);
        add(t1);
        add(l2);
        add(t2);
        add(b1);
        add(b2);
        
        setSize(400, 300);
        setResizable(false);
        
        try {
            ps1 = con.prepareStatement("UPDATE trade SET tnm = ?, tstate = true WHERE tid = ?");
            ps2 = con.prepareStatement("select * from Trade where tid = ?");
        } 
        catch (Exception e) {
        }
        
        setVisible(true);
    }

    public void focusGained(FocusEvent e)            
    {
        b1.setEnabled(false);                
    }

    public void focusLost(FocusEvent e)
    {
        try {
            tid = Integer.parseInt(t1.getText());
            ps2.setInt(1, tid);          
            rs = ps2.executeQuery();       
            
            if(!rs.next())     
            {
                System.out.println("Record Not Exists");
                t1.requestFocus();
                return;
            }
            
            tstate = rs.getBoolean("tstate");
            if(!tstate)
            {
                System.out.println("Record Deleted...Can't modify");
                t1.requestFocus();
                return;
            }
            
            tnm = rs.getString("tnm");
            t2.setText(tnm);
            b1.setEnabled(true);                     
        } 
        catch (Exception e1) {
        
        }  
    }
    
    public void actionPerformed(ActionEvent e)
    {
        Button b = (Button)e.getSource();
        if(b == b2) {
            setVisible(false);
        }
        else if(b == b1)
        {
            try
            {
                tnm = t2.getText();
                ps1.setString(1, tnm);
                ps1.setInt(2, tid);
                ps1.executeUpdate();
                System.out.println("Record Modified");
                
                t1.setText("");
                t2.setText("");
                b1.setEnabled(false);
                t1.requestFocus();
            }
            catch (Exception e1) {
            }
        }
    }
}