package boltapp;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ScooterSelectionStrategy implements VehicleSelectionStrategy {
    @Override
    public List<Vehicle> selectVehicles(User user, List<Vehicle> vehicles, int tripDistance) {
        return vehicles.stream()
                .filter(v -> v instanceof Scooter && !v.isBusy())
                .filter(v -> ((Scooter)v).getRangeKm() >= tripDistance * 0.5)
                .sorted(Comparator.comparingInt(v -> Math.abs(v.getDistance() - user.getLocation())))
                .limit(3)
                .collect(Collectors.toList());
    }
}