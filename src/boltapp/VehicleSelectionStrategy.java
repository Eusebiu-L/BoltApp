package boltapp;

import java.util.List;

public interface VehicleSelectionStrategy {
    List<Vehicle> selectVehicles(User user, List<Vehicle> vehicles, int tripDistance);
}