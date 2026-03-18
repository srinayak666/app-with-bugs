import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;

public class UserService {
    private static final String DB_CONFIG_PROPERTY = "db.config";
    private static final String DB_URL_ENV = "DB_URL";
    private static final String DB_USER_ENV = "DB_USER";
    private static final String DB_PASSWORD_ENV = "DB_PASSWORD";

    private final Properties dbConfig;

    public UserService() {
        dbConfig = loadConfig();
    }

    private Properties loadConfig() {
        Properties config = new Properties();
        try (InputStream input = getClass().getClassLoader().getResourceAsStream(DB_CONFIG_PROPERTY)) {
            if (input == null) {
                throw new RuntimeException("Configuration file not found: " + DB_CONFIG_PROPERTY);
            }
            config.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load configuration", e);
        }
        return config;
    }

    public void processUser(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be null or empty");
        }

        String name = getUserName(userId);
        if (name == null) {
            throw new IllegalArgumentException("User name not found for user ID: " + userId);
        }

        System.out.println("User name: " + name.toUpperCase());
    }

    public String getUserName(String userId) {
        if (userId.equals("admin")) {
            return "Administrator";
        }
        return null;
    }
}