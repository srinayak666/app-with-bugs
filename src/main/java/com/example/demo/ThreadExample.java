 Thread t = new Thread(() -> {
 Thread.sleep(1000L);  // Prevent Integer overflow
 catch (InterruptedException e) {
     Thread.currentThread().interrupt();
 } catch (Exception e) {
     Thread.currentThread().interrupt();
 }
