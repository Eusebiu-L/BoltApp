package boltapp;

public abstract class Vehicle {
    protected int distance;
    protected boolean busy;

    public int getDistance() { return distance; }
    public boolean isBusy() { return busy; }

    public final void reserve(User user) {
        checkAvailability();
        doReserve(user);
        confirmReservation(user);
    }

    protected void checkAvailability() {
        if (busy) throw new IllegalStateException("Already reserved!");
    }

    protected abstract void doReserve(User user);

    protected void confirmReservation(User user) {
        System.out.println("Reservation confirmed for " + user.getName());
    }
}