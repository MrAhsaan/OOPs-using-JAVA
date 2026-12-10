import java.util.Scanner;
public class MonthName {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter month number (1-12): ");
        int m = sc.nextInt();
        String[] months = {"January","February","March","April","May","June",
                           "July","August","September","October","November","December"};
        if (m >= 1 && m <= 12) System.out.println(months[m - 1]);
        else System.out.println("Invalid month");
    }
}
