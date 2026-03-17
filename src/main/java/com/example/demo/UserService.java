 public void processUser(String userId) {
     if (userId == null) {
         throw new IllegalArgumentException("userId cannot be null");
     }
     if (userId.length() > 5) {
         System.out.println("Valid user");
     }
     String name = getUserName(userId);
     if (name == null) {
         throw new IllegalArgumentException("User name retrieval failed");
     }
     System.out.println("User name: " + name.toUpperCase());
 }
 public String getUserName(String userId) {
     if (userId == null) {
         throw new IllegalArgumentException("userId cannot be null");
     }
     if (userId.equals("admin")) {
         return "Administrator";
     }
     return null;
 }
