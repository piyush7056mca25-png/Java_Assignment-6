import java.util.Random;

public class MatrixOperations {

    public static double[][] createRandomMatrix(int rows, int cols) {
        double[][] matrix = new double[rows][cols];
        Random rand = new Random();
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                matrix[i][j] = rand.nextInt(10); // random 0-9
        return matrix;
    }

    public static double[][] addMatrices(double[][] A, double[][] B) {
        int rows = A.length, cols = A[0].length;
        double[][] sum = new double[rows][cols];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                sum[i][j] = A[i][j] + B[i][j];
        return sum;
    }

    public static double[][] subtractMatrices(double[][] A, double[][] B) {
        int rows = A.length, cols = A[0].length;
        double[][] diff = new double[rows][cols];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                diff[i][j] = A[i][j] - B[i][j];
        return diff;
    }

    public static double[][] multiplyMatrices(double[][] A, double[][] B) {
        int r1 = A.length, c1 = A[0].length, c2 = B[0].length;
        double[][] prod = new double[r1][c2];
        for (int i = 0; i < r1; i++)
            for (int j = 0; j < c2; j++)
                for (int k = 0; k < c1; k++)
                    prod[i][j] += A[i][k] * B[k][j];
        return prod;
    }

    public static double[][] transposeMatrix(double[][] A) {
        int rows = A.length, cols = A[0].length;
        double[][] trans = new double[cols][rows];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                trans[j][i] = A[i][j];
        return trans;
    }

    public static double determinant2x2(double[][] A) {
        return A[0][0] * A[1][1] - A[0][1] * A[1][0];
    }

    public static double determinant3x3(double[][] A) {
        return A[0][0]*(A[1][1]*A[2][2]-A[1][2]*A[2][1])
             - A[0][1]*(A[1][0]*A[2][2]-A[1][2]*A[2][0])
             + A[0][2]*(A[1][0]*A[2][1]-A[1][1]*A[2][0]);
    }

    public static double[][] inverse2x2(double[][] A) {
        double det = determinant2x2(A);
        if(det == 0) return null;
        double[][] inv = new double[2][2];
        inv[0][0] =  A[1][1]/det;
        inv[0][1] = -A[0][1]/det;
        inv[1][0] = -A[1][0]/det;
        inv[1][1] =  A[0][0]/det;
        return inv;
    }

    public static double[][] inverse3x3(double[][] A) {
        double det = determinant3x3(A);
        if(det == 0) return null;
        double[][] inv = new double[3][3];
        inv[0][0] =  (A[1][1]*A[2][2]-A[1][2]*A[2][1])/det;
        inv[0][1] = -(A[0][1]*A[2][2]-A[0][2]*A[2][1])/det;
        inv[0][2] =  (A[0][1]*A[1][2]-A[0][2]*A[1][1])/det;

        inv[1][0] = -(A[1][0]*A[2][2]-A[1][2]*A[2][0])/det;
        inv[1][1] =  (A[0][0]*A[2][2]-A[0][2]*A[2][0])/det;
        inv[1][2] = -(A[0][0]*A[1][2]-A[0][2]*A[1][0])/det;

        inv[2][0] =  (A[1][0]*A[2][1]-A[1][1]*A[2][0])/det;
        inv[2][1] = -(A[0][0]*A[2][1]-A[0][1]*A[2][0])/det;
        inv[2][2] =  (A[0][0]*A[1][1]-A[0][1]*A[1][0])/det;

        return inv;
    }

    public static void displayMatrix(double[][] A) {
        for(double[] row : A) {
            for(double val : row) {
                System.out.printf("%8.2f", val);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        double[][] A = createRandomMatrix(3,3);
        double[][] B = createRandomMatrix(3,3);

        System.out.println("Matrix A:");
        displayMatrix(A);
        System.out.println("\nMatrix B:");
        displayMatrix(B);

        System.out.println("\nA + B:");
        displayMatrix(addMatrices(A,B));

        System.out.println("\nA - B:");
        displayMatrix(subtractMatrices(A,B));

        System.out.println("\nA * B:");
        displayMatrix(multiplyMatrices(A,B));

        System.out.println("\nTranspose of A:");
        displayMatrix(transposeMatrix(A));

        System.out.println("\nDeterminant of A (3x3): " + determinant3x3(A));

        System.out.println("\nInverse of A (3x3):");
        double[][] invA = inverse3x3(A);
        if(invA != null) displayMatrix(invA);
        else System.out.println("Inverse does not exist (determinant=0)");
    }
}
