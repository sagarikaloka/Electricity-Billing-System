package electricity.billing.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class BankInfo extends JFrame implements ActionListener {
    String meter;
    Choice ration;
    JButton submit;
    JTextField lRationnumber, lPIN, lbalance;

    BankInfo(String meter) {
        this.meter = meter;
        setSize(600, 500);
        setLocation(400, 200);

        JPanel p = new JPanel();
        p.setLayout(null);
        p.setBackground(new Color(173, 216, 230));
        add(p);

        JLabel heading = new JLabel("Bank Information");
        heading.setBounds(200, 20, 200, 25);
        heading.setFont(new Font("Tahoma", Font.PLAIN, 24));
        p.add(heading);

        JLabel lblname = new JLabel("Meter Number");
        lblname.setBounds(100, 90, 120, 20);
        p.add(lblname);

        JLabel lblmeternumber = new JLabel(meter);
        lblmeternumber.setBounds(200, 90, 120, 20);
        p.add(lblmeternumber);


        JLabel lblration = new JLabel("White Ration Card");
        lblration.setBounds(100, 140, 120, 20);
        p.add(lblration);

        ration = new Choice();
        ration.add("Yes");
        ration.add("No");
        ration.setBounds(250, 140, 120, 20);
        p.add(ration);

        JLabel lblRationNum = new JLabel("Enter Ration Number");
        lblRationNum.setBounds(100, 190, 120, 20);
        p.add(lblRationNum);

        lRationnumber = new JTextField("");
        lRationnumber.setBounds(250, 190, 200, 20);
        p.add(lRationnumber);

        JLabel lblPin = new JLabel("Enter PIN");
        lblPin.setBounds(100, 240, 120, 20);
        p.add(lblPin);

        lPIN = new JTextField("");
        lPIN.setBounds(250, 240, 200, 20);
        p.add(lPIN);

        JLabel lblbalance = new JLabel("Enter Balance");
        lblbalance.setBounds(100, 290, 120, 20);
        p.add(lblbalance);

        lbalance = new JTextField("");
        lbalance.setBounds(250, 290, 200, 20);
        p.add(lbalance);

        submit = new JButton("Submit");
        submit.setBounds(250, 340, 120, 25);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        p.add(submit);


        ration.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent ae) {
                String user = ration.getSelectedItem();
                if (user.equals("Yes")) {
                    lblRationNum.setVisible(true);
                    lRationnumber.setVisible(true);

                } else {
                    lblRationNum.setVisible(false);
                    lRationnumber.setVisible(false);
                }
            }
        });

        setLayout(new BorderLayout());
        add(p, "Center");

        setVisible(true);

    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String meterno = meter;
            String pin = lPIN.getText();
            String type = lbalance.getText();
            String Rationnumber = lRationnumber.getText();


            if (Rationnumber.length() > 12) {
                JOptionPane.showMessageDialog(null, "Ration Number should not exceed 12 digits");
                return;
            }

           // String query = "insert into bank values('"+meterno+"','" + pin + "','" + type + "','" + Rationnumber + "')";
            //String query2="insert into  bill values('','','','','','"+pin+"','"+type+"','"+Rationnumber+"')";
           // String query="update bank set pin='"+pin+"',balance='"+type+"',rationNumber='"+Rationnumber+"' where meter_no='"+meterno +"'";
            try {
                Conn c = new Conn();
               // c.s.executeUpdate(query);
                String query="update bank set pin='"+pin+"',balance='"+type+"',rationNumber='"+Rationnumber+"' where meter_no='"+meterno +"'";
                c.s.executeUpdate(query);
               JOptionPane.showMessageDialog(null, "Bank Information Added Successfully");
                setVisible(false);
               // new MeterInfo(meter);

            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false);
        }
    }

    public static void main(String args[]) {
        new BankInfo("");
    }
}

