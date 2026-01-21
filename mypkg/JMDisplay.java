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

public class JMDisplay extends JDialog implements ActionListener 
{
    JButton bt;
    JButton bp;
    JTable jt;
    JScrollPane jsp;
    JPanel p; // Removed 'q' as it's not strictly needed
    Connection con;
    PreparedStatement pt;
    ResultSet rs;
    DefaultTableModel dtm;

    String[] thead=new String[]
    {
        "Trade ID","Name","Status"
    };

    public JMDisplay(JFrame frm,String title,boolean state,Connection con)
    {
        super(frm,title,state); 
        this.con=con;
        bt=new JButton("Trade");
        bp=new JButton("Print"); // Changed to "Print" for consistency with JFrm13.java
        bt.addActionListener(this);
        bp.addActionListener(this);

        p=new JPanel();
        p.add(bt);
        p.add(bp);
        getContentPane().add(p,BorderLayout.NORTH); 
        
        // Initialize table model and table components
        dtm = new DefaultTableModel(null, thead); // Initialize with no data
        jt = new JTable(dtm);
        jsp = new JScrollPane(jt);
        // The JScrollPane (containing the table) is NOT added to the content pane here.
        // It will be added when the "Trade" button is clicked for the first time.

        try
        {
             pt=con.prepareStatement("select * from trade");
        }
        catch(Exception e){
            e.printStackTrace(); // Good practice to print stack trace for debugging
        }
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE); 
        setSize(400,300); 
        setVisible(true); 
    }


    public void actionPerformed(ActionEvent e) {
    
       JButton b=(JButton)e.getSource();
       if(b==bp)
       {
        try
        {
            // Ensure the table exists before trying to print it
            if (jt != null) {
                jt.print();
            }
        }
        catch(Exception e1){
            e1.printStackTrace(); // Good practice to print stack trace for debugging
        }
       }
       if(b==bt)
       {
        try
        {
            // Clear existing rows from the table model
            dtm.setRowCount(0); 
            
            rs=pt.executeQuery();
            while(rs.next())
            {
                // Add new rows to the table model
                dtm.addRow(new Object[]{rs.getInt(1),rs.getString(2),rs.getBoolean(3)});
            }
            
            // Add the JScrollPane to the content pane only if it hasn't been added yet.
            // This makes the table visible on the first click.
            if (jsp.getParent() == null) {
                getContentPane().add(jsp, BorderLayout.CENTER);
            }
            
            // Revalidate and repaint to ensure the new component (if added) or updated data is displayed
            revalidate();
            repaint();

        }catch(Exception e2){
            e2.printStackTrace(); // Good practice to print stack trace for debugging
        } 
       }
    }
}