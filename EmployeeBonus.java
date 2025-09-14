import java.util.Random;
import java.util.Arrays;

public class EmployeeBonus {

    public static double[][] generateSalaryAndService(int n) {
        double[][] data = new double[n][2]; // [salary, yearsOfService]
        Random rand = new Random();
        for (int i = 0; i < n; i++) {
            data[i][0] = 10000 + rand.nextInt(90000); // 5-digit salary
            data[i][1] = rand.nextInt(10) + 1;         // years of service (1-10)
        }
        return data;
    }

    public static double[][] calculateBonus(double[][] data) {
        double[][] result = new double[data.length][3]; // [oldSalary, bonus, newSalary]
        for (int i = 0; i < data.length; i++) {
            double oldSalary = data[i][0];
            double years = data[i][1];
            double bonus = (years > 5) ? oldSalary * 0.05 : oldSalary * 0.02;
            double newSalary = oldSalary + bonus;
            result[i][0] = oldSalary;
            result[i][1] = bonus;
            result[i][2] = newSalary;
        }
        return result;
    }

    public static void displaySummary(double[][] result) {
        double totalOld = 0, totalBonus = 0, totalNew = 0;
        System.out.printf("%-10s %-12s %-10s %-10s\n", "Employee", "Old Salary", "Bonus", "New Salary");
        for (int i = 0; i < result.length; i++) {
            System.out.printf("%-10d %-12.2f %-10.2f %-10.2f\n", 
                              i + 1, result[i][0], result[i][1], result[i][2]);
            totalOld += result[i][0];
            totalBonus += result[i][1];
            totalNew += result[i][2];
        }
        System.out.println("----------------------------------------------------");
        System.out.printf("%-10s %-12.2f %-10.2f %-10.2f\n", 
                          "Total", totalOld, totalBonus, totalNew);
    }

    public static void main(String[] args) {
        int n = 10;
        double[][] salaryAndService = generateSalaryAndService(n);
        double[][] bonusResult = calculateBonus(salaryAndService);
        displaySummary(bonusResult);
    }
}
