import java.util.Scanner;

class SumNaturalNumbersRecursive {

    // Recursive method to calculate sum
    public static int sumRecursive(int n) {
        if (n == 1) return 1; // Base case
        return n + sumRecursive(n - 1); // Recursive case
    }

    // Formula method to calculate sum
    public static int sumFormula(int n) {
        return n * (n + 1) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter a natural number: ");
        int n = sc.nextInt();

        // Check if number is natural
        if (n <= 0) {
            System.out.println("Error: Number must be a natural number (greater than 0).");
            sc.close();
            return;
        }

        // Calculate sum using recursion
        int sumRec = sumRecursive(n);

        // Calculate sum using formula
        int sumForm = sumFormula(n);

        // Display results
        System.out.println("Sum using recursion: " + sumRec);
        System.out.println("Sum using formula: " + sumForm);

        // Compare results
        if (sumRec == sumForm) {
            System.out.println("Both methods give the same result. ✅");
        } else {
            System.out.println("Mismatch in results. ❌");
        }

        sc.close();
    }
}
