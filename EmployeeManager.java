import java.util.ArrayList;
import java.util.List;

public class EmployeeManager {

    private List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee e) {
        employees.add(e);
        System.out.println("Employee added successfully!");
    }

    public void viewAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        for (Employee e : employees) {
            System.out.println("----------------------------------");
            System.out.println("ID: " + e.getId());
            System.out.println("Name: " + e.getName());
            System.out.println("Type: " + e.getType());
            System.out.println("Salary: " + e.calculateSalary());
        }
    }

    public Employee searchEmployee(int id) {
        for (Employee e : employees) {
            if (e.getId() == id)
                return e;
        }
        return null;
    }

    public void deleteEmployee(int id) {
        Employee e = searchEmployee(id);
        if (e != null) {
            employees.remove(e);
            System.out.println("Employee removed.");
        } else {
            System.out.println("Employee not found!");
        }
    }
}
