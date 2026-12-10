import java.util.Scanner;
public class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt(), count = 0;
        n = Math.abs(n);
        do { count++; n /= 10; } while (n != 0);
        System.out.println("Digits = " + count);
    }
}
