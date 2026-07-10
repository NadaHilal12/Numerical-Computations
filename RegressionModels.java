import java.util.Scanner;
import java.util.Arrays;

public class RegressionModels {

    // ========================
    // Input data
    // ========================
    public static double[][] inputData(Scanner sc) {
        System.out.print("Enter number of data points: ");
        int n = sc.nextInt();
        double[] x = new double[n];
        double[] y = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("x[" + i + "]: ");
            x[i] = sc.nextDouble();
            System.out.print("y[" + i + "]: ");
            y[i] = sc.nextDouble();
        }
        return new double[][] {x, y};
    }

    // ========================
    // Linear Regression (manual)
    // ========================
    public static double[] linearRegression(double[] X, double[] Y) {
        int n = X.length;
        double sumX=0, sumY=0, sumXY=0, sumXX=0;
        for(int i=0;i<n;i++){
            sumX += X[i];
            sumY += Y[i];
            sumXY += X[i]*Y[i];
            sumXX += X[i]*X[i];
        }
        double a = (n*sumXY - sumX*sumY)/(n*sumXX - sumX*sumX);
        double b = (sumY - a*sumX)/n;
        return new double[]{a, b};
    }

    // ========================
    // Growth Rate Model y = ax / (b + x)
    // ========================
    public static double[] growthRateModel(double[] x, double[] y) {
        double[] invX = new double[x.length];
        double[] invY = new double[y.length];
        for (int i = 0; i < x.length; i++) {
            invX[i] = 1.0 / x[i];
            invY[i] = 1.0 / y[i];
        }
        double[] params = linearRegression(invX, invY);
        double c = params[1];
        double m = params[0];
        double a = 1.0 / c;
        double b = m * a;
        return new double[]{a, b};
    }

    // ========================
    // Evaluate simple math function as string
    // Example: "Math.cos(x)", "Math.sin(x)"
    // ========================
    public static double evalFunction(String fx, double x) {
        if (fx.contains("Math.cos")) return Math.cos(x);
        if (fx.contains("Math.sin")) return Math.sin(x);
        if (fx.contains("Math.tan")) return Math.tan(x);
        if (fx.contains("Math.exp")) return Math.exp(x);
        if (fx.contains("Math.log")) return Math.log(x);
        if (fx.contains("x")) return x;
        return 0;
    }

    // ========================
    // Main program
    // ========================
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Linearization & Regression ===\n");

        double[][] data = inputData(sc);
        double[] x = data[0];
        double[] y = data[1];

        System.out.println("\nChoose model:");
        System.out.println("1 - Linear        y = ax + b");
        System.out.println("2 - Power         y = b x^a");
        System.out.println("3 - Exponential   y = b e^(ax)");
        System.out.println("4 - Logarithmic   y = a ln(x) + b");
        System.out.println("5 - Growth Rate   y = ax/(b+x)");
        System.out.println("6 - Linear in parameters  y = a f(x) + b");

        int choice = sc.nextInt();

        double a=0, b=0;
        String fx_str = null;

        switch (choice) {
            case 1: // Linear
                double[] params1 = linearRegression(x, y);
                a = params1[0];
                b = params1[1];
                System.out.printf("\nOriginal equation: y = %.4f x + %.4f\n", a, b);
                break;

            case 2: // Power
                double[] logX = Arrays.stream(x).map(Math::log).toArray();
                double[] logY = Arrays.stream(y).map(Math::log).toArray();
                double[] params2 = linearRegression(logX, logY);
                a = params2[0];
                b = Math.exp(params2[1]);
                System.out.printf("\nOriginal equation: y = %.4f x^%.4f\n", b, a);
                break;

            case 3: // Exponential
                double[] logY3 = Arrays.stream(y).map(Math::log).toArray();
                double[] params3 = linearRegression(x, logY3);
                a = params3[0];
                b = Math.exp(params3[1]);
                System.out.printf("\nOriginal equation: y = %.4f e^(%.4f x)\n", b, a);
                break;

            case 4: // Logarithmic
                double[] logX4 = Arrays.stream(x).map(Math::log).toArray();
                double[] params4 = linearRegression(logX4, y);
                a = params4[0];
                b = params4[1];
                System.out.printf("\nOriginal equation: y = %.4f ln(x) + %.4f\n", a, b);
                break;

            case 5: // Growth Rate
                double[] params5 = growthRateModel(x, y);
                a = params5[0];
                b = params5[1];
                System.out.printf("\nOriginal equation: y = %.4f x / (%.4f + x)\n", a, b);
                break;

            case 6: // Linear in parameters
                sc.nextLine(); // consume newline
                System.out.print("Enter f(x) (example: Math.cos(x)): ");
                fx_str = sc.nextLine();
                double[] f_vals = new double[x.length];
                for (int i = 0; i < x.length; i++) {
                    double xi = x[i];
                    f_vals[i] = evalFunction(fx_str, xi);
                }
                double sumF = Arrays.stream(f_vals).sum();
                double sumY = Arrays.stream(y).sum();
                double sumFF = Arrays.stream(f_vals).map(f -> f*f).sum();
                double sumFY = 0;
                for (int i = 0; i < f_vals.length; i++) {
                    sumFY += f_vals[i]*y[i];
                }
                a = (f_vals.length*sumFY - sumF*sumY) / (f_vals.length*sumFF - sumF*sumF);
                b = (sumY - a*sumF)/f_vals.length;
                System.out.printf("\nOriginal equation: y = %.4f f(x) + %.4f\n", a, b);
                break;

            default:
                System.out.println("Invalid choice");
                sc.close();
                return;
        }

        System.out.print("\nEnter new x value: ");
        double x_new = sc.nextDouble();
        double y_new = 0;

        switch (choice) {
            case 1:
                y_new = a*x_new + b;
                break;
            case 2:
                y_new = b*Math.pow(x_new, a);
                break;
            case 3:
                y_new = b*Math.exp(a*x_new);
                break;
            case 4:
                y_new = a*Math.log(x_new) + b;
                break;
            case 5:
                y_new = a*x_new / (b + x_new);
                break;
            case 6:
                double fx_new = evalFunction(fx_str, x_new);
                y_new = a*fx_new + b;
                break;
        }

        System.out.printf("Calculated y = %.4f\n", y_new);
        sc.close();
    }
}
