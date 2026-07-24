// Represents one reading coming from the physical radar
public class Observation {
    private String plateNumber;
    private String date;
    private String vehicleType;
    private int speed;
    private boolean seatbeltFastened;

    public Observation(String plateNumber, String date, String vehicleType, int speed, boolean seatbeltFastened) {
        this.plateNumber = plateNumber;
        this.date = date;
        this.vehicleType = vehicleType;
        this.speed = speed;
        this.seatbeltFastened = seatbeltFastened;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public String getDate() {
        return date;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public int getSpeed() {
        return speed;
    }

    public boolean isSeatbeltFastened() {
        return seatbeltFastened;
    }
}
