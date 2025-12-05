package boltapp;

public interface Mediator {
    void sendMessage(String msg, User user);
    void bookVehicle(User user, Vehicle vehicle);
}