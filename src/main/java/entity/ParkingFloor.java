package entity;

import enumpack.VehicleType;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class ParkingFloor {

    private final String id;
    private final Map<String, ParkingSpot> spots = new ConcurrentHashMap<>();

    public ParkingFloor(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public Map<String, ParkingSpot> getSpots() {
        return spots;
    }

    public void addSpot(ParkingSpot spot) {
        spots.put(spot.getId(), spot);
    }

    /**
     * Find an available spot for a vehicle type.
     * Uses tryOccupy() for thread-safety.
     */
    public Optional<ParkingSpot> findAvailableSpot(VehicleType vehicleType) {
        for (ParkingSpot spot : spots.values()) {
            if (spot.getAllowedType() == vehicleType && spot.tryOccupy()) {
                return Optional.of(spot);
            }
        }
        return Optional.empty();
    }

    /**
     * Vacate a spot by its ID
     */
    public void vacateSpot(String spotId) {
        ParkingSpot spot = spots.get(spotId);
        if (spot != null) {
            spot.vacate();
        }
    }
}
