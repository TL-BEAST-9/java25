import java.awt.Button;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import mypkg.TAdd;
import mypkg.TMod;
import mypkg.TDel;
import mypkg.TDisplay; // Import the TDisplay class

public class TradeApplication extends Frame implements ActionListener
{
    static Connection con;
    Button ba, bm, bd, bdisp; // Added display button
    TAdd ta;
    TMod tm;
    TDel td;
    TDisplay tdisp; // Added TDisplay reference

    static
    {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/tmp123?characterEncoding=utf8", "root", "Lotuscse@#wces");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    
    public TradeApplication()
    {
        super("Trade Data");
        
        ba = new Button("Add");
        ba.addActionListener(this);
        
        bm = new Button("Modify");
        bm.addActionListener(this);
        
        bd = new Button("Delete");
        bd.addActionListener(this);
        
        bdisp = new Button("Display"); // Create the display button
        bdisp.addActionListener(this);
        
        setLayout(null);
        
        ba.setBounds(50, 50, 80, 20);
        add(ba);
        
        bm.setBounds(140, 50, 80, 20);
        add(bm);
        
        bd.setBounds(230, 50, 80, 20);
        add(bd);
        
        bdisp.setBounds(320, 50, 80, 20); // Position the display button
        add(bdisp);
        
        setSize(500, 400); // Increased width to accommodate the new button

        addWindowListener(new java.awt.event.WindowAdapter()
        {
            public void windowClosing(java.awt.event.WindowEvent e)
            {
                try
                {
                    if(con != null && !con.isClosed()) {
                        con.close();
                    }
                }
                catch(Exception e1)
                {
                    e1.printStackTrace();
                }
                System.exit(0);
            }
        });
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        Button b = (Button)e.getSource();

        if(b == ba) {
            if(ta == null) {
                ta = new TAdd((Frame)null, "Trade Add", true, con);
            }
            ta.setVisible(true);
        }
        else if(b == bm) {
            if(tm == null) {
                tm = new TMod((Frame)null, "Trade Modify", true, con);
            }
            tm.setVisible(true);
        }
        else if(b == bd) {
            if(td == null) {
                td = new TDel((Frame)null, "Trade Delete", true, con);
            }
            td.setVisible(true);
        }
        else if(b == bdisp) { // Handle display button click
            if(tdisp == null) {
                tdisp = new TDisplay((Frame)null, "Trade Display", true, con);
            }
            tdisp.setVisible(true);
        }
    }
    
    public static void main(String[] args) {
        TradeApplication app = new TradeApplication();
    }
}