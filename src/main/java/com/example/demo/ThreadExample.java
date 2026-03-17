 public void startThread() {
     t.start();
     Thread t = new Thread(() -> {
         for (int i = 0; i < 5; i++) {
             System.out.println("Running " + i);
             try {
                 Thread.sleep(1000);
             } catch (InterruptedException e) {
             Thread.currentThread().checkInterrupt();
         }
     });
     t.join();
 }
