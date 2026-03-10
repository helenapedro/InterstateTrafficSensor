package kafka;

public class SpeedingRecord {
    private String licencePlate;
    private double speed;

    public SpeedingRecord() {
    }

    public SpeedingRecord(String licencePlate, double speed) {
        this.licencePlate = licencePlate;
        this.speed = speed;
    }

    public String getLicencePlate() {
        return licencePlate;
    }

    public void setLicencePlate(String licencePlate) {
        this.licencePlate = licencePlate;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }
}
