
package logistics;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class ShipmentMenu {

    // INTEGER INPUT VALIDATION
    private int getIntInput(Scanner sc, String message) {

        while (true) {
            System.out.print(message);

            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                sc.nextLine();
                return value;
            } else {
                System.out.println("Invalid input! Enter numbers only.");
                sc.nextLine();
            }
        }
    }

    // POSITIVE ID VALIDATION
    private int getPositiveId(Scanner sc, String message) {

        while (true) {
            int id = getIntInput(sc, message);

            if (id > 0) {
                return id;
            }

            System.out.println("ID must be greater than zero!");
        }
    }

    // EMPTY TEXT VALIDATION
    private String getTextInput(Scanner sc, String message) {

        while (true) {
            System.out.print(message);
            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("This field cannot be empty!");
        }
    }

    // DATE VALIDATION
    private String getDateInput(Scanner sc, String message) {

        while (true) {
            System.out.print(message);
            String date = sc.nextLine().trim();

            try {
                LocalDate.parse(date);
                return date;
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date! Enter date in YYYY-MM-DD format.");
            }
        }
    }

    // SHIPPING CHARGE VALIDATION
    private double getChargeInput(Scanner sc, String message) {

        while (true) {
            System.out.print(message);

            if (sc.hasNextDouble()) {
                double charge = sc.nextDouble();
                sc.nextLine();

                if (Double.isFinite(charge) && charge >= 0) {
                    return charge;
                }

                System.out.println("Shipping charge cannot be negative!");
            } else {
                System.out.println("Invalid input! Enter a valid amount.");
                sc.nextLine();
            }
        }
    }

    public void showMenu(Scanner sc) {

        ShipmentDAO shipdao = new ShipmentDAO();

        int choice;

        do {

            System.out.println("\n===== SHIPMENT MANAGEMENT =====");
            System.out.println("1. Add Shipment");
            System.out.println("2. View All Shipments");
            System.out.println("3. Update Shipment");
            System.out.println("4. Delete Shipment");
            System.out.println("5. Back to Main Menu");

            choice = getIntInput(sc, "\nEnter Your Choice: ");

            switch (choice) {

                // 1. ADD SHIPMENT
                case 1:

                    System.out.println("\n===== ADD SHIPMENT =====");

                    String trackingNumber = getTextInput(
                            sc, "Enter Tracking Number: ");

                    int customerId = getPositiveId(
                            sc, "Enter Customer ID: ");

                    int warehouseId = getPositiveId(
                            sc, "Enter Warehouse ID: ");

                    String source = getTextInput(
                            sc, "Enter Source Address: ");

                    String destination = getTextInput(
                            sc, "Enter Destination Address: ");

                    String date = getDateInput(
                            sc, "Enter Shipment Date (YYYY-MM-DD): ");

                    String status = getTextInput(
                            sc, "Enter Delivery Status: ");

                    double charge = getChargeInput(
                            sc, "Enter Shipping Charge: ");

                    Shipment shipment = new Shipment(
                            0,
                            trackingNumber,
                            customerId,
                            warehouseId,
                            source,
                            destination,
                            date,
                            status,
                            charge
                    );

                    shipdao.addShipment(shipment);

                    break;

                // 2. VIEW ALL SHIPMENTS
                case 2:

                    shipdao.ViewAllshipments();

                    break;

                // 3. UPDATE SHIPMENT
                case 3:

                    System.out.println("\n===== UPDATE SHIPMENT =====");

                    int shipmentId = getPositiveId(
                            sc, "Enter Shipment ID: ");

                    String newStatus = getTextInput(
                            sc, "Enter New Delivery Status: ");

                    shipdao.updateshipment(newStatus, shipmentId);

                    break;

                // 4. DELETE SHIPMENT
                case 4:

                    System.out.println("\n===== DELETE SHIPMENT =====");

                    int deleteId = getPositiveId(
                            sc, "Enter Shipment ID to Delete: ");

                    shipdao.deleteShipment(deleteId);

                    break;

                // 5. BACK TO MAIN MENU
                case 5:

                    System.out.println("Returning to Main Menu...");

                    break;

                default:

                    System.out.println("Invalid Choice! Select 1 to 5.");

            }

        } while (choice != 5);

    }
}
