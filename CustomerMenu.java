
package logistics;

import java.util.Scanner;

public class CustomerMenu {

    // INTEGER INPUT VALIDATION
    private int getIntInput(Scanner sc, String message) {

        while (true) {

            System.out.print(message);

            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                sc.nextLine();
                return value;
            } else {
                System.out.println("Invalid input! Please enter numbers only.");
                sc.nextLine();
            }
        }
    }

    // NON-EMPTY STRING VALIDATION
    private String getTextInput(Scanner sc, String message) {

        String value;

        while (true) {

            System.out.print(message);
            value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("This field cannot be empty!");
        }
    }

    // EMAIL VALIDATION
    private String getEmailInput(Scanner sc) {

        String email;

        while (true) {

            System.out.print("Enter Email: ");
            email = sc.nextLine().trim();

            if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                return email;
            }

            System.out.println("Invalid email format! Try again.");
        }
    }

    // PHONE VALIDATION
    private String getPhoneInput(Scanner sc) {

        String phone;

        while (true) {

            System.out.print("Enter Phone: ");
            phone = sc.nextLine().trim();

            if (phone.matches("[0-9]{10}")) {
                return phone;
            }

            System.out.println("Phone number must contain exactly 10 digits!");
        }
    }

    // POSITIVE ID VALIDATION
    private int getPositiveId(Scanner sc, String message) {

        int id;

        while (true) {

            id = getIntInput(sc, message);

            if (id > 0) {
                return id;
            }

            System.out.println("ID must be greater than zero!");
        }
    }

    public void showMenu(Scanner sc) {

        CustomerDAO dao = new CustomerDAO();

        int choice;

        do {

            System.out.println("\n===== CUSTOMER MANAGEMENT =====");
            System.out.println("1. Add Customer");
            System.out.println("2. View All Customers");
            System.out.println("3. Update Customer");
            System.out.println("4. Delete Customer");
            System.out.println("5. Back to Main Menu");

            choice = getIntInput(sc, "\nEnter Your Choice: ");

            switch (choice) {

                // 1. ADD CUSTOMER
                case 1:

                    System.out.println("\n===== ADD CUSTOMER =====");

                    String name = getTextInput(sc, "Enter Customer Name: ");

                    String email = getEmailInput(sc);

                    String phone = getPhoneInput(sc);

                    String address = getTextInput(sc, "Enter Address: ");

                    Customer customer = new Customer(
                            0,
                            name,
                            email,
                            phone,
                            address
                    );

                    dao.addCustomer(customer);

                    break;

                // 2. VIEW ALL CUSTOMERS
                case 2:

                    dao.viewAllCustomers();

                    break;

                // 3. UPDATE CUSTOMER
                case 3:

                    System.out.println("\n===== UPDATE CUSTOMER =====");

                    int updateId = getPositiveId(sc, "Enter Customer ID: ");

                    String newAddress = getTextInput(sc, "Enter New Address: ");

                    String newphone = getPhoneInput(sc);

                    dao.updateCustomer(
                            updateId,
                            newAddress,
                            newphone
                    );

                    break;

                // 4. DELETE CUSTOMER
                case 4:

                    System.out.println("\n===== DELETE CUSTOMER =====");

                    int deleteId = getPositiveId(sc, "Enter Customer ID to Delete: ");

                    dao.deleteCustomer(deleteId);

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
