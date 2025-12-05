package boltapp;

public class User {
    private String name;
    private int location;

    public User(String name, int location) {
        this.name = name;
        this.location = location;
    }

    public String getName() { return name; }
    public int getLocation() { return location; }
}