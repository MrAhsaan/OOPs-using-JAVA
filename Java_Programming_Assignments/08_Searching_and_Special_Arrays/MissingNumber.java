import java.util.*;
public class MissingNumber {
    static int[] read(Scanner sc) {
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        return a;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n (range is 1 to n): "); int n = sc.nextInt();
int[] a = new int[n - 1]; long sum = 0;
System.out.println("Enter " + (n - 1) + " numbers:");
for (int i = 0; i < a.length; i++) { a[i] = sc.nextInt(); sum += a[i]; }
long expected = (long)n * (n + 1) / 2;
System.out.println("Missing number = " + (expected - sum));
    }
}
