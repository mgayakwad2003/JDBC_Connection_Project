import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

    public class Task3 {
        public static void main(String args[]){
            String oracleDriver="oracle.jdbc.driver.OracleDriver";
            String oracleUrl="jdbc:oracle:thin:@localhost:1521:xe";
            String userName="SYSTEM";
            String password="manu24";
            String query="Insert into students values(?,?,?)";

            try {
                //1.Register Driver
                Class.forName(oracleDriver);
                //2.Connection Establish
                Connection con = DriverManager.getConnection(oracleUrl, userName, password);
                System.out.println("Connection Successfully....");

                Scanner sc=new Scanner(System.in);
                System.out.println("Enter ID to insert in DataBase");
                int id=sc.nextInt();
                System.out.println("Enter Name to insert in Database");
                String name=sc.next();
                System.out.println("Enter Age to insert in DataBase");
                String age=sc.next();
                sc.close();

                //3.statements
                PreparedStatement inst=con.prepareStatement(query);
                inst.setInt(1,id);
                inst.setString(2,name);
                inst.setString(3,age);

                int count=inst.executeUpdate();
                System.out.println(count+": Record Inserted");
                con.close();
            }catch (Exception e){
                e.printStackTrace();
            }

        }
    }

