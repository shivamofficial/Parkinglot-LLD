package entity;

import enumpack.VehicleType;

public class Vehicle {
    private String licenseNumber;
    private VehicleType type;

    public Vehicle(String licenseNumber) {
        this.licenseNumber = licenseNumber;
        this.type = type;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public VehicleType getType() {
        return type;
    }
}
