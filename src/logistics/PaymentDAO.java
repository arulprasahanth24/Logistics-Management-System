
package logistics;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PaymentDAO {

    // 1. INSERT PAYMENT

    public void addpayment(Payment payment) {

        String sql = "INSERT INTO payments "
                + "(shipment_id, amount, payment_method, payment_status, payment_date) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, payment.getShipmentId());
            ps.setDouble(2, payment.getAmount());
            ps.setString(3, payment.getPaymentMethod());
            ps.setString(4, payment.getPaymentStatus());
            ps.setDate(5, Date.valueOf(payment.getPaymentDate()));

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Payment Added Successfully!");
            }

        } catch (SQLException e) {

            if (e.getErrorCode() == 1452) {
                System.out.println("Error: Invalid Shipment ID!");
            } else {
                System.out.println("Database Error: " + e.getMessage());
            }

        } catch (IllegalArgumentException e) {

            System.out.println("Invalid Payment Date!");

        }
    }


    // 2. VIEW ALL PAYMENTS

    public void viewAllpayment() {

        String sql = "SELECT * FROM payments";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("\nPayment ID: "
                        + rs.getInt("payment_id"));

                System.out.println("Shipment ID: "
                        + rs.getInt("shipment_id"));

                System.out.println("Amount: "
                        + rs.getDouble("amount"));

                System.out.println("Payment Method: "
                        + rs.getString("payment_method"));

                System.out.println("Payment Status: "
                        + rs.getString("payment_status"));

                System.out.println("Payment Date: "
                        + rs.getDate("payment_date"));

                System.out.println("-----------------------------");
            }

            if (!found) {
                System.out.println("No Payments Found!");
            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());

        }
    }


    // 3. UPDATE PAYMENT

    public void updatepayment(int paymentId, String newStatus) {

        String sql = "UPDATE payments SET payment_status = ? "
                + "WHERE payment_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, newStatus);
            ps.setInt(2, paymentId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Payment Updated Successfully!");
            } else {
                System.out.println("Payment ID Not Found!");
            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());

        }
    }


    // 4. DELETE PAYMENT

    public void deletepayment(int paymentId) {

        String sql = "DELETE FROM payments WHERE payment_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, paymentId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Payment Deleted Successfully!");
            } else {
                System.out.println("Payment ID Not Found!");
            }

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());

        }
    }

}
