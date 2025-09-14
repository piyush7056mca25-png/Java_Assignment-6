import java.util.Scanner;

class LeapYearChecker {

    // Method to check for Leap Year
    public static boolean isLeapYear(int year) {
        if (year < 1582) return false; // Only Gregorian calendar years
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input year
        System.out.print("Enter a year (>= 1582): ");
        int year = sc.nextInt();

        if (year < 1582) {
            System.out.println("Invalid input. Year must be >= 1582.");
        } else {
            // Check leap year
            if (isLeapYear(year)) {
                System.out.println(year + " is a Leap Year ✅");
            } else {
                System.out.println(year + " is not a Leap Year ❌");
            }
        }

        sc.close();
    }
}
