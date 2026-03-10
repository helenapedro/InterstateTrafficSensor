package kafka;

public class OwnerSpeedRecord {
    private String licencePlate;
    private double speed;
    private OwnerInfo ownerInfo;

    public OwnerSpeedRecord() {
    }

    public OwnerSpeedRecord(String licencePlate, double speed, OwnerInfo ownerInfo) {
        this.licencePlate = licencePlate;
        this.speed = speed;
        this.ownerInfo = ownerInfo;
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

    public OwnerInfo getOwnerInfo() {
        return ownerInfo;
    }

    public void setOwnerInfo(OwnerInfo ownerInfo) {
        this.ownerInfo = ownerInfo;
    }
}
