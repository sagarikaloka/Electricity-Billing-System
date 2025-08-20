package electricity.billing.system;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class Paytm extends JFrame implements ActionListener {
    String meter;
    JButton pay;
    JLabel labeltotbill;
    JTextField labelamount;
    JTextField labelname; // Corrected: Changed from local to class member

    Paytm(String meter){
        this.meter=meter;
        setLayout(null);
        setBounds(500,150,500,600);

        JLabel heading=new JLabel("Pay Bill");
        heading.setFont(new Font("Tahoma",Font.BOLD,24));
        heading.setBounds(150,5,400,30);
        add(heading);

        JLabel lblmeternumber=new JLabel("Meter Number");
        lblmeternumber.setBounds(35,80,200,20);
        add(lblmeternumber);

        JLabel meternumber=new JLabel("");
        meternumber.setBounds(300,80,200,20);
        add(meternumber);

        JLabel lbltotbill=new JLabel("Total Bill");
        lbltotbill.setBounds(35,140,200,20);
        add(lbltotbill);

        labeltotbill=new JLabel("");
        labeltotbill.setBounds(200,140,200,20);
        add(labeltotbill);

        JLabel lblname=new JLabel("Enter amount");
        lblname.setBounds(35,200,200,20);
        add(lblname);

        labelname=new JTextField(""); // Corrected: Changed from local to class member
        labelname.setBounds(200,200,200,20);
        add(labelname);

        JLabel lblamount=new JLabel("PIN");
        lblamount.setBounds(35,260,200,20);
        add(lblamount);

        labelamount=new JTextField("");
        labelamount.setBounds(200,260,200,20);
        add(labelamount);

        pay=new JButton("Pay");
        pay.setBackground(Color.BLACK);
        pay.setForeground(Color.WHITE);
        pay.setBounds(160,340,150,25);
        pay.addActionListener(this);
        add(pay);

        try{
            Conn c=new Conn();
            ResultSet rs=c.s.executeQuery("select * from bill where meter_no='"+meter+"'");
            while(rs.next()){
                meternumber.setText(meter);
                labeltotbill.setText(rs.getString("totalbill"));
            }

        } catch(Exception e){
            e.printStackTrace();
        }

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==pay){
            String spin=labelamount.getText();
            int amountToPay=Integer.parseInt(labelname.getText());

            try{
                Conn c=new Conn();
                String query="select * from bill where pin = '"+spin+"'";
                ResultSet rs=c.s.executeQuery(query);
                if(rs.next()){
                    int currentBalance=rs.getInt("balance");
                    if(currentBalance >=amountToPay){
                        int newBalance=currentBalance - amountToPay;
                        String updateQuery = "update bill set balance = "+newBalance+" where pin = '"+spin+"'";
                        c.s.executeUpdate(updateQuery);
                        JOptionPane.showMessageDialog(null,"Available Balance:"+currentBalance+
                                "\nDeducted Amount : "+amountToPay+
                                "\nRemaining Balance :"+newBalance);
                    }else {
                        JOptionPane.showMessageDialog(null, "Insufficient Balance");
                        new CreditAcc(meter);


                    }
                } else {
                    JOptionPane.showMessageDialog(null,"Invalid PIN");
                    labelamount.setText("");
                }

            } catch(Exception E){
                E.printStackTrace();
            }
        }
    }

    public static void main(String args[]){
        new Paytm("");
    }
}
