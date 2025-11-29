public class EmployeeFactory {

    public static Employee createEmployee(
            String type,
            int id,
            String name,
            double param1,
            int param2
    ) {
        type = type.toUpperCase();

        if (type.equalsIgnoreCase("FULLTIME")) {
            return new FullTimeEmployee(id, name, param1);
        }
        else if (type.equalsIgnoreCase("PARTTIME")) {
            return new PartTimeEmployee(id, name, param1, param2);
        }
        else if (type.equalsIgnoreCase("INTERN")) {
            return new InternEmployee(id, name, param1);
        }
        else if (type.equalsIgnoreCase("CONTRACT")) {
            return new ContractEmployee(id, name, param1);
        }
        else {
            System.out.println("Invalid employee type!");
            return null;
        }
    }
}
