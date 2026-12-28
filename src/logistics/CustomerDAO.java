
package logistics;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerDAO {

    // 1. INSERT CUSTOMER
    public void addCustomer(Customer customer) {

        String sql = "INSERT INTO customers "
                   + "(customer_name, email, phone, address) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, customer.getCustomerName());
            ps.setString(2, customer.getEmail());
            ps.setString(3, customer.getPhone());
            ps.setString(4, customer.getAddress());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer Added Successfully!");
            }

        } catch (SQLException e) {

            if (e.getErrorCode() == 1062) {
                System.out.println("Email already exists! Use another email.");
            } else {
                System.out.println("Database Error: " + e.getMessage());
            }
        }
    }


    // 2. READ ALL CUSTOMERS
    public void viewAllCustomers() {

        String sql = "SELECT * FROM customers";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("\nCustomer ID: "
                        + rs.getInt("customer_id"));

                System.out.println("Name: "
                        + rs.getString("customer_name"));

                System.out.println("Email: "
                        + rs.getString("email"));

                System.out.println("Phone: "
                        + rs.getString("phone"));

                System.out.println("Address: "
                        + rs.getString("address"));

                System.out.println("-------------------------");
            }

            if (!found) {
                System.out.println("No Customers Found!");
            }

        } catch (SQLException e) {

            System.out.println("Unable to View Customers: "
                    + e.getMessage());
        }
    }


    // 3. UPDATE CUSTOMER
    public void updateCustomer(int customerId, String address, String phone) {

        String sql = "UPDATE customers SET address = ?, phone = ? "
                   + "WHERE customer_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, address);
            ps.setString(2, phone);
            ps.setInt(3, customerId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer Updated Successfully!");
            } else {
                System.out.println("Customer Not Found or No Changes Made!");
            }

        } catch (SQLException e) {

            System.out.println("Unable to Update Customer: "
                    + e.getMessage());
        }
    }


    // 4. DELETE CUSTOMER
    public void deleteCustomer(int customerId) {

        String sql = "DELETE FROM customers WHERE customer_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, customerId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer Deleted Successfully!");
            } else {
                System.out.println("Customer Not Found!");
            }

        } catch (SQLException e) {

            if (e.getErrorCode() == 1451) {
                System.out.println(
                    "Cannot Delete Customer! This Customer has existing Shipments."
                );
            } else {
                System.out.println("Unable to Delete Customer: "
                        + e.getMessage());
            }
        }
    }

}
