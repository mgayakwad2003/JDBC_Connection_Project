import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

    public class Task4 {
        public static void main(String args[]){
            String oracleDriver="oracle.jdbc.driver.OracleDriver";
            String oracleUrl="jdbc:oracle:thin:@localhost:1521:xe";
            String userName="SYSTEM";
            String password="manu24";

            try{
                //1.Register Driver
                Class.forName(oracleDriver);
                //2.Connection Establish
                Connection con= DriverManager.getConnection(oracleUrl,userName,password);
                System.out.println("Connection Successfully....");
                Scanner sc=new Scanner(System.in);
                System.out.println("Enter Id to update marks: ");
                int id=sc.nextInt();
                System.out.println("Enter Marks to update database");
                int Newmarks=sc.nextInt();
                sc.close();
                String query="UPDATE Students set marks= " + Newmarks + " where id= " +id;

                //3.statement
                PreparedStatement updt=con.prepareStatement(query);
                int cout= updt.executeUpdate();
                System.out.println(cout+"Record updated");

                con.close();

            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }

