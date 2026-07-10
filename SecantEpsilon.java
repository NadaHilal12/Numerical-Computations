import java.util.Scanner;

public class SecantEpsilon {

    // Define the function f(x)
    public static double f(double x) {
        return (x * x * Math.exp(x)) - 1;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Secant Method ===");

        // Input a, b, & epsilon
        System.out.print("Enter a (x0): ");
        double x0 = input.nextDouble();

        System.out.print("Enter b (x1): ");
        double x1 = input.nextDouble();

        // User must enter epsilon, not 'n' (iterations)
        System.out.print("Enter epsilon (e.g., 0.0001): ");
        double epsilon = input.nextDouble();

        double x2 = 0; 
        int iteration = 1;

        System.out.println("\nIter    x0        x1        x2        f(x0)        f(x1)        f(x2)");
        System.out.println("------------------------------------------------");

        while (true) {

            // Safety check: Avoid division by zero
            if ((f(x1) - f(x0)) == 0) {
                System.out.println("Error: Division by zero.");
                break;
            }

            // Formula
            x2 = x1 - (f(x1) * (x1 - x0)) / (f(x1) - f(x0));
            
            // Print all data for this iteration
            System.out.println(iteration + "       " + x0 + "    " + x1 + "    " + x2 + "    " + f(x0) + "    " +  f(x1) + "    " +  f(x2));

            // If |f(x2)| < epsilon, then stop
            if (Math.abs(f(x2)) < epsilon) {
                break; // Stop the loop
            }

            // Update variables for the next iteration
            // Old x1 becomes x0, and new x2 becomes x1
            x0 = x1;
            x1 = x2;
            
            iteration++;
        }

        System.out.println("------------------------------------------------");
        System.out.println("Final Approximate Root : " + x2);
    }
}