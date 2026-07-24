import java.util.ArrayList;
import java.util.List;

public class SeatbeltRule implements TrafficRule {

    private static final int FEE = 100;

    @Override
    public List<Violation> check(Observation observation) {
        List<Violation> violations = new ArrayList<>();

        if (!observation.isSeatbeltFastened()) {
            violations.add(new Violation("Seatbelt not fastned", FEE));
        }

        return violations;
    }

    @Override
    public String getRuleName() {
        return "Seatbelt Rule";
    }
}
