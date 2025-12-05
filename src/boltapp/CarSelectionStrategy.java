package boltapp;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class CarSelectionStrategy implements VehicleSelectionStrategy {
    @Override
    public List<Vehicle> selectVehicles(User user, List<Vehicle> vehicles, int tripDistance) {
        return vehicles.stream()
                .filter(v -> v instanceof Car && !v.isBusy())
                .sorted(Comparator.comparingInt(v -> Math.abs(v.getDistance() - user.getLocation())))
                .limit(3)
                .collect(Collectors.toList());
    }
}