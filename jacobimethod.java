
import java.util.Scanner;

public class jacobimethod {

    static void printSystem(double[][] A, double[] b, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++)
                System.out.printf("%8.2f ", A[i][j]);
            System.out.printf("| %8.2f\n", b[i]);
        }
        System.out.println();
    }

    static boolean isStrictDiagonalDominant(double[][] A, int n) {
        for (int i = 0; i < n; i++) {
            double diag = Math.abs(A[i][i]);
            double sum = 0;
            for (int j = 0; j < n; j++)
                if (j != i)
                    sum += Math.abs(A[i][j]);
            if (diag <= sum)
                return false;
        }
        return true;
    }

    static boolean makeDiagonalDominant(double[][] A, double[] b, int n) {
        for (int i = 0; i < n; i++) {
            int maxRow = -1;

            for (int r = i; r < n; r++) {
                double sum = 0;
                for (int j = 0; j < n; j++)
                    if (j != i)
                        sum += Math.abs(A[r][j]);

                if (Math.abs(A[r][i]) > sum) {
                    maxRow = r;
                    break; 
                }
            }

            if (maxRow == -1)
                return false; 
            if (maxRow != i) {
                double[] tempRow = A[i];
                A[i] = A[maxRow];
                A[maxRow] = tempRow;

                double tempB = b[i];
                b[i] = b[maxRow];
                b[maxRow] = tempB;
            }
        }
        return true;
    }

    // ======= Jacobi Method =======
    static void jacobi(double[][] A, double[] b, double[] x, int n, int iterations) {
        double[] xNew = new double[n];

        for (int k = 1; k <= iterations; k++) {

            for (int i = 0; i < n; i++) {
                double sum = 0;
                for (int j = 0; j < n; j++)
                    if (j != i)
                        sum += A[i][j] * x[j];
                xNew[i] = (b[i] - sum) / A[i][i];
            }

            for (int i = 0; i < n; i++)
                x[i] = xNew[i];

            System.out.print("Iteration " + k + ": ");
            for (int i = 0; i < n; i++)
                System.out.printf("x%d = %.6f  ", i + 1, x[i]);
            System.out.println();
        }
    }

    // ======= Main =======
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of variables: ");
        int n = sc.nextInt();

        double[][] A = new double[n][n];
        double[] b = new double[n];
        double[] x = new double[n];

        System.out.println("Enter coefficient matrix A:");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                A[i][j] = sc.nextDouble();

        System.out.println("Enter constants vector b:");
        for (int i = 0; i < n; i++)
            b[i] = sc.nextDouble();

        System.out.println("\nSystem before reordering:");
        printSystem(A, b, n);

        if (!makeDiagonalDominant(A, b, n)) {
            System.out.println("Cannot reorder equations to achieve diagonal dominance.");
            sc.close();
            return;
        }
 
        System.out.println("System after reordering:");
        printSystem(A, b, n);

        if (!isStrictDiagonalDominant(A, n)) {
            System.out.println("Matrix is still NOT strictly diagonally dominant.");
            sc.close();
            return;
        } else {
            System.out.println("Matrix is strictly diagonally dominant. Jacobi method can proceed.");
        }
 
        System.out.println("Enter initial guess:");
        for (int i = 0; i < n; i++)
            x[i] = sc.nextDouble();

        System.out.print("Enter number of iterations: ");
        int iterations = sc.nextInt();

        jacobi(A, b, x, n, iterations);

        sc.close();
    }
}
