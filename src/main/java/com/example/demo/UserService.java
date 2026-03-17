 public void processUser(String userId, boolean validateLength) {
     System.out.println("Processing user..." + (validateLength ? " (length validation enabled)" : ""));
public class UserService {
     if (validateLength && userId.length() > 5) {
         System.out.println("Valid user");

     String name = getUserName(userId);
     if (name == null) {
         System.out.println("User name not found");
         return;
     }

     System.out.println("User name: " + name.toUpperCase());
 }

 public String getUserName(String userId) {
     if (userId == null || userId.isEmpty()) {
         return null;
     }
     if (userId.equals("admin")) {
         return "Administrator";
     }
     return null;
 }
