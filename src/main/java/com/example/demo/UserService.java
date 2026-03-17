import java.util.Properties;
import java.io.InputStream;

public class UserService {
    private static final String DB_URL = System.getenv("DB_URL");
    private static final String DB_USER = System.getenv("DB_USER");
    private static final String DB_PASSWORD = System.getenv("DB_PASSWORD");

    public void processUser(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be null or empty");
        }

        String name = getUserName(userId);
        if (name == null) {
            throw new IllegalArgumentException("User name retrieval failed");
        }

        System.out.println("Processing user...");
        if (userId.length() > 5) {
            System.out.println("Valid user");
        }

        System.out.println("User name: " + name.toUpperCase());
    }

    public String getUserName(String userId) {
        if (userId == null) {
            return null;
        }

        if (userId.equals("admin")) {
            return "Administrator";
        }

        return null;
    }
}