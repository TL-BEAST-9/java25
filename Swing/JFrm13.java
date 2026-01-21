import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.MessageFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class JFrm13 extends JFrame implements ActionListener {
    JButton b1, b2;
    JTable jt;
    int i = 0;
    DefaultTableModel dtm;

    JFrm13() {
        super("Walchand College of Engineering, Sangli");

       
        JLabel h1 = new JLabel("Walchand College of Engineering, Sangli");
        JLabel h2 = new JLabel("Department of Computer Science and Engineering - Student Marks");

       
        h1.setAlignmentX(CENTER_ALIGNMENT);
        h2.setAlignmentX(CENTER_ALIGNMENT);

       
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.add(h1);
        headerPanel.add(h2);

        // Table headers
        String[] chead = new String[]{"Roll No", "Name", "Marks"};
        Object[][] data = null;
        dtm = new DefaultTableModel(data, chead);
        jt = new JTable(dtm);
        JScrollPane scrollPane = new JScrollPane(jt);

        // Buttons
        JPanel p = new JPanel();
        b1 = new JButton("Print");
        b2 = new JButton("Add");
        p.add(b1);
        p.add(b2);

        b1.addActionListener(this);
        b2.addActionListener(this);

        // Add components to frame
        add(headerPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(p, BorderLayout.SOUTH);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600, 500);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        JButton b = (JButton) e.getSource();
        if (b == b1) {
            try {
               String headerText = "Walchand College of Engineering, Sangli\n"
                              + "Department of Computer Science and Engineering - Student Marks";
            MessageFormat header = new MessageFormat(headerText);
                
                String dateTime = new SimpleDateFormat("EEE, dd MMM yyyy hh:mm a").format(new Date());
                MessageFormat footer = new MessageFormat(dateTime);

                jt.print(JTable.PrintMode.FIT_WIDTH, header, footer);
            } catch (Exception e1) {
               
            }
        } else {
            try {
                int no = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Roll No"));
                String nm = JOptionPane.showInputDialog(this, "Enter name");
                int mrk = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Marks"));

                String[] s = new String[3];
                s[0] = String.valueOf(no);
                s[1] = nm;
                s[2] = String.valueOf(mrk);
                dtm.insertRow(i++, s);
                System.out.println("Row Inserted");
            } catch (Exception ex) {
               
            }
        }
    }

    public static void main(String[] args) {
        new JFrm13();
    }
}
