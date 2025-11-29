public class InternEmployee implements Employee {
    private int id;
    private String name;
    private double stipend;

    public InternEmployee(int id, String name, double stipend) {
        this.id = id;
        this.name = name;
        this.stipend = stipend;
    }

    @Override
    public double calculateSalary() {
        return stipend;
    }

    @Override
    public String getType() {
        return "Intern";
    }

    @Override
    public int getId() { return id; }

    @Override
    public String getName() { return name; }
}
