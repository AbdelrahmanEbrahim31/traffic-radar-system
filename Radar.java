import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Radar {

    private List<TrafficRule> rules;
    private List<TrafficFine> fines;
    private Map<String, Integer> violatedRulesCount;

    public Radar() {
        rules = new ArrayList<>();
        fines = new ArrayList<>();
        violatedRulesCount = new HashMap<>();
    }

    // new rules get plugged in here, Radar itself does not change
    public void addRule(TrafficRule rule) {
        rules.add(rule);
    }

    public void processObservation(Observation observation) {
        List<Violation> allViolations = new ArrayList<>();

        for (TrafficRule rule : rules) {
            List<Violation> result = rule.check(observation);

            if (!result.isEmpty()) {
                allViolations.addAll(result);

                int currentCount = violatedRulesCount.getOrDefault(rule.getRuleName(), 0);
                violatedRulesCount.put(rule.getRuleName(), currentCount + 1);
            }
        }

        if (!allViolations.isEmpty()) {
            TrafficFine fine = new TrafficFine(observation.getPlateNumber(), allViolations);
            fines.add(fine);
        }
    }

    public List<TrafficFine> getAllFines() {
        return fines;
    }

    public Map<String, Integer> getViolatedRulesCount() {
        return violatedRulesCount;
    }
}
