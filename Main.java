
import java.util.Scanner;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {

    public static void main(String[] args) {

       
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
	    System.out.println("3.Search Employee");
	    System.out.println("4.Update employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Sort Employees by Salary");
	    System.out.println("7. Highest Salary Employee");
	    System.out.println("8. Lowest Salary Employee");
            System.out.println("9. Search Employee by Name");
	   System.out.println("10.Search Employee by Salary");
            System.out.println("11. Sort Employees by Salary (Descending)");
          System.out.println("12.Average salary");
	   System.out.println("13.Count Total Employees");
           System.out.println("14.exit");
            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                  case 1:

    System.out.print("Enter Employee ID: ");
    int id = sc.nextInt();

    System.out.print("Enter Employee Name: ");
    String name = sc.next();

    System.out.print("Enter Employee Salary: ");
    double salary = sc.nextDouble();
   try {

    Connection con = DBConnection.getConnection();

    String sql = "INSERT INTO employee(id,name,salary) VALUES(?,?,?)";

    PreparedStatement ps = con.prepareStatement(sql);

    ps.setInt(1, id);
    ps.setString(2, name);
    ps.setDouble(3, salary);

    ps.executeUpdate();

    System.out.println("Employee Added Successfully!");

    con.close();

} catch (Exception e) {

    e.printStackTrace();

}
    
       break;
case 2:

try {

    Connection con = DBConnection.getConnection();

    Statement st = con.createStatement();

    ResultSet rs = st.executeQuery("SELECT * FROM employee");

    System.out.println("\n------ Employee Details ------");

    while (rs.next()) {

        System.out.println("ID : " + rs.getInt("id"));
        System.out.println("Name : " + rs.getString("name"));
        System.out.println("Salary : " + rs.getDouble("salary"));
        System.out.println("----------------------------");

    }

    con.close();

} catch (Exception e) {

    e.printStackTrace();

}

break;
  case 3:

System.out.print("Enter Employee ID to Search: ");

int searchId = sc.nextInt();

try {

    Connection con = DBConnection.getConnection();

    String sql = "SELECT * FROM employee WHERE id=?";

    PreparedStatement ps = con.prepareStatement(sql);

    ps.setInt(1, searchId);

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

break;              
case 4:

System.out.print("Enter Employee ID: ");

int updateId = sc.nextInt();

System.out.print("Enter New Salary: ");

double newSalary = sc.nextDouble();

try {

    Connection con = DBConnection.getConnection();

    String sql = "UPDATE employee SET salary=? WHERE id=?";

    PreparedStatement ps = con.prepareStatement(sql);

    ps.setDouble(1, newSalary);

    ps.setInt(2, updateId);

    int rows = ps.executeUpdate();

    if(rows>0)

        System.out.println("Employee Updated Successfully!");

    else

        System.out.println("Employee Not Found");

    con.close();

} catch(Exception e){

    e.printStackTrace();

}

break;
case 5:

System.out.print("Enter Employee ID: ");

int deleteId = sc.nextInt();

try{

    Connection con = DBConnection.getConnection();

    String sql="DELETE FROM employee WHERE id=?";

    PreparedStatement ps=con.prepareStatement(sql);

    ps.setInt(1,deleteId);

    int rows=ps.executeUpdate();

    if(rows>0)

        System.out.println("Employee Deleted Successfully!");

    else

        System.out.println("Employee Not Found");

    con.close();

}catch(Exception e){

    e.printStackTrace();

}

break;
case 6:

try {

    Connection con = DBConnection.getConnection();

    Statement st = con.createStatement();

    ResultSet rs = st.executeQuery("SELECT * FROM employee ORDER BY salary ASC");

    while(rs.next()){

        System.out.println(rs.getInt("id")+" "
                +rs.getString("name")+" "
                +rs.getDouble("salary"));

    }

    con.close();

}catch(Exception e){

    e.printStackTrace();

}

break;
case 7:

try {

    Connection con = DBConnection.getConnection();

    String sql = "SELECT * FROM employee ORDER BY salary DESC LIMIT 1";

    PreparedStatement ps = con.prepareStatement(sql);

    ResultSet rs = ps.executeQuery();

    if (rs.next()) {

        System.out.println("Highest Salary Employee");

        System.out.println("ID : " + rs.getInt("id"));
        System.out.println("Name : " + rs.getString("name"));
        System.out.println("Salary : " + rs.getDouble("salary"));

    }

    con.close();

} catch (Exception e) {

    e.printStackTrace();

}

break;
case 8:

try {

    Connection con = DBConnection.getConnection();

    String sql = "SELECT * FROM employee ORDER BY salary ASC LIMIT 1";

    PreparedStatement ps = con.prepareStatement(sql);

    ResultSet rs = ps.executeQuery();

    if (rs.next()) {

        System.out.println("Lowest Salary Employee");

        System.out.println("ID : " + rs.getInt("id"));
        System.out.println("Name : " + rs.getString("name"));
        System.out.println("Salary : " + rs.getDouble("salary"));

    }

    con.close();

} catch (Exception e) {

    e.printStackTrace();

}

break;
case 9:

System.out.print("Enter Employee Name: ");
String searchName = sc.next();

try {

    Connection con = DBConnection.getConnection();

    String sql = "SELECT * FROM employee WHERE name=?";

    PreparedStatement ps = con.prepareStatement(sql);

    ps.setString(1, searchName);

    ResultSet rs = ps.executeQuery();

    boolean found = false;

    while (rs.next()) {

        found = true;

        System.out.println("ID : " + rs.getInt("id"));
        System.out.println("Name : " + rs.getString("name"));
        System.out.println("Salary : " + rs.getDouble("salary"));
        System.out.println("----------------------------");

    }

    if (!found) {

        System.out.println("Employee Not Found");

    }

    con.close();

} catch (Exception e) {

    e.printStackTrace();

}

break;
case 10:

System.out.print("Enter Salary: ");
double searchSalary = sc.nextDouble();

try {

    Connection con = DBConnection.getConnection();

    String sql = "SELECT * FROM employee WHERE salary=?";

    PreparedStatement ps = con.prepareStatement(sql);

    ps.setDouble(1, searchSalary);

    ResultSet rs = ps.executeQuery();

    boolean found = false;

    while (rs.next()) {

        found = true;

        System.out.println("ID : " + rs.getInt("id"));
        System.out.println("Name : " + rs.getString("name"));
        System.out.println("Salary : " + rs.getDouble("salary"));
        System.out.println("----------------------------");

    }

    if (!found) {

        System.out.println("Employee Not Found");

    }

    con.close();

} catch (Exception e) {

    e.printStackTrace();

}

break;
case 11:

try {

    Connection con = DBConnection.getConnection();

    String sql = "SELECT * FROM employee ORDER BY salary DESC";

    PreparedStatement ps = con.prepareStatement(sql);

    ResultSet rs = ps.executeQuery();

    System.out.println("\nEmployees Sorted by Salary (Descending)");

    while (rs.next()) {

        System.out.println("ID : " + rs.getInt("id"));
        System.out.println("Name : " + rs.getString("name"));
        System.out.println("Salary : " + rs.getDouble("salary"));
        System.out.println("----------------------------");

    }

    con.close();

} catch (Exception e) {

    e.printStackTrace();

}

break;
case 12:

try {

    Connection con = DBConnection.getConnection();

    String sql = "SELECT AVG(salary) FROM employee";

    PreparedStatement ps = con.prepareStatement(sql);

    ResultSet rs = ps.executeQuery();

    if (rs.next()) {

        System.out.println("Average Salary : " + rs.getDouble(1));

    }

    con.close();

} catch (Exception e) {

    e.printStackTrace();

}

break;
case 13:

try {

    Connection con = DBConnection.getConnection();

    String sql = "SELECT COUNT(*) FROM employee";

    PreparedStatement ps = con.prepareStatement(sql);

    ResultSet rs = ps.executeQuery();

    if (rs.next()) {

        System.out.println("Total Employees : " + rs.getInt(1));

    }

    con.close();

} catch (Exception e) {

    e.printStackTrace();

}

break;
case 14:

    System.out.println("Thank You!");
    sc.close();
    return;
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}


