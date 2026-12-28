
package logistics;

import java.util.Scanner;

public class ShipmentTrackingMenu {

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

    // OPTIONAL REMARKS
    public String getRemarksInput(Scanner sc) {

        System.out.print("Enter Remarks (Optional): ");
        return sc.nextLine().trim();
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

    public void showMenu(Scanner sc) {

        ShipmentTrackingDAO trackdao = new ShipmentTrackingDAO();

        int choice;

        do {

            System.out.println("\n===== SHIPMENT TRACKING =====");
            System.out.println("1. Add Tracking");
            System.out.println("2. View All Tracking");
            System.out.println("3. Update Tracking");
            System.out.println("4. Delete Tracking");
            System.out.println("5. Back to Main Menu");

            choice = getIntInput(sc, "\nEnter Your Choice: ");

            switch (choice) {

                // 1. ADD TRACKING
                case 1:

                    int shipmentId =
                            getPositiveId(sc, "Enter Shipment ID: ");

                    String status =
                            getTextInput(sc, "Enter Status: ");

                    String location =
                            getTextInput(sc, "Enter Location: ");

                    String remarks = getRemarksInput(sc);

                    ShipmentTracking tracking = new ShipmentTracking(
                            0,
                            shipmentId,
                            status,
                            location,
                            remarks,
                            null
                    );

                    trackdao.addtracking(tracking);

                    break;

                // 2. VIEW ALL TRACKING
                case 2:

                    trackdao.ViewAlltracking();

                    break;

                // 3. UPDATE TRACKING
                case 3:

                    int trackingId =
                            getPositiveId(sc, "Enter Tracking ID: ");

                    String newStatus =
                            getTextInput(sc, "Enter New Status: ");

                    String newLocation =
                            getTextInput(sc, "Enter New Location: ");

                    String newRemarks = getRemarksInput(sc);

                    trackdao.updatetracking(
                            trackingId,
                            newStatus,
                            newLocation,
                            newRemarks
                    );

                    break;

                // 4. DELETE TRACKING
                case 4:

                    int deleteId =
                            getPositiveId(sc, "Enter Tracking ID to Delete: ");

                    trackdao.deletetracking(deleteId);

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
