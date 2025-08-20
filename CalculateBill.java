package electricity.billing.system;
import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;
import java.util.*;
import java.awt.event.*;


public class CalculateBill  extends JFrame implements  ActionListener{
    JTextField tfname,tfunits,tfstate,tfemail,tfphone,lRationnumber, lPIN, lbalance;
    JLabel lblname,labeladdress;
    JButton next,cancel;
    Choice meternumber,cmonth,ration;

    CalculateBill(){
        setSize(700,600);
        setLocation(400,150);
        JPanel p=new JPanel();
        p.setLayout(null);
        p.setBackground(new Color(173,216,230));
        add(p);
        JLabel heading=new JLabel("Calculate Electricity Bill");
        heading.setBounds(100,10,400,25);
        heading.setFont(new Font("Tahoma",Font.PLAIN,24));
        p.add(heading);

        JLabel lblmeternumber=new JLabel("Meter Number");
        lblmeternumber.setBounds(100,80,100,20);
        p.add(lblmeternumber);

        meternumber=new Choice();
        try{
            Conn c=new Conn();
            ResultSet rs =c.s.executeQuery("select * from customer");
            while(rs.next()){
                meternumber.add(rs.getString("meter_no"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        meternumber.setBounds(240,80,200,20);
        p.add(meternumber);

        JLabel lblmeterno=new JLabel("Name");
        lblmeterno.setBounds(100,120,100,20);
        p.add(lblmeterno);

        lblname=new JLabel("");
        lblname.setBounds(240,120,100,20);
        p.add(lblname);


        JLabel lbladdress=new JLabel("Address");
        lbladdress.setBounds(100,160,100,20);
        p.add(lbladdress);

        labeladdress=new JLabel();
        labeladdress.setBounds(240,160,200,20);
        p.add(labeladdress);
        try{
            Conn c=new Conn();
            ResultSet rs=c.s.executeQuery("select * from customer where meter_no='"+meternumber.getSelectedItem()+"'");
                    while(rs.next()){
                        lblname.setText(rs.getString("name"));
                        labeladdress.setText(rs.getString("address"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        meternumber.addItemListener(new ItemListener(){
            public void itemStateChanged(ItemEvent io){
                try{
                    Conn c=new Conn();
                    ResultSet rs=c.s.executeQuery("select * from customer where meter_no='"+meternumber.getSelectedItem()+"'");
                    while(rs.next()){
                        lblname.setText(rs.getString("name"));
                        labeladdress.setText(rs.getString("address"));
                    }
                }catch(Exception e){
                    e.printStackTrace();
                }

            }
        });

        JLabel lblcity=new JLabel("Units Consumed");
        lblcity.setBounds(100,200,100,20);
        p.add(lblcity);

        tfunits=new JTextField();
        tfunits.setBounds(240,200,200,20);
        p.add(tfunits);

        JLabel lblstate=new JLabel("Month");
        lblstate.setBounds(100,240,100,20);
        p.add(lblstate);

        cmonth=new Choice();
        cmonth.setBounds(240,240,200,20);
        cmonth.add("January");
        cmonth.add("February");
        cmonth.add("March");
        cmonth.add("April");
        cmonth.add("May");
        cmonth.add("June");
        cmonth.add("July");
        cmonth.add("August");
        cmonth.add("September");
        cmonth.add("October");
        cmonth.add("November");
        cmonth.add("December");
        p.add(cmonth);



        JLabel lblRationNum = new JLabel("White Ration Number");
        lblRationNum.setBounds(50, 290, 200, 20);
        p.add(lblRationNum);

        lRationnumber = new JTextField("");
        lRationnumber.setBounds(280, 290, 200, 20);
        p.add(lRationnumber);

        JLabel lblPin = new JLabel("Enter PIN");
        lblPin.setBounds(80, 340, 200, 20);
        p.add(lblPin);

        lPIN = new JTextField("");
        lPIN.setBounds(240, 340, 200, 20);
        p.add(lPIN);

        JLabel lblbalance = new JLabel("Enter Balance");
        lblbalance.setBounds(100, 380, 200, 20);
        p.add(lblbalance);

        lbalance = new JTextField("");
        lbalance.setBounds(240, 380, 200, 20);
        p.add(lbalance);


        next=new JButton("Submit");
        next.setBounds(120,500,100,25);
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.addActionListener(this);
        p.add(next);

        cancel=new JButton("Cancel");
        cancel.setBounds(250,500,100,25);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        p.add(cancel);


        setLayout(new BorderLayout());
        add(p,"Center");

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/hicon2.jpg"));
        Image i2=i1.getImage().getScaledInstance(150,300,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        add(image,"West");

        getContentPane().setBackground(Color.WHITE);

        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()== next){
            String meter=meternumber.getSelectedItem();
            String  units=tfunits.getText();
            String month=cmonth.getSelectedItem();
            String pin = lPIN.getText();
            String type = lbalance.getText();
            String Rationnumber = lRationnumber.getText();

            String pinPattern = "^\\d+$";
            if (!pin.matches(pinPattern)) {
                JOptionPane.showMessageDialog(null, "Invalid pin. It should contain only numbers.");
                return;
            }

            int totalbill=0;
            int unit_consumed=Integer.parseInt(units);
            String query="select * from tax";
            try{
                Conn c=new Conn();
                ResultSet rs=c.s.executeQuery(query);
                while(rs.next()){
                    totalbill += unit_consumed * Integer.parseInt( rs.getString("cost_per_unit"));
                    totalbill +=Integer.parseInt(rs.getString("meter_rent"));
                    totalbill +=Integer.parseInt(rs.getString("service_charge"));
                    totalbill +=Integer.parseInt(rs.getString("service_tax"));
                    totalbill +=Integer.parseInt(rs.getString("swacch_bharat_cess"));
                    totalbill +=Integer.parseInt(rs.getString("fixed_tax"));
                }
            }catch(Exception e){
                e.printStackTrace();
            }
            String query2="insert into bill values('"+meter+"','"+month+"','"+units+"','"+totalbill+"','Not Paid','"+pin+"','"+type+"','"+Rationnumber+"')";
            try{
                Conn c=new Conn();
                c.s.executeUpdate(query2);
                JOptionPane.showMessageDialog(null,"Customer Bill Updated Successfully");
                setVisible(false);
            }catch (Exception e){
                e.printStackTrace();
            }
        }else{
            setVisible(false);
        }
    }


    public static void main(String args[]){
        new CalculateBill();
    }
}
