import java.util.List;

// Any rule the radar should check must implement this.
// This way we can add new rules later without changing the Radar class.
public interface TrafficRule {

    // checks the observation and returns the violations found (empty list if none)
    List<Violation> check(Observation observation);

    // name of the rule, used when counting how many times each rule was broken
    String getRuleName();
}
