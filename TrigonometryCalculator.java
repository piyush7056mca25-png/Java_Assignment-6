import java.util.Scanner;

class TrigonometryCalculator {

    // Method to calculate trigonometric functions
    public static double[] calculateTrigonometricFunctions(double angle) {
        double radians = Math.toRadians(angle); // Convert degrees to radians
        double sine = Math.sin(radians);
        double cosine = Math.cos(radians);
        double tangent = Math.tan(radians);
        return new double[]{sine, cosine, tangent};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input angle in degrees
        System.out.print("Enter angle in degrees: ");
        double angle = sc.nextDouble();

        // Call method
        double[] results = calculateTrigonometricFunctions(angle);

        // Output
        System.out.printf("Sine(%.2f°) = %.4f\n", angle, results[0]);
        System.out.printf("Cosine(%.2f°) = %.4f\n", angle, results[1]);
        System.out.printf("Tangent(%.2f°) = %.4f\n", angle, results[2]);

        sc.close();
    }
}
