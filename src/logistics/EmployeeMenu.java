
package logistics;

import java.util.Scanner;

public class EmployeeMenu {

    // INTEGER INPUT VALIDATION
    private int getIntInput(Scanner sc, String message) {

        while (true) {

            System.out.print(message);

            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                sc.nextLine();
                return value;
            } else {
                System.out.println("Please enter numbers only!");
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

            System.out.println("This field cannot be empty!");
        }
    }

    // EMAIL VALIDATION
    private String getEmailInput(Scanner sc) {

        while (true) {

            System.out.print("Enter Email: ");
            String email = sc.nextLine().trim();

            if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                return email;
            }

            System.out.println("Invalid Email Format!");
        }
    }

    // PHONE VALIDATION
    private String getPhoneInput(Scanner sc) {

        while (true) {

            System.out.print("Enter Phone: ");
            String phone = sc.nextLine().trim();

            if (phone.matches("[0-9]{10}")) {
                return phone;
            }

            System.out.println("Phone must contain exactly 10 digits!");
        }
    }

    // SALARY VALIDATION
    private double getSalaryInput(Scanner sc, String message) {

        while (true) {

            System.out.print(message);

            if (sc.hasNextDouble()) {

                double salary = sc.nextDouble();
                sc.nextLine();

                if (Double.isFinite(salary) && salary >= 0) {
                    return salary;
                }

                System.out.println("Salary cannot be negative!");

            } else {

                System.out.println("Invalid Salary! Enter numbers only.");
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

            System.out.println("Employee ID must be greater than zero!");
        }
    }

    public void showMenu(Scanner sc) {

        EmployeeDAO empdao = new EmployeeDAO();

        int choice;

        do {

            System.out.println("\n===== EMPLOYEE MANAGEMENT =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Back to Main Menu");

            choice = getIntInput(sc, "\nEnter Your Choice: ");

            switch (choice) {

                // 1. ADD EMPLOYEE
                case 1:

                    System.out.println("\n===== ADD EMPLOYEE =====");

                    String name = getTextInput(sc, "Enter Employee Name: ");

                    String email = getEmailInput(sc);

                    String phone = getPhoneInput(sc);

                    String role = getTextInput(sc, "Enter Role: ");

                    double salary = getSalaryInput(sc, "Enter Salary: ");

                    Employee employee = new Employee(
                            0, name, email, phone, role, salary
                    );

                    empdao.addEmployee(employee);

                    break;

                // 2. VIEW ALL EMPLOYEES
                case 2:

                    empdao.viewAllEmployees();

                    break;

                // 3. UPDATE EMPLOYEE
                case 3:

                    System.out.println("\n===== UPDATE EMPLOYEE =====");

                    int updateId = getPositiveId(sc, "Enter Employee ID: ");

                    String newrole = getTextInput(sc, "Enter New Role: ");

                    double newsalary = getSalaryInput(sc, "Enter New Salary: ");

                    empdao.updateEmployee(updateId, newrole, newsalary);

                    break;

                // 4. DELETE EMPLOYEE
                case 4:

                    System.out.println("\n===== DELETE EMPLOYEE =====");

                    int deleteId = getPositiveId(sc, "Enter Employee ID to Delete: ");

                    empdao.deleteEmployee(deleteId);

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
