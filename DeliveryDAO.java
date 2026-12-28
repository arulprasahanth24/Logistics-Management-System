
package logistics;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DeliveryDAO {

    // 1. ADD DELIVERY

    public void addDelivery(Delivery delivery) {

        String sql = "INSERT INTO deliveries "
                + "(shipment_id, employee_id, assigned_date, delivery_date, delivery_status) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, delivery.getShipmentId());
            ps.setInt(2, delivery.getEmployeeId());
            ps.setString(3, delivery.getAssignedDate());
            ps.setString(4, delivery.getDeliveryDate());
            ps.setString(5, delivery.getDeliveryStatus());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Delivery Added Successfully!");
            }

        } catch (SQLException e) {

            if (e.getErrorCode() == 1452) {

                System.out.println(
                    "Error: Invalid Shipment ID or Employee ID!"
                );

            } else {
                System.out.println("Database Error: " + e.getMessage());
            }
        }
    }


    // 2. VIEW ALL DELIVERIES

    public void viewAllDeliveries() {

        String sql = "SELECT * FROM deliveries";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("\nDelivery ID: "
                        + rs.getInt("delivery_id"));

                System.out.println("Shipment ID: "
                        + rs.getInt("shipment_id"));

                System.out.println("Employee ID: "
                        + rs.getInt("employee_id"));

                System.out.println("Assigned Date: "
                        + rs.getString("assigned_date"));

                System.out.println("Delivery Date: "
                        + rs.getString("delivery_date"));

                System.out.println("Delivery Status: "
                        + rs.getString("delivery_status"));

                System.out.println("-----------------------------");
            }

            if (!found) {
                System.out.println("No Deliveries Found!");
            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());

        }
    }


    // 3. UPDATE DELIVERY

    public void updateDelivery(int deliveryId, String status) {

        String sql = "UPDATE deliveries SET delivery_status = ? "
                + "WHERE delivery_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, status);
            ps.setInt(2, deliveryId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Delivery Updated Successfully!");
            } else {
                System.out.println("Delivery ID Not Found!");
            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());

        }
    }


    // 4. DELETE DELIVERY

    public void deleteDelivery(int deliveryId) {

        String sql = "DELETE FROM deliveries WHERE delivery_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, deliveryId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Delivery Deleted Successfully!");
            } else {
                System.out.println("Delivery ID Not Found!");
            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());

        }
    }

}
