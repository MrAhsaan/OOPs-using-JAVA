import java.util.*;
public class CountEvenOdd {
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
int even = 0, odd = 0;
for (int x : a) if (x % 2 == 0) even++; else odd++;
System.out.println("Even = " + even + ", Odd = " + odd);
    }
}
