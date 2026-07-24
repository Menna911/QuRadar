import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class QuRadar {

    private final List<TrafficRule> rules = new ArrayList<>();
    private final List<Fine> issuedFines = new ArrayList<>();
    private final Map<String, Integer> violatedRuleCount = new LinkedHashMap<>();

    public void addRule(TrafficRule rule) {
        rules.add(rule);
    }

    public Fine processObservation(Observation observation) {
        List<Violation> violations = new ArrayList<>();

        for (TrafficRule rule : rules) {
            Violation violation = rule.check(observation);
            if (violation != null) {
                violations.add(violation);
                violatedRuleCount.merge(violation.getRuleName(), 1, Integer::sum);
            }
        }

        if (violations.isEmpty()) {
            return null;
        }

        Fine fine = new Fine(observation.getPlateNumber(), observation.getDate(), violations);
        issuedFines.add(fine);
        return fine;
    }

    public Map<String, Double> getAllPossibleFines() {
        Map<String, Double> result = new LinkedHashMap<>();
        for (Fine fine : issuedFines) {
            result.merge(fine.getPlateNumber(), fine.getTotalAmount(), Double::sum);
        }
        return result;
    }

    public Map<String, Integer> getAllViolatedRulesWithCount() {
        return violatedRuleCount;
    }

    public List<Fine> getIssuedFines() {
        return issuedFines;
    }
}
