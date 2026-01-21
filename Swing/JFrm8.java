import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.event.ListSelectionEvent;


public class JFrm8 extends JFrame
{
    JList list;
    JLabel l1;
    JScrollPane jsp;
    String[] city={"Nagpur","Sangli","Pune","Ahemadabad","Mumbai","Chatrapati Sambhaji Nagar","Kasara","Ratnagiri","Surat","Delhi"};
    JFrm8()
    {
        super("List");
        setLayout(new BorderLayout());

        l1=new JLabel("Choose City"); 
        list=new JList(city);
        int SINGLE_SELECTION = 0;
        list.setSelectionMode(SINGLE_SELECTION);
        list.addListSelectionListener(new javax.swing.event.ListSelectionListener()
        {
            public void valueChanged(ListSelectionEvent e)
            {
                if (!e.getValueIsAdjusting()) 
                { 
                    int choice = list.getSelectedIndex();
                    if(choice==-1)
                        l1.setText("Choose City");
                    else
                        l1.setText("Current Selection is: " + city[choice]);
                }
            }
        });

        jsp = new JScrollPane(list); 

        add(jsp, BorderLayout.CENTER); 
        add(l1, BorderLayout.SOUTH);   

        setSize(400,400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true); 
    }
    public static void main(String[] args) {
        new JFrm8();
    }
}