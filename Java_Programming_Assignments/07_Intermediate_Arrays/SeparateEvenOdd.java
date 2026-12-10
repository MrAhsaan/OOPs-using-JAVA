import java.util.*;
public class SeparateEvenOdd {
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
        int[] a = read(sc);
System.out.print("Even: ");
for (int x : a) if (x % 2 == 0) System.out.print(x + " ");
System.out.print("\nOdd: ");
for (int x : a) if (x % 2 != 0) System.out.print(x + " ");
    }
}
