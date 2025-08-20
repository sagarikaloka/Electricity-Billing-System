package electricity.billing.system;
import java.sql.*;
import java.sql.DriverManager;
import java.sql.Statement;
public class Conn {
    Connection c;
    Statement s;
    Conn(){
        try{
            c=DriverManager.getConnection("jdbc:mysql://localhost:3306/ebs","root","sandhya@13");
            s=c.createStatement();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
