
package logistics;

import java.util.Scanner;

public class WarehouseMenu {

    // INTEGER INPUT VALIDATION
    private int getIntInput(Scanner sc, String message) {

        while (true) {

            System.out.print(message);

            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                sc.nextLine();
                return value;
            } else {
                System.out.println("Enter Numbers Only!");
                sc.nextLine();
            }
        }
    }

    // TEXT INPUT VALIDATION
    private String getTextInput(Scanner sc, String message) {

        while (true) {

            System.out.print(message);
            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("This Field Cannot Be Empty!");
        }
    }

    // POSITIVE ID VALIDATION
    private int getPositiveId(Scanner sc, String message) {

        while (true) {

            int id = getIntInput(sc, message);

            if (id > 0) {
                return id;
            }

            System.out.println("Warehouse ID Must Be Greater Than Zero!");
        }
    }

    public void showMenu(Scanner sc) {

        WarehouseDAO whdao = new WarehouseDAO();

        int choice;

        do {

            System.out.println("\n===== WAREHOUSE MANAGEMENT =====");
            System.out.println("1. Add Warehouse");
            System.out.println("2. View All Warehouses");
            System.out.println("3. Update Warehouse");
            System.out.println("4. Delete Warehouse");
            System.out.println("5. Back to Main Menu");

            choice = getIntInput(sc, "\nEnter Your Choice: ");

            switch (choice) {

                // 1. ADD WAREHOUSE
                case 1:

                    System.out.println("\n===== ADD WAREHOUSE =====");

                    String name = getTextInput(sc, "Enter Warehouse Name: ");

                    String location = getTextInput(sc, "Enter Location: ");

                    Warehouse wh = new Warehouse(0, name, location);

                    whdao.addWarehouses(wh);

                    break;

                // 2. VIEW ALL WAREHOUSES
                case 2:

                    whdao.viewAllWarehouses();

                    break;

                // 3. UPDATE WAREHOUSE
                case 3:

                    System.out.println("\n===== UPDATE WAREHOUSE =====");

                    int updateId = getPositiveId(sc, "Enter Warehouse ID: ");

                    String newName = getTextInput(sc, "Enter New Warehouse Name: ");

                    String newLocation = getTextInput(sc, "Enter New Location: ");

                    whdao.updateWarehouses(
                            updateId,
                            newName,
                            newLocation
                    );

                    break;

                // 4. DELETE WAREHOUSE
                case 4:

                    System.out.println("\n===== DELETE WAREHOUSE =====");

                    int deleteId = getPositiveId(sc, "Enter Warehouse ID to Delete: ");

                    whdao.deleteWarehouses(deleteId);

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
