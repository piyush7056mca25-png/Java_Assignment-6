import java.util.Scanner;

public class CalendarDisplay {

    public static int getDayOfWeek(int day, int month, int year) {
        if (month < 3) {
            month += 12;
            year -= 1;
        }
        int K = year % 100;
        int J = year / 100;
        int h = (day + 13*(month + 1)/5 + K + K/4 + J/4 + 5*J) % 7;
        int dayOfWeek = ((h + 5) % 7) + 1; // 1=Sunday, 2=Monday, ..., 7=Saturday
        return dayOfWeek;
    }

    public static int getDaysInMonth(int month, int year) {
        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12: return 31;
            case 4: case 6: case 9: case 11: return 30;
            case 2: return (isLeapYear(year)) ? 29 : 28;
            default: return 0;
        }
    }

    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    public static void displayCalendar(int month, int year) {
        System.out.println("\nCalendar for " + month + "/" + year + "\n");
        System.out.println("Sun Mon Tue Wed Thu Fri Sat");

        int firstDay = getDayOfWeek(1, month, year);

        for (int i = 1; i < firstDay; i++) {
            System.out.print("    ");
        }

        int daysInMonth = getDaysInMonth(month, year);
        for (int day = 1; day <= daysInMonth; day++) {
            System.out.printf("%3d ", day);
            if ((day + firstDay - 1) % 7 == 0) System.out.println();
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter month (1-12): ");
        int month = sc.nextInt();
        System.out.print("Enter year: ");
        int year = sc.nextInt();

        displayCalendar(month, year);
    }
}
