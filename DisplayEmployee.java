import java.sql.*;

public class DisplayEmployee {

    public static void main(String[] args) {

        try {

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/employee_db",
                    "root",
                    "Smitha@123");

            String sql = "SELECT * FROM employee";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("------ Employee Details ------");

            while (rs.next()) {

                System.out.println("ID : " + rs.getInt("id"));
                System.out.println("Name : " + rs.getString("name"));
                System.out.println("Salary : " + rs.getDouble("salary"));
                System.out.println("-----------------------------");

            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}