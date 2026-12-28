
package logistics;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== LOGISTICS MANAGEMENT SYSTEM =====");

            System.out.println("1. Customer Management");
            System.out.println("2. Employee Management");
            System.out.println("3. Warehouse Management");
            System.out.println("4. Shipment Management");
            System.out.println("5. Delivery Management");
            System.out.println("6. Shipment Tracking");
            System.out.println("7. Payment Management");
            System.out.println("8. Exit");

            System.out.print("\nEnter Your Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    CustomerMenu menu1 = new CustomerMenu();
                    menu1.showMenu(sc);
                    break;

                case 2:
                    EmployeeMenu menu2 = new EmployeeMenu();
                    menu2.showMenu(sc);
                    break;

                case 3:
                    WarehouseMenu menu3 = new WarehouseMenu();
                    menu3.showMenu(sc);
                    break;

                case 4:
                    ShipmentMenu menu4 = new ShipmentMenu();
                    menu4.showMenu(sc);
                    break;

                case 5:
                    DeliveryMenu menu5 = new DeliveryMenu();
                    menu5.showMenu(sc);
                    break;

                case 6:
                    ShipmentTrackingMenu menu6 = new ShipmentTrackingMenu();
                    menu6.showMenu(sc);
                    break;

                case 7:
                    PaymentMenu menu7 = new PaymentMenu();
                    menu7.showMenu(sc);
                    break;

                case 8:
                    System.out.println("Logistics Management System Closed!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}
