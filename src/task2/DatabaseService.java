package task2;

public class DatabaseService {
    public Config config;

    public DatabaseService(Config config) {
        this.config = config;
    }

    public void connect() {
        String connectionString = config.connectionString;
        // Логика подключения к базе данных
    }
}
