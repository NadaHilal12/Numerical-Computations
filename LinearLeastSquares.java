import java.util.Scanner;

public class LinearLeastSquares {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of data points: ");
        int n = input.nextInt();

        double[] x = new double[n];
        double[] y = new double[n];

        double sumX = 0, sumY = 0, sumX2 = 0, sumXY = 0;

        // Input data
        for (int i = 0; i < n; i++) {
            System.out.print("Enter x[" + (i + 1) + "]: ");
            x[i] = input.nextDouble();

            System.out.print("Enter y[" + (i + 1) + "]: ");
            y[i] = input.nextDouble();

            sumX += x[i];
            sumY += y[i];
            sumX2 += x[i] * x[i];
            sumXY += x[i] * y[i];
        }

        // Least squares formulas
        double a = (n * sumXY - sumX * sumY) /
                   (n * sumX2 - sumX * sumX);

        double b = (sumY - a * sumX) / n;

        // Output results
        System.out.println("\nResults:");
        System.out.println("Σx   = " + sumX);
        System.out.println("Σy   = " + sumY);
        System.out.println("Σx²  = " + sumX2);
        System.out.println("Σxy  = " + sumXY);

        System.out.println("\na (slope)     = " + a);
        System.out.println("b (intercept) = " + b);

        System.out.println("\nBest fit line:");
        System.out.println("y = " + a + "x + " + b);

        input.close();
    }
}
