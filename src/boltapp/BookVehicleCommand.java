package boltapp;

public class BookVehicleCommand implements Command {
    private BoltFacade facade;
    private User user;
    private Vehicle vehicle;

    public BookVehicleCommand(BoltFacade facade, User user, Vehicle vehicle) {
        this.facade = facade;
        this.user = user;
        this.vehicle = vehicle;
    }

    @Override
    public void execute() {
        facade.book(user, vehicle);
    }
}