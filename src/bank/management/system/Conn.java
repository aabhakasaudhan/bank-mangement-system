package bank.management.system;
//jdbc connectivity have 5 steps register the driver,create connection,create statement,execute query,close connection
import java.sql.*;
public class Conn {
    Connection c;
    Statement s;
    public Conn(){
        try{
            //register the driver
            c=DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem","root","yourpassword");//create connection
            s=c.createStatement();//statement is created
        }

        catch(Exception e){
            System.out.println(e);
        }

    }
}
