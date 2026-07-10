import java.util.Scanner;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class Newton_Method {

    // Evaluate f(x)  (x in RADIANS)
    static double eval(String expr, double x) {
        Expression e = new ExpressionBuilder(expr)
                .variables("x")
                .build();
        e.setVariable("x", x);   // radians only
        return e.evaluate();
    }

    // Numerical derivative (Central Difference) - radians
    static double derivative(String expr, double x) {
        double h = 1e-6;
        return (eval(expr, x + h) - eval(expr, x - h)) / (2 * h);
    }

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.println("⚠ All trigonometric calculations use RADIANS only ⚠");

        System.out.print("Enter f(x): ");
        String fx = in.nextLine();

        System.out.print("Enter initial guess x0 (radians): ");
        double xk = in.nextDouble();

        System.out.print("Enter number of iterations: ");
        int n = in.nextInt();

        System.out.println("\n===== Newton's Method Steps =====\n");

        for (int k = 0; k < n; k++) {

            double fxk = eval(fx, xk);
            double dfxk = derivative(fx, xk);

            if (Math.abs(dfxk) < 1e-12) {
                System.out.println("Derivative is zero → Method fails.");
                return;
            }

            double xNext = xk - fxk / dfxk;

            System.out.println("Iteration " + (k + 1) + ":");
            System.out.printf("x%d = %.6f\n", k, xk);
            System.out.printf("f(x%d) = %.6f\n", k, fxk);
            System.out.printf("f'(x%d) ≈ %.6f\n", k, dfxk);

            System.out.printf(
                    "x%d = %.6f - (%.6f / %.6f) = %.6f\n\n",
                    k + 1, xk, fxk, dfxk, xNext
            );

            xk = xNext;
        }

        System.out.println("Final Approximate Root:");
        System.out.printf("x ≈ %.6f (radians)\n", xk);
    }
}