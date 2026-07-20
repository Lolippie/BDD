package dojo.hooks;

public class DatabaseConnection {

    private boolean connected = false;

    public void connect() {
        connected = true;
        System.out.println("Database connected");
    }

    public void cleanDatabase() {
        if (!connected) {
            System.out.println("Cannot clean database: not connected");
            return;
        }
        System.out.println("Database cleaned");
    }

    public void disconnect() {
        if (!connected) {
            System.out.println("Already disconnected");
            return;
        }
        connected = false;
        System.out.println("Database disconnected");
    }
}