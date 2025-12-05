package boltapp;

public class EncryptionDecorator implements DataSource {
    private DataSource wrappee;

    public EncryptionDecorator(DataSource source) {
        this.wrappee = source;
    }

    @Override
    public void writeData(String data) {
        wrappee.writeData("[encrypted]" + data);
    }

    @Override
    public String readData() {
        return wrappee.readData().replace("[encrypted]", "");
    }
}
