package entity;

import enumpack.VehicleType;

public class Bike extends Vehicle {
    public Bike(String licenseNumber) {
        super(licenseNumber);
    }

    @Override
    public VehicleType getType() {
        return VehicleType.BIKE;
    }
}
