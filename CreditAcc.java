package electricity.billing.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class CreditAcc extends JFrame implements ActionListener {
    String meter;
    JLabel labeltotbal;
    JButton pay, back;
    JTextField labelname, labelamount;

    CreditAcc(String meter) {
        this.meter = meter;
        setLayout(null);
        setBounds(500, 150, 500, 600);

        JLabel heading = new JLabel("Credit Account");
        heading.setFont(new Font("Tahoma", Font.BOLD, 24));
        heading.setBounds(150, 5, 400, 30);
        add(heading);

        JLabel lblmeternumber = new JLabel("Meter Number");
        lblmeternumber.setBounds(35, 80, 200, 20);
        add(lblmeternumber);

        JLabel meternumber = new JLabel("");
        meternumber.setBounds(300, 80, 200, 20);
        add(meternumber);

        JLabel lbltotbill = new JLabel("Balance");
        lbltotbill.setBounds(35, 140, 200, 20);
        add(lbltotbill);

        labeltotbal = new JLabel("");
        labeltotbal.setBounds(200, 140, 200, 20);
        add(labeltotbal);

        JLabel lblname = new JLabel("Enter amount");
        lblname.setBounds(35, 200, 200, 20);
        add(lblname);

        labelname = new JTextField(""); // Corrected: Changed from local to class member
        labelname.setBounds(200, 200, 200, 20);
        add(labelname);

        JLabel lblamount = new JLabel("PIN");
        lblamount.setBounds(35, 260, 200, 20);
        add(lblamount);

        labelamount = new JTextField("");
        labelamount.setBounds(200, 260, 200, 20);
        add(labelamount);

        pay = new JButton("Credit");
        pay.setBackground(Color.BLACK);
        pay.setForeground(Color.WHITE);
        pay.setBounds(250, 360, 150, 25);
        pay.addActionListener(this);
        add(pay);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(50, 360, 150, 25);
        back.addActionListener(this);
        add(back);

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from bill where meter_no='" + meter + "'");
            if (rs.next()) {
                meternumber.setText(meter);
                labeltotbal.setText(rs.getString("balance"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == pay) {
            String spin = labelamount.getText();
            int amountToCredit = 0;
            try {
                amountToCredit = Integer.parseInt(labelname.getText());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid amount");
                return;
            }

            try {
                Conn c = new Conn();
                String query = "select * from bill where pin = '" + spin + "'";
                ResultSet rs = c.s.executeQuery(query);
                if (rs.next()) {
                    int currentBalance = Integer.parseInt(labeltotbal.getText());
                    int newBalance = currentBalance + amountToCredit;
                    String updateQuery = "update bill set balance=" + newBalance + " WHERE pin='" + spin + "'";
                    c.s.executeUpdate(updateQuery);
                    JOptionPane.showMessageDialog(null, "Amount credited successfully");
                    labeltotbal.setText(String.valueOf(newBalance));
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid PIN");
                    labelamount.setText("");
                }

            } catch (Exception E) {
                E.printStackTrace();
            }
        } else if (ae.getSource() == back) {
            setVisible(false);
        }
    }

    public static void main(String args[]) {

        new CreditAcc("");
    }
}
