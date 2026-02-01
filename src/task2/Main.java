package task2;

public class Main {
    public static void main(String[] args) {
        Config config = new Config("emjwnjbwrbwncicjrj");
        DatabaseService databaseService = new DatabaseService(config);
        LoggingService loggingService = new LoggingService(config);
    }
}
