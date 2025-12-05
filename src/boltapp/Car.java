package boltapp;

public class Car extends Vehicle {
    public Car(int distance) {
        this.distance = distance;
    }

    @Override
    protected void doReserve(User user) {
        busy = true;
        System.out.println("Car reserved for " + user.getName());
    }

    @Override
    public String toString() {
        return "Car@" + distance + "km";
    }
}