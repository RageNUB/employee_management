public class ContractEmployee implements Employee {
    private int id;
    private String name;
    private double contractAmount;

    public ContractEmployee(int id, String name, double contractAmount) {
        this.id = id;
        this.name = name;
        this.contractAmount = contractAmount;
    }

    @Override
    public double calculateSalary() {
        return contractAmount;
    }

    @Override
    public String getType() {
        return "Contract";
    }

    @Override
    public int getId() { return id; }

    @Override
    public String getName() { return name; }
}
