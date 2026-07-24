import java.util.List;

public class Fine {

    private final String plateNumber;
    private final String date;
    private final List<Violation> violations;

    public Fine(String plateNumber, String date, List<Violation> violations) {
        this.plateNumber = plateNumber;
        this.date = date;
        this.violations = violations;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public String getDate() {
        return date;
    }

    public List<Violation> getViolations() {
        return violations;
    }

    public double getTotalAmount() {
        double total = 0;
        for (Violation v : violations) {
            total += v.getFee();
        }
        return total;
    }

    public void print() {
        System.out.println("Traffic");
        System.out.println("for car " + plateNumber);
        System.out.println("Total amount: " + (int) getTotalAmount() + " EGP");
        System.out.println("Violations:");
        for (Violation v : violations) {
            System.out.println("- " + v.getDescription() + " : " + (int) v.getFee() + " EGP");
        }
    }
}
