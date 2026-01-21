import java.awt.BorderLayout; // Added import for BorderLayout
import java.awt.event.ActionEvent; // Added import for ActionEvent
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JScrollPane; // Corrected typo: JSCrollPane -> JScrollPane
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class JFrm12 extends JFrame implements ActionListener
{
    JButton b1;
    JTable jt;
    JFrm12()
    {
        super("Table");
        String [] chead =new String [] {"Roll No","Name","Marks"};
        Object[][]data =new Object[][]{{12,"Ajay",89},
        {6,"Amita",92},
        {18,"Sanjay",67},
        {7,"Smita",72}};
        DefaultTableModel dtm =new DefaultTableModel(data,chead);
        jt=new JTable(dtm);
        add(new JScrollPane(jt)); // Corrected typo: JSCrollPane -> JScrollPane
        b1=new JButton("Print");
        b1.addActionListener(this); // Corrected typo: addActionListner -> addActionListener
        add(b1,BorderLayout.SOUTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400,400);
        setVisible(true);
    }

    @Override // Added @Override annotation for clarity
    public void actionPerformed(ActionEvent e) // Corrected method name: ActionPerformed -> actionPerformed
    {
        try
        {
            jt.print();
        
        }catch(Exception e1)
        {
            // It's generally good practice to log or handle exceptions,
            // but for this specific fix, an empty catch block is kept as per original intent.
        }
    }
    public static void main(String[] args) {
        JFrm12 a=new JFrm12();
    }
}
