import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SpeedRule implements TrafficRule {

    private static final int FEE = 300;

    // max speed allowed per vehicle type
    private Map<String, Integer> maxSpeeds;

    public SpeedRule() {
        maxSpeeds = new HashMap<>();
        maxSpeeds.put("Truck", 60);
        maxSpeeds.put("Private", 80);
        maxSpeeds.put("Bus", 70);
    }

    @Override
    public List<Violation> check(Observation observation) {
        List<Violation> violations = new ArrayList<>();

        // if vehicle type is not in the map, just use 100 as a default limit
        int maxAllowed = maxSpeeds.getOrDefault(observation.getVehicleType(), 100);

        if (observation.getSpeed() > maxAllowed) {
            String description = "speed of " + observation.getSpeed() + " exceeded max allowed " + maxAllowed;
            violations.add(new Violation(description, FEE));
        }

        return violations;
    }

    @Override
    public String getRuleName() {
        return "Speed Rule";
    }
}
