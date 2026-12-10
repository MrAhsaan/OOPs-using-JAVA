import java.util.*;
public class AverageArray {
    static int[] readArray(Scanner sc) {
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        return a;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = readArray(sc);
int sum = 0;
for (int x : a) sum += x;
System.out.println("Average = " + (sum / (double) a.length));
    }
}
