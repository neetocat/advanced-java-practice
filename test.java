public class test {
    
    public static void main(String[] args) {
        try {
         int result = 10 / 0; // This will throw an ArithmeticException
         System.err.println("Result: " + result);  
        } catch (ArithmeticException e) {
            System.err.println("Error: Division by zero is not allowed.");
        }
    }

    public static int divide(int a, int b) {
        return a / b; // This will throw an ArithmeticException if b is zero
    }
}