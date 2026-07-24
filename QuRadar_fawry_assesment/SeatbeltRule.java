public class SeatbeltRule implements TrafficRule {

    private final double fee;

    public SeatbeltRule(double fee) {
        this.fee = fee;
    }

    @Override
    public Violation check(Observation observation) {
        if (!observation.isSeatbeltFastened()) {
            return new Violation(getName(), "Seatbelt not fastned", fee);
        }
        return null;
    }

    @Override
    public String getName() {
        return "Seatbelt";
    }
}
