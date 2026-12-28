
package logistics;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class WarehouseDAO {

    // 1. ADD WAREHOUSE

    public void addWarehouses(Warehouse warehouse) {

        String sql = "INSERT INTO warehouses "
                   + "(warehouse_name, location) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, warehouse.getWarehousename());
            ps.setString(2, warehouse.getLocation());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Warehouse Added Successfully!");
            }

        } catch (SQLException e) {

            System.out.println("Unable to Add Warehouse: "
                    + e.getMessage());
        }
    }


    // 2. VIEW ALL WAREHOUSES

    public void viewAllWarehouses() {

        String sql = "SELECT * FROM warehouses";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("\nWarehouse ID: "
                        + rs.getInt("warehouse_id"));

                System.out.println("Name: "
                        + rs.getString("warehouse_name"));

                System.out.println("Location: "
                        + rs.getString("location"));

                System.out.println("----------------------");
            }

            if (!found) {
                System.out.println("No Warehouses Found!");
            }

        } catch (SQLException e) {

            System.out.println("Unable to View Warehouses: "
                    + e.getMessage());
        }
    }


    // 3. UPDATE WAREHOUSE

    public void updateWarehouses(
            int warehouseid,
            String warehouse_name,
            String location) {

        String sql = "UPDATE warehouses SET warehouse_name = ?, "
                   + "location = ? WHERE warehouse_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, warehouse_name);
            ps.setString(2, location);
            ps.setInt(3, warehouseid);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Warehouse Updated Successfully!");

            } else {

                System.out.println("Warehouse Not Found or No Changes Made!");
            }

        } catch (SQLException e) {

            System.out.println("Unable to Update Warehouse: "
                    + e.getMessage());
        }
    }


    // 4. DELETE WAREHOUSE

    public void deleteWarehouses(int warehouseid) {

        String sql = "DELETE FROM warehouses WHERE warehouse_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, warehouseid);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Warehouse Deleted Successfully!");

            } else {

                System.out.println("Warehouse Not Found!");
            }

        } catch (SQLException e) {

            if (e.getErrorCode() == 1451) {

                System.out.println(
                    "Cannot Delete Warehouse! This Warehouse is Linked to Existing Shipments."
                );

            } else {

                System.out.println("Unable to Delete Warehouse: "
                        + e.getMessage());
            }
        }
    }

}
