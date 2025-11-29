import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final EmployeeManager manager = new EmployeeManager();


    public static int getIntInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("❌ Invalid number! Try again.");
                scanner.nextLine();
            }
        }
    }

    public static double getDoubleInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                return scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("❌ Invalid decimal number! Try again.");
                scanner.nextLine();
            }
        }
    }

    public static String getStringInput(String message) {
        System.out.print(message);
        return scanner.next();
    }

    public static void addEmployee() {
        System.out.println("\n=== ADD EMPLOYEE ===");

        int id = getIntInput("Enter ID: ");
        String name = getStringInput("Enter Name: ");

        String type = getStringInput("Enter Type (FULLTIME / PARTTIME / INTERN / CONTRACT): ");

        double param1 = 0;
        int param2 = 0;

        if (type.equalsIgnoreCase("FULLTIME")) {
            param1 = getDoubleInput("Enter Monthly Salary: ");
        }
        else if (type.equalsIgnoreCase("PARTTIME")) {
            param1 = getDoubleInput("Enter Hourly Rate: ");
            param2 = getIntInput("Enter Hours Worked: ");
        }
        else if (type.equalsIgnoreCase("INTERN")) {
            param1 = getDoubleInput("Enter Stipend: ");
        }
        else if (type.equalsIgnoreCase("CONTRACT")) {
            param1 = getDoubleInput("Enter Contract Amount: ");
        }
        else {
            System.out.println("❌ Invalid employee type! Returning to menu.");
            return;
        }

        Employee e = EmployeeFactory.createEmployee(type, id, name, param1, param2);

        if (e != null) {
            manager.addEmployee(e);
        }
    }

    public static void viewEmployees() {
        System.out.println("\n=== VIEW ALL EMPLOYEES ===");
        manager.viewAllEmployees();
    }

    public static void searchEmployee() {
        System.out.println("\n=== SEARCH EMPLOYEE ===");

        int id = getIntInput("Enter ID: ");

        Employee e = manager.searchEmployee(id);

        if (e != null) {
            System.out.println("Employee Found:");
            System.out.println("ID: " + e.getId());
            System.out.println("Name: " + e.getName());
            System.out.println("Type: " + e.getType());
            System.out.println("Salary: " + e.calculateSalary());
        } else {
            System.out.println("❌ Employee not found!");
        }
    }

    public static void deleteEmployee() {
        System.out.println("\n=== DELETE EMPLOYEE ===");

        int id = getIntInput("Enter ID to delete: ");

        manager.deleteEmployee(id);
    }


    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");

            int choice = getIntInput("Choose option: ");

            if (choice == 1) {
                addEmployee();
            }
            else if (choice == 2) {
                viewEmployees();
            }
            else if (choice == 3) {
                searchEmployee();
            }
            else if (choice == 4) {
                deleteEmployee();
            }
            else if (choice == 5) {
                System.out.println("Exiting System...");
                break;
            }
            else {
                System.out.println("❌ Invalid choice! Try again.");
            }
        }
    }
}
