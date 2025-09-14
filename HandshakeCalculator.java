import java.util.Scanner;

class HandshakeCalculator {

    // Method to calculate maximum handshakes
    public static int calculateHandshakes(int n) {
        return (n * (n - 1)) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        // Calling method
        int handshakes = calculateHandshakes(n);

        // Output
        System.out.println("The maximum number of handshakes among " + n + " students is " + handshakes);

        sc.close();
    }
}
