import java.util.Scanner;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class Biscetion_Method {

    static double f(String function, double x) {
        Expression exp = new ExpressionBuilder(function)
                .variable("x")
                .variable("pi")
                .build()
                .setVariable("x", x)
                .setVariable("pi", Math.PI);

        return exp.evaluate();
    }

   
    static double evalValue(String expr) {
        Expression e = new ExpressionBuilder(expr)
                .variable("pi")
                .build()
                .setVariable("pi", Math.PI);

        return e.evaluate();
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter function f(x): ");
        String function = input.nextLine();

        System.out.print("Enter a: ");
        String aStr = input.next();

        System.out.print("Enter b: ");
        String bStr = input.next();

        System.out.print("Enter number of iterations: ");
        int n = input.nextInt();

        double a = evalValue(aStr);
        double b = evalValue(bStr);

        double fa = f(function, a);
        double fb = f(function, b);

        System.out.printf("\nf(a)=%.6f , f(b)=%.6f\n", fa, fb);

        
        if (fa * fb >= 0) {
            System.out.println("Invalid interval! f(a) and f(b) must have opposite signs.");
            return;
        }

        System.out.println("\nIter\t a\t\t b\t\t c\t\t f(a)\t\t f(c)\t\t f(b)");
        System.out.println("----------------------------------------------------------------------------------");

        double c = 0;

        for (int i = 1; i <= n; i++) {

            c = (a + b) / 2;

            fa = f(function, a);
            fb = f(function, b);
            double fc = f(function, c);

            System.out.printf("%d\t %.6f\t %.6f\t %.6f\t %.6f\t %.6f\t %.6f\n",
                    i, a, b, c, fa, fc, fb);

            if (fa * fc > 0) {
                System.out.println("f(a) * f(c) > 0  ==> same sign");
                System.out.println("Discard interval [a , c]");
                System.out.println("Set a = c\n");
                a = c;
            } else {
                System.out.println("f(c) * f(b) > 0  ==> same sign");
                System.out.println("Discard interval [c , b]");
                System.out.println("Set b = c\n");
                b = c;
            }
        }

        System.out.println("----------------------------------------------------------------------------------");
        System.out.printf("Approximate Root = %.6f\n", c);
    }
}
