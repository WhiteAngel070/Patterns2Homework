package task2;

public class LoggingService {
    public Config config;

    public LoggingService(Config config) {
        this.config = config;
    }

    public void log(String message) {
        String connectionString = config.connectionString;
        // Логика записи лога в базу данных
    }
}