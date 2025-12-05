package boltapp;

public class ChatMediator implements Mediator {
    private DataSource messageStore;

    public ChatMediator(DataSource store) {
        this.messageStore = store;
    }

    @Override
    public void sendMessage(String msg, User user) {
        messageStore.writeData(user.getName() + ": " + msg);
    }

    @Override
    public void bookVehicle(User user, Vehicle vehicle) {
        vehicle.reserve(user);
        sendMessage("Vehicle booked: " + vehicle, user);
    }
}