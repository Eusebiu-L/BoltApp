package boltapp;

import java.util.Arrays;
import java.util.List;

public class BoltApp {
    public static void main(String[] args) {
        DataSource store = new EncryptionDecorator(new FileDataSource());
        Mediator mediator = new ChatMediator(store);
        BoltFacade facade = new BoltFacade(mediator);

        User user = new User("Sebyu", 50);
        List<Vehicle> vehicles = Arrays.asList(
                new Car(45), new Car(60),
                new Scooter(2, 48), new Scooter(5, 52)
        );

        facade.setStrategy(new CarSelectionStrategy());
        facade.requestRide(user, vehicles, 10);

        facade.setStrategy(new ScooterSelectionStrategy());
        facade.requestRide(user, vehicles, 3);

        Command bookCmd = new BookVehicleCommand(facade, user, vehicles.get(2));
        bookCmd.execute();

        System.out.println("Offline messages:\n" + store.readData());
    }
}