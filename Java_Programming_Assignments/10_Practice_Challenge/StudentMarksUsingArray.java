import java.util.Scanner;
public class StudentMarksUsingArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        if (n <= 0) { System.out.println("Invalid number"); return; }
        int[] marks = new int[n];
        int total = 0, highest = Integer.MIN_VALUE, lowest = Integer.MAX_VALUE;
        int pass = 0, fail = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks of student " + (i + 1) + " (0-100): ");
            marks[i] = sc.nextInt();
            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid marks. Enter again.");
                i--;
                continue;
            }
            total += marks[i];
            if (marks[i] > highest) highest = marks[i];
            if (marks[i] < lowest) lowest = marks[i];
            if (marks[i] >= 40) pass++; else fail++;
        }
        System.out.println("\nTotal marks = " + total);
        System.out.println("Average marks = " + (total / (double)n));
        System.out.println("Highest marks = " + highest);
        System.out.println("Lowest marks = " + lowest);
        System.out.println("Passed = " + pass);
        System.out.println("Failed = " + fail);
        System.out.println("\nStudent grades:");
        for (int i = 0; i < n; i++) {
            int m = marks[i];
            String grade;
            if (m >= 90) grade = "A";
            else if (m >= 75) grade = "B";
            else if (m >= 60) grade = "C";
            else if (m >= 40) grade = "D";
            else grade = "Fail";
            System.out.println("Student " + (i + 1) + ": " + m + " - " + grade);
        }
    }
}
