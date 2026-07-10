import java.util.Scanner;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class Newton_Radin {

    static double eval(String expr, double x) {
        Expression e = new ExpressionBuilder(expr)
                .variables("x")
                .build();
        e.setVariable("x", x);
        return e.evaluate();
    }

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Enter f(x) (in radians): ");
        String fx = in.nextLine();

        System.out.print("Enter f'(x) (in radians): ");
        String dfx = in.nextLine();

        System.out.print("Enter initial guess x0 (radians): ");
        double xk = in.nextDouble();

        System.out.print("Enter number of iterations: ");
        int n = in.nextInt();

        System.out.println("\n===== Newton's Method Steps (Radians) =====\n");

        for (int k = 0; k < n; k++) {

            double fxk = eval(fx, xk);
            double dfxk = eval(dfx, xk);

            if (Math.abs(dfxk) < 1e-12) {
                System.out.println("Derivative is zero → Method fails.");
                return;
            }

            double xNext = xk - fxk / dfxk;

            System.out.println("Iteration " + (k + 1) + ":");
            System.out.println("x" + k + " = " + xk + " rad");
            System.out.println("f(x" + k + ") = " + fxk);
            System.out.println("f'(x" + k + ") = " + dfxk);

            System.out.println(
                    "x" + (k + 1) + " = " + xk +
                    " - (" + fxk + " / " + dfxk + ") = " +
                    xNext + " rad\n"
            );

            xk = xNext;
        }

        System.out.println("Final Approximate Root:");
        System.out.println("x ≈ " + xk + " rad");
    }
}