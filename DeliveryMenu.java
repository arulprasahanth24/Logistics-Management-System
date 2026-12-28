
package logistics;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class DeliveryMenu {

    // INTEGER INPUT VALIDATION
    public int getIntInput(Scanner sc, String message) {

        while (true) {

            System.out.print(message);

            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                sc.nextLine();
                return value;
            } else {
                System.out.println("Invalid Input! Enter numbers only.");
                sc.nextLine();
            }
        }
    }

    // TEXT INPUT VALIDATION
    public String getTextInput(Scanner sc, String message) {

        while (true) {

            System.out.print(message);
            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            } else {
                System.out.println("Input cannot be empty!");
            }
        }
    }

    // POSITIVE ID VALIDATION
    public int getPositiveId(Scanner sc, String message) {

        while (true) {

            int id = getIntInput(sc, message);

            if (id > 0) {
                return id;
            } else {
                System.out.println("ID must be greater than zero!");
            }
        }
    }

    // DATE VALIDATION
    public LocalDate getDateInput(Scanner sc, String message) {

        while (true) {

            String date = getTextInput(sc, message);

            try {
                return LocalDate.parse(date);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid Date! Use YYYY-MM-DD format.");
            }
        }
    }

    public void showMenu(Scanner sc) {

        DeliveryDAO deldao = new DeliveryDAO();

        int choice;

        do {

            System.out.println("\n===== DELIVERY MANAGEMENT =====");
            System.out.println("1. Add Delivery");
            System.out.println("2. View All Deliveries");
            System.out.println("3. Update Delivery");
            System.out.println("4. Delete Delivery");
            System.out.println("5. Back to Main Menu");

            choice = getIntInput(sc, "\nEnter Your Choice: ");

            switch (choice) {

                // 1. ADD DELIVERY
                case 1:

                    int shipmentId =
                            getPositiveId(sc, "Enter Shipment ID: ");

                    int employeeId =
                            getPositiveId(sc, "Enter Employee ID: ");

                    LocalDate assigned =
                            getDateInput(sc, "Enter Assigned Date (YYYY-MM-DD): ");

                    LocalDate deliveryDate =
                            getDateInput(sc, "Enter Delivery Date (YYYY-MM-DD): ");

                    while (deliveryDate.isBefore(assigned)) {

                        System.out.println(
                                "Delivery Date cannot be before Assigned Date!"
                        );

                        deliveryDate = getDateInput(
                                sc, "Enter Delivery Date again (YYYY-MM-DD): "
                        );
                    }

                    String assignedDate = assigned.toString();
                    String deliveryDateString = deliveryDate.toString();

                    String deliveryStatus =
                            getTextInput(sc, "Enter Delivery Status: ");

                    Delivery delivery = new Delivery(
                            0,
                            shipmentId,
                            employeeId,
                            assignedDate,
                            deliveryDateString,
                            deliveryStatus
                    );

                    deldao.addDelivery(delivery);

                    break;

                // 2. VIEW ALL DELIVERIES
                case 2:

                    deldao.viewAllDeliveries();

                    break;

                // 3. UPDATE DELIVERY
                case 3:

                    int deliveryId =
                            getPositiveId(sc, "Enter Delivery ID: ");

                    String newStatus =
                            getTextInput(sc, "Enter New Delivery Status: ");

                    deldao.updateDelivery(deliveryId, newStatus);

                    break;

                // 4. DELETE DELIVERY
                case 4:

                    int deleteId =
                            getPositiveId(sc, "Enter Delivery ID to Delete: ");

                    deldao.deleteDelivery(deleteId);

                    break;

                // 5. BACK TO MAIN MENU
                case 5:

                    System.out.println("Returning to Main Menu...");

                    break;

                default:

                    System.out.println("Invalid Choice!");

            }

        } while (choice != 5);

    }
}
