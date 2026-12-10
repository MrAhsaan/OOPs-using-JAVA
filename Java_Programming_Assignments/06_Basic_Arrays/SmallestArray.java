import java.util.*;
public class SmallestArray {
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
int min = a[0];
for (int x : a) if (x < min) min = x;
System.out.println("Smallest = " + min);
    }
}
