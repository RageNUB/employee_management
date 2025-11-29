public class FullTimeEmployee implements Employee {
    private int id;
    private String name;
    private double monthlySalary;

    public FullTimeEmployee(int id, String name, double monthlySalary) {
        this.id = id;
        this.name = name;
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }

    @Override
    public String getType() {
        return "Full-Time";
    }

    @Override
    public int getId() { return id; }

    @Override
    public String getName() { return name; }
}
