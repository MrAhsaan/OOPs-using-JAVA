import java.util.*;
public class MaximumDifference {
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
if (a.length < 2) System.out.println("Need at least two elements");
else {
    int min = a[0], maxDiff = a[1] - a[0];
    for (int i = 1; i < a.length; i++) {
        maxDiff = Math.max(maxDiff, a[i] - min);
        min = Math.min(min, a[i]);
    }
    System.out.println("Maximum difference = " + maxDiff);
}
    }
}
