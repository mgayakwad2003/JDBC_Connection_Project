import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
    public class Task2 {
        public static void main(String args[]){
            String oracleDriver="oracle.jdbc.driver.OracleDriver";
            String oracleUrl="jdbc:oracle:thin:@localhost:1521:xe";
            String userName="SYSTEM";
            String password="manu24";

            String query="select * from students";

            try {
                //Step 1-------> //1.Register Driver
                Class.forName(oracleDriver);
                //2.Connection Establish
                Connection con = DriverManager.getConnection(oracleUrl, userName, password);
                System.out.println("Connection Successfully....");

                //Step 2-------> create Statements
                Statement stmt =con.createStatement();

                //Step 3-------->Execute Query
                ResultSet rs=stmt.executeQuery(query);

                //Step 4-------->Iterate ResultSet
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    int age = rs.getInt("age");

                    System.out.println("Students_id:" + id + ",  Student_Name: " + name + ",  Student_age: " + age);

                }
                rs.close();
                stmt.close();
                con.close();
            }catch (Exception e){
                e.printStackTrace();
            }

        }
    }


