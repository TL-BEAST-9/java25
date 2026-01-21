package mypkg;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class TradeManager extends Frame implements ActionListener {
    Connection con;
    Button addBtn, modBtn, delBtn, exitBtn;
    
    public TradeManager() {
        super("Trade Management System");
        initializeDatabase();
        createGUI();
    }
    
    private void initializeDatabase() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://127.0.0.1:3306/tmp123?characterEncoding=utf8",
                "root",
                "Lotuscse@#wces"
            );
        } catch (Exception e) {
            System.out.println("Database connection failed: " + e.getMessage());
            System.exit(1);
        }
    }
    
    private void createGUI() {
        setLayout(new FlowLayout());
        
        addBtn = new Button("Add Trade");
        modBtn = new Button("Modify Trade");
        delBtn = new Button("Delete Trade");
        exitBtn = new Button("Exit");
        
        addBtn.addActionListener(this);
        modBtn.addActionListener(this);
        delBtn.addActionListener(this);
        exitBtn.addActionListener(this);
        
        add(addBtn);
        add(modBtn);
        add(delBtn);
        add(exitBtn);
        
        setSize(400, 100);
        setLocationRelativeTo(null);
        
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                closeDatabase();
                System.exit(0);
            }
        });
        
        setVisible(true);
    }
    
    private void closeDatabase() {
        try {
            if (con != null && !con.isClosed()) {
                con.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addBtn) {
            new TAdd(this, "Add Trade", true, con);
        } else if (e.getSource() == modBtn) {
            new TMod(this, "Modify Trade", true, con);
        } else if (e.getSource() == delBtn) {
            new TDel(this, "Delete Trade", true, con);
        } else if (e.getSource() == exitBtn) {
            closeDatabase();
            System.exit(0);
        }
    }
    
    public static void main(String[] args) {
        new TradeManager();
    }
}