
package logistics;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class PaymentMenu {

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

    // AMOUNT VALIDATION
    public double getAmountInput(Scanner sc) {

        while (true) {

            System.out.print("Enter Amount: ");

            if (sc.hasNextDouble()) {

                double amount = sc.nextDouble();
                sc.nextLine();

                if (Double.isFinite(amount) && amount > 0) {
                    return amount;
                } else {
                    System.out.println("Amount must be greater than zero!");
                }

            } else {
                System.out.println("Invalid Amount! Enter numbers only.");
                sc.nextLine();
            }
        }
    }

    // DATE VALIDATION
    public String getDateInput(Scanner sc, String message) {

        while (true) {

            String date = getTextInput(sc, message);

            try {
                LocalDate.parse(date);
                return date;
            } catch (DateTimeParseException e) {
                System.out.println("Invalid Date! Use YYYY-MM-DD format.");
            }
        }
    }

    public void showMenu(Scanner sc) {

        PaymentDAO paydao = new PaymentDAO();

        int choice;

        do {

            System.out.println("\n===== PAYMENT MANAGEMENT =====");
            System.out.println("1. Add Payment");
            System.out.println("2. View All Payments");
            System.out.println("3. Update Payment");
            System.out.println("4. Delete Payment");
            System.out.println("5. Back to Main Menu");

            choice = getIntInput(sc, "\nEnter Your Choice: ");

            switch (choice) {

                // 1. ADD PAYMENT
                case 1:

                    int shipmentId =
                            getPositiveId(sc, "Enter Shipment ID: ");

                    double amount = getAmountInput(sc);

                    String paymentMethod =
                            getTextInput(sc, "Enter Payment Method: ");

                    String paymentStatus =
                            getTextInput(sc, "Enter Payment Status: ");

                    String paymentDate =
                            getDateInput(sc, "Enter Payment Date (YYYY-MM-DD): ");

                    Payment payment = new Payment(
                            0,
                            shipmentId,
                            amount,
                            paymentMethod,
                            paymentStatus,
                            paymentDate
                    );

                    paydao.addpayment(payment);

                    break;

                // 2. VIEW ALL PAYMENTS
                case 2:

                    paydao.viewAllpayment();

                    break;

                // 3. UPDATE PAYMENT
                case 3:

                    int paymentId =
                            getPositiveId(sc, "Enter Payment ID: ");

                    String newStatus =
                            getTextInput(sc, "Enter New Payment Status: ");

                    paydao.updatepayment(paymentId, newStatus);

                    break;

                // 4. DELETE PAYMENT
                case 4:

                    int deleteId =
                            getPositiveId(sc, "Enter Payment ID to Delete: ");

                    paydao.deletepayment(deleteId);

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
