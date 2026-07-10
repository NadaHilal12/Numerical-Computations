import java.util.Scanner;

public class FalsePositionEpsilon {

    // Define the function f(x)
    public static double f(double x) {
        return Math.sinh(x+2)+Math.exp(x-1)-(3*x);
        //return (x * x * x) + (4 * x * x) - 10;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== False Position Method ===");

        // User inputs a, b, and epsilon
        System.out.print("Enter a (Lower Bound): ");
        double a = input.nextDouble();

        System.out.print("Enter b (Upper Bound): ");
        double b = input.nextDouble();

        System.out.print("Enter tolerance epsilon (e.g., 0.0001): ");
        double epsilon = input.nextDouble();
        
        // Check for valid interval
        if (f(a) * f(b) >= 0) {
            System.out.println("Error: f(a) and f(b) must have opposite signs.");
            return;
        }

        double c = 0; 
        int i = 1;    // Iteration counter

        // Print Header with ALL Results
        System.out.println("\nIter    a         b         c         f(a)      f(b)      f(c)");
        System.out.println("--------------------------------------------------------------------");

        // Loop using while(true). The loop stops when the break condition is met.
        while (true) {

            // Safety check: Avoid division by zero
            if ((f(b) - f(a)) == 0) {
                System.out.println("Error: Division by zero.");
                break;
            }

            // Formula
            c = (a * f(b) - b * f(a)) / (f(b) - f(a));

            // Print ALL data for this iteration 
            System.out.println(i + "       " + a + "    " + b + "    " + c + "    " + f(a) + "    " + f(b) + "    " + f(c));
      
            // Check if |f(c)| < epsilon to stop
            if (Math.abs(f(c)) < epsilon) {
                break; // Stop the loop and finalize the result
            }

            if (f(a) * f(c) < 0) {
                b = c; 
            } else {
                a = c; 
            }
            
            i++;
        }

        System.out.println("--------------------------------------------------------------------");
        System.out.println("Final Approximate Root (Tolerance Met): " + c);
    }
}