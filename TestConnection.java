import java.sql.Connection;
import java.sql.DriverManager;

public class TestConnection {

    public static void main(String[] args) {

        try {

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/employee_db",
                "root",
              "Smitha@123"
            );

            System.out.println("✅ Connected to MySQL Successfully!");

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }
}