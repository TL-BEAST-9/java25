package mypkg;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JTextField;
public class JSMod extends JDialog implements ActionListener,FocusListener
{
            JLabel l1,l2,l3,l4,l5;
            JTextField t1,t2,t3,t4,t5;
            JButton b1,b2;
            Connection con;
            PreparedStatement ps1,ps2,ps3;
            int rno,tno;
            String tnm,snm,cnm;
            ResultSet rs1,rs2;
            boolean state;

            public JSMod(Frame frm,String title,boolean state,Connection con)
            {
                super(frm,title,state);
                this.con=con;
                l1=new JLabel("Roll No");
                l2=new JLabel("Student Name");
                l3=new JLabel("City Name");
                l4=new JLabel("trade No");
                l5=new JLabel("Trade Name");

                t1=new JTextField(10);
                t2=new JTextField(20);
                t3=new JTextField(20);
                t4=new JTextField(20);
                t5=new JTextField(20);

                t5.setEditable(false);
                t1.addFocusListener(this);
                t4.addFocusListener(this);

                b1=new JButton("Mod");
                b2=new JButton("Back");
                b1.addActionListener(this);
                b2.addActionListener(this);
                setLayout(new GridLayout(6,2,5,5));

                add(l1);
                add(t1);
                add(l2);
                add(t2);
                add(l3);
                add(t3);
                add(l4);
                add(t4);
                add(l5);
                add(t5);
                add(b1);
                add(b2);
                setSize(400, 300);
                setResizable(false);
                try {
                    ps1=con.prepareStatement("update student set snm=?, cnm=?, tid=? where rno=?"); 
                    ps2=con.prepareStatement("select * from student where rno=?");  
                    ps3=con.prepareStatement("select * from trade where tid=?");  
                } 
                catch (Exception e){}

                setVisible(true);
            }

           public void focusGained(FocusEvent e)            
           {
                     b1.setEnabled(false);                
           }

           public void focusLost(FocusEvent e)
           {
               JTextField t=(JTextField)e.getSource();
               if(t==t4){
                 try {
                
                     tno=Integer.parseInt(t4.getText());
                     ps3.setInt(1,tno);      
                     rs2=ps3.executeQuery();       
                     if(rs2.next()==false)     
                     {
                            System.out.println("Record Not Exist");
                            t4.requestFocus();
                            return;
                     }
                     else
                     {
                        tnm=rs2.getString(2);
                        state=rs2.getBoolean(3);
                        if(state==false)
                        {
                            System.out.println("Invalid trade Record");
                            t4.requestFocus();
                            return;
                        }
                        t5.setText(tnm);
                     }
                     b1.setEnabled(true);                 
                 } 
                 catch (Exception e1){}  
               }
               if(t==t1)
               {
                 try {
                     rno=Integer.parseInt(t1.getText());
                     ps2.setInt(1, rno);    
                     rs1=ps2.executeQuery();       
                     if(rs1.next()==false)     
                     {
                            System.out.println("Record Not Exist");
                            t1.requestFocus();
                            return;
                     }
                    else
                    {
                        snm=rs1.getString(2);
                        cnm=rs1.getString(3);
                        tno=rs1.getInt(4);
                        state=rs1.getBoolean(5);
                        ps3.setInt(1,tno);
                        rs2=ps3.executeQuery();

                        if(rs2.next()==true)
                        {
                            tnm=rs2.getString(2);
                        }
                        t2.setText(snm);
                        t3.setText(cnm);
                        t4.setText(""+tno);
                        t5.setText(tnm);
                        b1.setEnabled(true);
                    }                
                 } 
                 catch (Exception e1){}  
               }
           }
            
           public void actionPerformed(ActionEvent e)
           {
             JButton b=(JButton)e.getSource();
             if(b==b2)
                 setVisible(false);
             else
             {
                try
                {
                    snm=t2.getText();
                    cnm=t3.getText();
                    tno=Integer.parseInt(t4.getText());
                    ps1.setString(1, snm);
                    ps1.setString(2, cnm);
                    ps1.setInt(3,tno);
                    ps1.setInt(4,rno);
                    
                    ps1.executeUpdate();
                    System.out.println("Record Modify");
                    t1.requestFocus();
                }
                 catch (Exception e1) {}
             }
           }
}