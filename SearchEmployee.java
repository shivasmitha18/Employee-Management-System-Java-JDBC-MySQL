import java.sql.*;
import java.util.Scanner;

public class SearchEmployee {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/employee_db",
                    "root",
                    "Smitha@123");

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            String sql = "SELECT * FROM employee WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Employee Found");
                System.out.println("ID : " + rs.getInt("id"));
                System.out.println("Name : " + rs.getString("name"));
                System.out.println("Salary : " + rs.getDouble("salary"));

            } else {

                System.out.println("Employee Not Found");

            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        sc.close();

    }

}