package boltapp;

public class Scooter extends Vehicle {
    private int rangeKm;

    public Scooter(int rangeKm, int distance) {
        this.rangeKm = rangeKm;
        this.distance = distance;
    }

    public int getRangeKm() { return rangeKm; }

    @Override
    protected void doReserve(User user) {
        busy = true;
        System.out.println("Scooter reserved for " + user.getName() + " with range " + rangeKm + "km");
    }

    @Override
    public String toString() {
        return "Scooter@" + distance + "km, range=" + rangeKm + "km";
    }
}