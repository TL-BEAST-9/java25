import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable; // Added this import
import javax.swing.table.DefaultTableModel;

public class JFrm11 extends JFrame 
{
    JFrm11()
    {
        super("Table");
        String [] chead =new String [] {"Roll No","Name","Marks"};
        Object[][]data =new Object[][]{{12,"Ajay",89},
        {6,"Amita",92},
        {18,"Sanjay",67},
        {7,"Smita",72}};
        DefaultTableModel dtm =new DefaultTableModel(data,chead);
        JTable jt=new JTable(dtm);
        add(new JScrollPane(jt)); // Corrected typo: JSCrollPane -> JScrollPane
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400,400);
        setVisible(true);
    }
    public static void main(String[] args) {
        JFrm11 a=new JFrm11();
    }
}