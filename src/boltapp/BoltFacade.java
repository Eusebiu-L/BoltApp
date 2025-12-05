    package boltapp;

import java.util.List;

public class BoltFacade {
    private Mediator mediator;
    private VehicleSelectionStrategy strategy;

    public BoltFacade(Mediator mediator) {
        this.mediator = mediator;
    }

    public void setStrategy(VehicleSelectionStrategy strategy) {
        this.strategy = strategy;
    }

    public void requestRide(User user, List<Vehicle> vehicles, int tripDistance) {
        List<Vehicle> options = strategy.selectVehicles(user, vehicles, tripDistance);
        System.out.println("Options for " + user.getName() + ": " + options);
    }

    public void book(User user, Vehicle vehicle) {
        mediator.bookVehicle(user, vehicle);
    }
}