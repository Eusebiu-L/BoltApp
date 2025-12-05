package boltapp;

public class FileDataSource implements DataSource {
    private StringBuilder storage = new StringBuilder();

    @Override
    public void writeData(String data) {
        storage.append(data).append("\n");
    }

    @Override
    public String readData() {
        return storage.toString();
    }
}