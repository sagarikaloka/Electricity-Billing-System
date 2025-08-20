package electricity.billing.system;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;

public class GenerateBill extends JFrame implements ActionListener {
    String meter;
    JTextArea area;
    JButton bill;
    Choice cmonth;
    GenerateBill(String meter){
        this.meter=meter;
        setSize(500,800);
        setLocation(550,30);
        setLayout(new BorderLayout());
        JPanel panel=new JPanel();
        JLabel heading=new JLabel("Generate Bill");
        JLabel meternumber=new JLabel(meter);

        cmonth=new Choice();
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

        area=new JTextArea(50,15);
        area.setText("\n\n\t----------Click on the----------\n\t Generate Bill Button to get\n\tthe bill of the Selected Month");
        area.setFont(new Font("Senserif",Font.PLAIN,18));
        JScrollPane pane =new JScrollPane(area);
        bill=new JButton("Generate Bill");
        bill.addActionListener(this);
        panel.add(heading);
        panel.add(meternumber);
        panel.add(cmonth);
        add(panel,"North");
        add(pane,"Center");
        add(bill,"South");

        setVisible(true);

    }
    public void actionPerformed(ActionEvent ae){
        try{
            Conn c=new Conn();
            String month=cmonth.getSelectedItem();
            area.setText("\t-----TSSPDCL-----\nELECTRICITY BILL-CUM NOTICE FOR THE MONTH\n\tOF "+month+", 2024\n\n");
            ResultSet rs=c.s.executeQuery("select * from customer where meter_no='"+meter+"'");
            if(rs.next()) {
                area.append("\n   Customer Name\t: " + rs.getString("name"));
                area.append("\n   Meter Number \t: " + rs.getString("meter_no"));
                area.append("\n   Address           \t: " + rs.getString("address"));
                area.append("\n   City                 \t: " + rs.getString("city"));
                area.append("\n   State               \t: " + rs.getString("state"));
                area.append("\n   Email               \t: " + rs.getString("email"));
                area.append("\n   Phone               \t: " + rs.getString("phone"));
                area.append("\n---------------------------------------------------------------");
                area.append("\n");

            }
            rs=c.s.executeQuery("select * from meter_info where meter_number='"+meter+"'");
            if(rs.next()) {
                area.append("\n   MeterLocation\t: " + rs.getString("meter_location"));
                area.append("\n   Meter Type   \t: " + rs.getString("meter_type"));
                area.append("\n   Phase Code   \t: " + rs.getString("phase_code"));
                area.append("\n   Bill Type       \t: " + rs.getString("bill_type"));
                area.append("\n   Days              \t: " + rs.getString("days"));
                area.append("\n---------------------------------------------------------------");
                area.append("\n");
            }
            rs=c.s.executeQuery("select * from tax");
            if(rs.next()) {

                area.append("\n   Cost Per Unit\t:   " + rs.getString("cost_per_unit"));
                area.append("\n   Meter Rent   \t: " + rs.getString("meter_rent"));
                area.append("\n   ServiceCharge\t: " + rs.getString("service_charge"));
                area.append("\n   Service Tax  \t: " + rs.getString("service_tax"));
                area.append("\n   Swacch Bharat Cess\t:   " + rs.getString("swacch_bharat_cess"));
                area.append("\n   Fixed Tax      \t: " + rs.getString("fixed_tax"));
                area.append("\n---------------------------------------------------------------");
                area.append("\n");

            }
            rs = c.s.executeQuery("select * from bill where meter_no='" + meter + "' and month='" + month + "'");
            if (rs.next()) {
                int units = rs.getInt("units");
                int totalBill = rs.getInt("totalbill");
                String rationNumber = rs.getString("rationNumber");
                if (units == 200 && rationNumber.equals("-") ) {
                    area.append("\n   Current Month\t: " + rs.getString("month"));
                    area.append("\n   Units Consumed \t: " + rs.getString("units"));
                    area.append("\n   Total Charges  \t: " + rs.getString("totalbill"));
                    area.append("\n---------------------------------------------------------------");
                    area.append("\n   Total Payable  \t: " + totalBill);
                    area.append("\n");

                }
                else if(units == 200 && !rationNumber.equals("-")){
                    int totalBill1 = totalBill-units;
                    area.append("\n   Current Month\t: " + rs.getString("month"));
                    area.append("\n   Units Consumed \t: " + rs.getString("units"));
                    area.append("\n   Total Charges  \t: " + rs.getString("totalbill"));
                    area.append("\n   Discount         \t: " + units);
                    area.append("\n---------------------------------------------------------------");
                    area.append("\n   Total Payable \t: " + totalBill1);
                    area.append("\n");

                }
                else if (units>200){
                    int extraCharges=4;
                    area.append("\n   Current Month\t: " + rs.getString("month"));
                    area.append("\n   Units Consumed \t: " + rs.getString("units"));
                    area.append("\n   Extra charges      \t: "+extraCharges);
                    area.append("\n   Total Charges  \t: " + rs.getString("totalbill"));
                    area.append("\n---------------------------------------------------------------");
                    area.append("\n   Total Payable  \t: " + (totalBill + extraCharges));
                    area.append("\n");

                }
            }
            }catch(Exception E){
            E.printStackTrace();
        }

    }
    public static void main(String args[]){

    new GenerateBill("");
    }
}
