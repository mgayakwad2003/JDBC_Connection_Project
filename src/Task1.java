import java.sql.Connection;
import java.sql.DriverManager;

import java.sql.Driver;
public class Task1 {
    public static void main(String[] args) {
        String oracleDriver="oracle.jdbc.driver.OracleDriver";
        String oracleUrl="jdbc:oracle:thin:@localhost:1521:xe";
        String userName="SYSTEM";
        String password="manu24";

        try{
            //1.Register Driver
            Class.forName(oracleDriver);
            //2.Connection Establish
            Connection con=DriverManager.getConnection(oracleUrl,userName,password);
            System.out.println("Connection Successfully....");
            //5.Close Connection
            con.close();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

}