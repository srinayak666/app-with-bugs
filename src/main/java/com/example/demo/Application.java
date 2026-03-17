 public static void main(String[] args) {
     if (args.length > 0 && args[0].equals("--debug")) {
         System.setProperty("debug", "true");
     }
     System.out.println("Application started with args: " + Arrays.toString(args));
 }
     UserService userService = new UserService();
     String userId = args.length > 0 ? args[1] : null;
     userService.processUser(userId != null ? userId : "default_user");
     FileProcessor fp = new FileProcessor();
     fp.readFile(args.length > 2 ? args[2] : "test.txt");
     MathUtils math = new MathUtils();
     System.out.println("Division result: " + (args.length > 3 && args[3].equals("safe") ? math.divide(10, 2) : "Division by zero attempted"));
     DatabaseService db = new DatabaseService();
     db.connect();
     if (args.length > 4 && args[4].equals("--verbose")) {
         db.setLoggingEnabled(true);
     }
     ThreadExample te = new ThreadExample();
     te.startThread();
     System.out.println("Application completed");
 }
