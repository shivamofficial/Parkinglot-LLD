package com.parking.demo;

import enumpack.VehicleType;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import services.ParkingLot;
import entity.ParkingFloor;
import entity.ParkingSpot;
import entity.Vehicle;
import factory.VehicleFactory;
import enumpack.PaymentMode;

import java.time.LocalDateTime;

@SpringBootApplication
public class ParkingALotApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ParkingALotApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// Get singleton ParkingLot instance
		ParkingLot parkingLot = ParkingLot.getInstance();

		// Create and add a floor with spots
		ParkingFloor floor1 = new ParkingFloor("F1");
		floor1.addSpot(new ParkingSpot("S1", VehicleType.CAR));
		floor1.addSpot(new ParkingSpot("S2", VehicleType.BIKE));
		floor1.addSpot(new ParkingSpot("S3", VehicleType.TRUCK));
		parkingLot.addFloor(floor1);

		// Park a Car
		Vehicle car = VehicleFactory.create("MH12AB1234", VehicleType.CAR);
		LocalDateTime entryTime = LocalDateTime.now().minusHours(2); // parked 2 hours ago
		var carTicket = parkingLot.parkVehicle(car, entryTime);

		// Park a Bike
		Vehicle bike = VehicleFactory.create("DL10XY9999", VehicleType.BIKE);
		LocalDateTime bikeEntry = LocalDateTime.now().minusHours(1); // parked 1 hour ago
		var bikeTicket = parkingLot.parkVehicle(bike, bikeEntry);

		// Print parking lot status
		System.out.println("\n--- Parking Lot Status ---");
		parkingLot.printStatus();

		// Unpark vehicles and pay
		System.out.println("\n--- Unparking Vehicles ---");
		if (carTicket != null) {
			parkingLot.unparkVehicle(carTicket.getTicketId(), LocalDateTime.now(), PaymentMode.UPI);
		}
		if (bikeTicket != null) {
			parkingLot.unparkVehicle(bikeTicket.getTicketId(), LocalDateTime.now(), PaymentMode.CASH);
		}

		// Print status after unparking
		System.out.println("\n--- Parking Lot Status After Exit ---");
		parkingLot.printStatus();
	}
}
