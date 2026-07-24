import java.util.Map;

public class Main {

    public static void main(String[] args) {

        QuRadar radar = new QuRadar();

        radar.addRule(new SpeedLimitRule(CarType.TRUCK, 60, 300));
        radar.addRule(new SpeedLimitRule(CarType.PRIVATE, 80, 300));
        radar.addRule(new SpeedLimitRule(CarType.BUS, 70, 300));
        radar.addRule(new SeatbeltRule(100));

        radar.addRule(new SpeedLimitRule(CarType.MOTORCYCLE, 50, 250));

        Observation o1 = new Observation("ABC1234", "2026-07-24", CarType.PRIVATE, 94, false);
        Observation o2 = new Observation("XYZ777", "2026-07-24", CarType.TRUCK, 55, true);
        Observation o3 = new Observation("CAR999", "2026-07-24", CarType.BUS, 85, true);
        Observation o4 = new Observation("ABC1234", "2026-07-25", CarType.PRIVATE, 60, false);

        for (Observation o : new Observation[]{o1, o2, o3, o4}) {
            Fine fine = radar.processObservation(o);
            if (fine != null) {
                fine.print();
                System.out.println();
            }
        }

        System.out.println("---- All fines (plate -> total) ----");
        for (Map.Entry<String, Double> entry : radar.getAllPossibleFines().entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue().intValue() + " EGP");
        }

        System.out.println();
        System.out.println("---- Violated rules count ----");
        for (Map.Entry<String, Integer> entry : radar.getAllViolatedRulesWithCount().entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
