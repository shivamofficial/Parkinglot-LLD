package entity;

import enumpack.VehicleType;

public class Truck extends Vehicle {
    public Truck(String licenseNumber) {
        super(licenseNumber);
    }

    @Override
    public VehicleType getType() {
        return VehicleType.TRUCK;
    }
}
