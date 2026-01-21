import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class TradeManagementGUI extends Frame implements ActionListener {
    TextArea ta;
    Button b1, b2, b3, b4, b5;
    Panel pan;
    Connection con;
    
    TradeManagementGUI() {
        super("Trade Management System");
        initializeDatabase();
        
        ta = new TextArea("", 10, 70, TextArea.SCROLLBARS_BOTH);
        add(ta, BorderLayout.CENTER);
        
        b1 = new Button("Add");
        b2 = new Button("Mod");
        b3 = new Button("Del");
        b4 = new Button("Display");
        b5 = new Button("Clear");
        
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);

        pan = new Panel();
        pan.add(b1);
        pan.add(b2);
        pan.add(b3);
        pan.add(b4);
        pan.add(b5);

        add(pan, BorderLayout.SOUTH);

        setSize(600, 400);
        setVisible(true);
        
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                try {
                    if (con != null) con.close();
                } catch (Exception ex) {
                }
                System.exit(0);
            }
        });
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
        }
    }
    
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            add();
        } else if (e.getSource() == b2) {
            mod();
        } else if (e.getSource() == b3) {
            del();
        } else if (e.getSource() == b4) {
            display();
        } else if (e.getSource() == b5) {
            ta.setText("");
        }
    }
    
    private void add() {
        // Create dialog for input
        Dialog d = new Dialog(this, "Add Trade", true);
        d.setLayout(new GridLayout(3, 2));
        d.setSize(300, 150);
        
        Label l1 = new Label("Trade ID:");
        TextField t1 = new TextField();
        Label l2 = new Label("Trade Name:");
        TextField t2 = new TextField();
        Button b1 = new Button("OK");
        Button b2 = new Button("Cancel");
        
        d.add(l1);
        d.add(t1);
        d.add(l2);
        d.add(t2);
        d.add(b1);
        d.add(b2);
        
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int no = Integer.parseInt(t1.getText());
                    String nm = t2.getText();
                    
                    if (no == 0 || nm.isEmpty()) {
                        ta.setText("Please enter valid Trade ID and Name");
                        return;
                    }
                    
                    PreparedStatement ps2 = con.prepareStatement("select * from Trade where tid = ?");
                    ps2.setInt(1, no);
                    ResultSet rs = ps2.executeQuery();
                    
                    if (rs.next()) {
                        ta.setText("Record Exists");
                        return;
                    }
                    
                    PreparedStatement ps1 = con.prepareStatement("insert into trade values(?,?,?)");
                    ps1.setInt(1, no);
                    ps1.setString(2, nm);
                    ps1.setBoolean(3, true);
                    ps1.executeUpdate();
                    
                    ta.setText("Row inserted successfully!");
                    
                    ps1.close();
                    ps2.close();
                    
                } catch (NumberFormatException ex) {
                    ta.setText("Please enter a valid numeric Trade ID");
                } catch (SQLException ex) {
                    ta.setText("Error adding trade: " + ex.getMessage());
                }
                d.dispose();
            }
        });
        
        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                d.dispose();
            }
        });
        
        d.setVisible(true);
    }
    
    private void mod() {
        Dialog d = new Dialog(this, "Modify Trade", true);
        d.setLayout(new GridLayout(3, 2));
        d.setSize(300, 150);
        
        Label l1 = new Label("Trade ID:");
        TextField t1 = new TextField();
        Label l2 = new Label("New Name:");
        TextField t2 = new TextField();
        Button b1 = new Button("OK");
        Button b2 = new Button("Cancel");
        
        d.add(l1);
        d.add(t1);
        d.add(l2);
        d.add(t2);
        d.add(b1);
        d.add(b2);
        
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int tid = Integer.parseInt(t1.getText());
                    String tnm = t2.getText();
                    
                    if (tid == 0 || tnm.isEmpty()) {
                        ta.setText("Please enter Trade ID and Name to modify");
                        return;
                    }
                    
                    PreparedStatement ps2 = con.prepareStatement("select * from Trade where tid = ?");
                    ps2.setInt(1, tid);
                    ResultSet rs = ps2.executeQuery();
                    
                    if (!rs.next()) {
                        ta.setText("Record Not Exists");
                        return;
                    }
                    
                    boolean tstate = rs.getBoolean(3);
                    if (!tstate) {
                        ta.setText("Record Deleted...Can't modify");
                        return;
                    }
                    
                    PreparedStatement ps1 = con.prepareStatement("UPDATE trade SET tnm = ?, tstate = true WHERE tid = ?");
                    ps1.setString(1, tnm);
                    ps1.setInt(2, tid);
                    ps1.executeUpdate();
                    
                    ta.setText("Record Modified successfully!");
                    
                    ps1.close();
                    ps2.close();
                    
                } catch (Exception ex) {
                }
                d.dispose();
            }
        });
        
        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                d.dispose();
            }
        });
        
        d.setVisible(true);
    }
    
    private void del() {
        Dialog d = new Dialog(this, "Delete Trade", true);
        d.setLayout(new GridLayout(2, 2));
        d.setSize(300, 100);
        
        Label l1 = new Label("Trade ID:");
        TextField t1 = new TextField();
        Button b1 = new Button("OK");
        Button b2 = new Button("Cancel");
        
        d.add(l1);
        d.add(t1);
        d.add(b1);
        d.add(b2);
        
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int tid = Integer.parseInt(t1.getText());
                    
                    if (tid == 0) {
                        ta.setText("Please enter Trade ID to delete");
                        return;
                    }
                    
                    PreparedStatement ps2 = con.prepareStatement("select * from Trade where tid = ?");
                    ps2.setInt(1, tid);
                    ResultSet rs = ps2.executeQuery();
                    
                    if (!rs.next()) {
                        ta.setText("Record Not Exists");
                        return;
                    }
                    
                    boolean tstate = rs.getBoolean(3);
                    if (!tstate) {
                        ta.setText("Record already deleted");
                        return;
                    }
                    
                    PreparedStatement ps1 = con.prepareStatement("UPDATE trade SET tstate = false WHERE tid = ?");
                    ps1.setInt(1, tid);
                    ps1.executeUpdate();
                    
                    ta.setText("Record Deleted successfully!");
                    
                    ps1.close();
                    ps2.close();
                    
                } catch (NumberFormatException ex) {

                } catch (SQLException ex) {
                }
                d.dispose();
            }
        });
        
        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                d.dispose();
            }
        });
        
        d.setVisible(true);
    }
    
    private void display() {
        try {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM trade");
            ResultSet rs = ps.executeQuery();
            
            StringBuilder result = new StringBuilder();
            while (rs.next()) {
                int tid = rs.getInt("tid");
                String tnm = rs.getString("tnm");
                boolean tstate = rs.getBoolean("tstate");
                
                result.append("Trade ID: ").append(tid)
                      .append(", Name: ").append(tnm)
                      .append(", State: ").append(tstate ? "true" : "false")
                      .append("\n");
            }
            
            ta.setText(result.toString());
            
            rs.close();
            ps.close();
            
        } catch (SQLException e) {
        }
    }
    
    public static void main(String[] args) {
        new TradeManagementGUI();
    }
}