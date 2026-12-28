
package logistics;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.time.LocalDate;

public class ShipmentDAO {

    // 1. INSERT SHIPMENT

    public void addShipment(Shipment shipment) {

        String sql = "INSERT INTO shipments "
                + "(tracking_number, customer_id, warehouse_id, "
                + "source_address, destination_address, "
                + "shipment_date, delivery_status, shipping_charge) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, shipment.getTrackingNumber());

            ps.setInt(2, shipment.getCustomerId());

            ps.setInt(3, shipment.getWarehouseId());

            ps.setString(4, shipment.getSourceAddress());

            ps.setString(5, shipment.getDestinationAddress());

            ps.setDate(6, Date.valueOf(
                    LocalDate.parse(shipment.getShipmentDate())));

            ps.setString(7, shipment.getDeliveryStatus());

            ps.setDouble(8, shipment.getShippingCharge());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Shipment Added Successfully!");
            }

        } catch (SQLException e) {

            if (e.getErrorCode() == 1062) {
                System.out.println("Error: Tracking Number already exists!");
            }
            else if (e.getErrorCode() == 1452) {
                System.out.println("Error: Invalid Customer ID or Warehouse ID!");
            }
            else {
                System.out.println("Database Error: " + e.getMessage());
            }

        } catch (IllegalArgumentException e) {

            System.out.println("Invalid Shipment Date!");

        }
    }


    // 2. READ ALL SHIPMENTS

    public void ViewAllshipments() {

        String sql = "SELECT * FROM shipments";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("\nShipment ID: "
                        + rs.getInt("shipment_id"));

                System.out.println("Tracking Number: "
                        + rs.getString("tracking_number"));

                System.out.println("Customer ID: "
                        + rs.getInt("customer_id"));

                System.out.println("Warehouse ID: "
                        + rs.getObject("warehouse_id"));

                System.out.println("Source: "
                        + rs.getString("source_address"));

                System.out.println("Destination: "
                        + rs.getString("destination_address"));

                System.out.println("Date: "
                        + rs.getDate("shipment_date"));

                System.out.println("Status: "
                        + rs.getString("delivery_status"));

                System.out.println("Charge: "
                        + rs.getDouble("shipping_charge"));

                System.out.println("-----------------------------");
            }

            if (!found) {
                System.out.println("No Shipments Found!");
            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());

        }
    }


    // 3. UPDATE SHIPMENT

    public void updateshipment(String status, int shipmentId) {

        String sql = "UPDATE shipments SET delivery_status = ? "
                + "WHERE shipment_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);

            ps.setInt(2, shipmentId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Shipment Updated Successfully!");
            }
            else {
                System.out.println("Shipment Not Found!");
            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());

        }
    }


    // 4. DELETE SHIPMENT

    public void deleteShipment(int shipmentId) {

        String sql = "DELETE FROM shipments WHERE shipment_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, shipmentId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Shipment Deleted Successfully!");
            }
            else {
                System.out.println("Shipment Not Found!");
            }

        } catch (SQLException e) {

            if (e.getErrorCode() == 1451) {
                System.out.println(
                    "Cannot Delete Shipment! It is linked to Delivery, Tracking or Payment records."
                );
            }
            else {
                System.out.println("Database Error: " + e.getMessage());
            }

        }
    }

}
