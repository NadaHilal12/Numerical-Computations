import java.util.Scanner;

public class NumericalGaussSeidel {

    // Check Diagonal Dominance
    static boolean isDiagonallyDominant(double[][] A) {
        int n = A.length;
        for (int i = 0; i < n; i++) {
            double sum = 0;
            for (int j = 0; j < n; j++) {
                if (j != i) sum += Math.abs(A[i][j]);
            }
            if (Math.abs(A[i][i]) < sum) return false;
        }
        return true;
    }

    // Rearrange equations (row swapping only)
    static void rearrange(double[][] A, double[] b) {
        int n = A.length;
        for (int i = 0; i < n; i++) {
            int maxRow = i;
            for (int k = i + 1; k < n; k++) {
                if (Math.abs(A[k][i]) > Math.abs(A[maxRow][i]))
                    maxRow = k;
            }

            if (maxRow != i) {
                double[] tempRow = A[i];
                A[i] = A[maxRow];
                A[maxRow] = tempRow;

                double temp = b[i];
                b[i] = b[maxRow];
                b[maxRow] = temp;
            }
        }
    }

    // Print system after rearranging
    static void printSystem(double[][] A, double[] b) {
        int n = A.length;
        System.out.println("System after rearranging:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(A[i][j] + " ");
            }
            System.out.println("| " + b[i]);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of equations: ");
        int n = sc.nextInt();

        double[][] A = new double[n][n];
        double[] b = new double[n];
        double[] x = new double[n];

        System.out.println("Enter coefficients matrix A:");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                A[i][j] = sc.nextDouble();

        System.out.println("Enter constants vector b:");
        for (int i = 0; i < n; i++)
            b[i] = sc.nextDouble();

        System.out.println("Enter initial Gauss-Seidel:");
        for (int i = 0; i < n; i++)
            x[i] = sc.nextDouble();

        // Check diagonal dominance
        boolean isDominant = isDiagonallyDominant(A);

        if (!isDominant) {
            // Attempt to rearrange
            rearrange(A, b);
            boolean afterRearrange = isDiagonallyDominant(A);

            if (afterRearrange) {
                System.out.println("\nMatrix was not diagonally dominant, but became diagonally dominant after rearranging.");
                printSystem(A, b); // Print only if rearrangement succeeded
            } else {
                System.out.println("\nMatrix is NOT diagonally dominant and cannot be rearranged. Program will stop.");
                sc.close();
                return; // Stop program
            }
        } else {
            System.out.println("\nMatrix is diagonally dominant.\n");
        }

        System.out.print("Enter number of iterations: ");
        int iterations = sc.nextInt();

        for (int k = 1; k <= iterations; k++) {
            System.out.println("\n--- Iteration " + k + " ---");

            for (int i = 0; i < n; i++) {
                double sum = 0;

                // Gauss-Seidel calculation
                for (int j = 0; j < n; j++) {
                    if (j != i) sum += A[i][j] * x[j];
                }

                double newXi = (1 / A[i][i]) * (b[i] - sum);

                x[i] = newXi;

                System.out.println("x" + (i + 1) + " = " + x[i]);
                 
            }
        }

        sc.close();
    }
}