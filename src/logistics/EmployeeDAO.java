
package logistics;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeDAO {

    // 1. INSERT EMPLOYEE

    public void addEmployee(Employee employee) {

        String sql = "INSERT INTO employees "
                   + "(employee_name, email, phone, role, salary) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, employee.getEmployeeName());
            ps.setString(2, employee.getEmail());
            ps.setString(3, employee.getPhone());
            ps.setString(4, employee.getRole());
            ps.setDouble(5, employee.getSalary());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Employee Added Successfully!");
            }

        } catch (SQLException e) {

            if (e.getErrorCode() == 1062) {

                System.out.println("Email Already Exists! Use Another Email.");

            } else {

                System.out.println("Database Error: " + e.getMessage());
            }
        }
    }


    // 2. READ ALL EMPLOYEES

    public void viewAllEmployees() {

        String sql = "SELECT * FROM employees";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("\nEmployee ID: "
                        + rs.getInt("employee_id"));

                System.out.println("Employee Name: "
                        + rs.getString("employee_name"));

                System.out.println("Email: "
                        + rs.getString("email"));

                System.out.println("Phone: "
                        + rs.getString("phone"));

                System.out.println("Role: "
                        + rs.getString("role"));

                System.out.println("Salary: "
                        + rs.getDouble("salary"));

                System.out.println("--------------------------------");
            }

            if (!found) {
                System.out.println("No Employees Found!");
            }

        } catch (SQLException e) {

            System.out.println("Unable to View Employees: "
                    + e.getMessage());
        }
    }


    // 3. UPDATE EMPLOYEE

    public void updateEmployee(int employeeid, String role, double salary) {

        String sql = "UPDATE employees SET role = ?, salary = ? "
                   + "WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, role);
            ps.setDouble(2, salary);
            ps.setInt(3, employeeid);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Employee Updated Successfully!");

            } else {

                System.out.println("Employee Not Found or No Changes Made!");
            }

        } catch (SQLException e) {

            System.out.println("Unable to Update Employee: "
                    + e.getMessage());
        }
    }


    // 4. DELETE EMPLOYEE

    public void deleteEmployee(int employeeid) {

        String sql = "DELETE FROM employees WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeid);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Employee Deleted Successfully!");

            } else {

                System.out.println("Employee Not Found!");
            }

        } catch (SQLException e) {

            if (e.getErrorCode() == 1451) {

                System.out.println(
                    "Cannot Delete Employee! This Employee has Assigned Deliveries."
                );

            } else {

                System.out.println("Unable to Delete Employee: "
                        + e.getMessage());
            }
        }
    }

}
