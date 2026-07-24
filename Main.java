import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Radar radar = new Radar();

        // register the rules we currently have
        // to add a new rule later, just make a class that implements TrafficRule
        // and add it here, no need to touch Radar.java
        radar.addRule(new SpeedRule());
        radar.addRule(new SeatbeltRule());

        // sample observations coming from the physical radar
        Observation obs1 = new Observation("ABC1234", "2024-05-01", "Private", 94, false);
        Observation obs2 = new Observation("XYZ777", "2024-05-01", "Truck", 55, true);
        Observation obs3 = new Observation("BUS001", "2024-05-02", "Bus", 90, false);
        Observation obs4 = new Observation("PRV555", "2024-05-02", "Private", 70, true);

        radar.processObservation(obs1);
        radar.processObservation(obs2);
        radar.processObservation(obs3);
        radar.processObservation(obs4);

        System.out.println("---- Fines ----");
        for (TrafficFine fine : radar.getAllFines()) {
            fine.printFine();
            System.out.println();
        }

        System.out.println("---- All fines (plate + total amount) ----");
        for (TrafficFine fine : radar.getAllFines()) {
            System.out.println(fine.getPlateNumber() + " -> " + fine.getTotalAmount() + " EGP");
        }

        System.out.println();
        System.out.println("---- Violated rules count ----");
        Map<String, Integer> counts = radar.getViolatedRulesCount();
        for (String ruleName : counts.keySet()) {
            System.out.println(ruleName + " : " + counts.get(ruleName));
        }
    }
}
