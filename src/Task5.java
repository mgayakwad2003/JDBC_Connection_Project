import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

    public class Task5 {
        public static void main(String args[]){
            String oracleDriver="oracle.jdbc.driver.OracleDriver";
            String oracleUrl="jdbc:oracle:thin:@localhost:1521:xe";
            String userName="SYSTEM";
            String password="manu24";

            Scanner sc=new Scanner(System.in);
            System.out.println("Enter ID to delete Record: ");
            int id=sc.nextInt();
            try{
                String query="delete from students where id=?";
                //1.Register Driver
                Class.forName(oracleDriver);
                //2.Establish Connection
                Connection con= DriverManager.getConnection(oracleUrl,userName,password);
                //3.statements
                PreparedStatement del=con.prepareStatement(query);
                del.setInt(1,id);
                //4.Execute Query
                int cout=del.executeUpdate();
                System.out.println(cout+ "Record Deleted ");
                sc.close();
                con.close();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }