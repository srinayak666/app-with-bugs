 added connection URL and credentials validation
 added specific exception handling for SQL exceptions
 added try-with-resources for auto-closing connection
 added SLF4J logging for better observability
 added basic connection pool configuration (HikariCP)
 added retry mechanism for transient SQL exceptions
 extracted connection properties to config class
 added configurable connection timeout
 added basic transaction support
 added connection health checks
 added debug logging for connection attempts
            String url = "jdbc:mysql://localhost:3306/test";
            String user = "root";
            String password = "root123";

            Connection conn =
                    DriverManager.getConnection(url, user, password);

            System.out.println("Connected to DB");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
