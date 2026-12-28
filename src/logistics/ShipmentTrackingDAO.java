
package logistics;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ShipmentTrackingDAO {

    // 1. ADD TRACKING

    public void addtracking(ShipmentTracking tracking) {

        String sql = "INSERT INTO shipment_tracking "
                + "(shipment_id, status, location, remarks) "
                + "VALUES (?, ?, ?, ?)";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, tracking.getShipmentId());
            ps.setString(2, tracking.getStatus());
            ps.setString(3, tracking.getLocation());
            ps.setString(4, tracking.getRemarks());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Tracking Added Successfully!");
            }

        } catch (SQLException e) {

            if (e.getErrorCode() == 1452) {
                System.out.println("Error: Invalid Shipment ID!");
            } else {
                System.out.println("Database Error: " + e.getMessage());
            }
        }
    }


    // 2. READ ALL TRACKING

    public void ViewAlltracking() {

        String sql = "SELECT * FROM shipment_tracking";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("\nTracking ID: "
                        + rs.getInt("tracking_id"));

                System.out.println("Shipment ID: "
                        + rs.getInt("shipment_id"));

                System.out.println("Status: "
                        + rs.getString("status"));

                System.out.println("Location: "
                        + rs.getString("location"));

                System.out.println("Remarks: "
                        + rs.getString("remarks"));

                System.out.println("Updated At: "
                        + rs.getTimestamp("updated_at"));

                System.out.println("-----------------------------");
            }

            if (!found) {
                System.out.println("No Tracking Records Found!");
            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());

        }
    }


    // 3. UPDATE TRACKING

    public void updatetracking(int trackingid, String status,
            String location, String remarks) {

        String sql = "UPDATE shipment_tracking "
                + "SET status = ?, location = ?, remarks = ? "
                + "WHERE tracking_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, status);
            ps.setString(2, location);
            ps.setString(3, remarks);
            ps.setInt(4, trackingid);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Tracking Updated Successfully!");
            } else {
                System.out.println("Tracking Not Found!");
            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());

        }
    }


    // 4. DELETE TRACKING

    public void deletetracking(int trackingid) {

        String sql = "DELETE FROM shipment_tracking "
                + "WHERE tracking_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, trackingid);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Tracking Deleted Successfully!");
            } else {
                System.out.println("Tracking ID Not Found!");
            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());

        }
    }

}
