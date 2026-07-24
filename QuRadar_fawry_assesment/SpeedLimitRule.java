public class SpeedLimitRule implements TrafficRule {

    private final CarType carType;
    private final int maxSpeed;
    private final double fee;

    public SpeedLimitRule(CarType carType, int maxSpeed, double fee) {
        this.carType = carType;
        this.maxSpeed = maxSpeed;
        this.fee = fee;
    }

    @Override
    public Violation check(Observation observation) {
        if (observation.getCarType() == carType && observation.getSpeed() > maxSpeed) {
            String description = "speed of " + observation.getSpeed()
                    + " exceeded max allowed " + maxSpeed;
            return new Violation(getName(), description, fee);
        }
        return null;
    }

    @Override
    public String getName() {
        return "Speed limit (" + carType + ")";
    }
}
