package entity;

import enumpack.VehicleType;

public class Car extends Vehicle {
    public Car(String licenseNumber) {
        super(licenseNumber);
    }

    @Override
    public VehicleType getType() {
        return VehicleType.CAR;
    }
}
