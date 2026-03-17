 public double divide(int a, int b) {
     if (b == 0) throw new IllegalArgumentException("Division by zero");
     return (double) a / b;
 }
 public long factorial(int n) {
     if (n < 0) throw new IllegalArgumentException("Factorial of negative number");
     if (n > 20) throw new IllegalArgumentException("Factorial exceeds Integer.MAX_VALUE");
     int result = 1;
     for (int i = 1; i <= n; i++) {
         result *= i;
     }
     return result;
 }
