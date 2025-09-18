package factory;

import entity.Bike;
import entity.Car;
import entity.Truck;
import entity.Vehicle;
import enumpack.VehicleType;

public class VehicleFactory {
    public static Vehicle create(String number, VehicleType type) {
        return switch (type) {
            case CAR -> new Car(number);
            case BIKE -> new Bike(number);
            case TRUCK -> new Truck(number);
        };
    }
}