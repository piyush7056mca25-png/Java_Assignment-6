import java.util.Random;
import java.util.Scanner;

public class StudentScorecard {

    public static int[][] generateMarks(int n) {
        int[][] marks = new int[n][3]; // Physics, Chemistry, Maths
        Random rand = new Random();
        for (int i = 0; i < n; i++) {
            marks[i][0] = rand.nextInt(101); // Physics 0-100
            marks[i][1] = rand.nextInt(101); // Chemistry 0-100
            marks[i][2] = rand.nextInt(101); // Maths 0-100
        }
        return marks;
    }

    public static double[][] calculateTotals(int[][] marks) {
        int n = marks.length;
        double[][] result = new double[n][3]; // total, average, percentage
        for (int i = 0; i < n; i++) {
            int total = marks[i][0] + marks[i][1] + marks[i][2];
            double avg = Math.round((total / 3.0) * 100.0) / 100.0;
            double perc = Math.round((total / 300.0 * 100) * 100.0) / 100.0;
            result[i][0] = total;
            result[i][1] = avg;
            result[i][2] = perc;
        }
        return result;
    }

    public static void displayScorecard(int[][] marks, double[][] result) {
        System.out.println("Student\tPhysics\tChemistry\tMaths\tTotal\tAverage\tPercentage");
        for (int i = 0; i < marks.length; i++) {
            System.out.printf("%d\t%d\t%d\t\t%d\t%.0f\t%.2f\t%.2f\n",
                              i + 1, marks[i][0], marks[i][1], marks[i][2],
                              result[i][0], result[i][1], result[i][2]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        int[][] marks = generateMarks(n);
        double[][] totals = calculateTotals(marks);
        displayScorecard(marks, totals);
    }
}
