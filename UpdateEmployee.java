import java.sql.*;
import java.util.Scanner;

public class UpdateEmployee {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/employee_db",
                    "root",
                    "Smitha@123");

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Salary: ");
            double salary = sc.nextDouble();

            String sql = "UPDATE employee SET salary=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Employee Updated Successfully!");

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