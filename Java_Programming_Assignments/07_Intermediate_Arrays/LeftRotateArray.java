import java.util.*;
public class LeftRotateArray {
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
if (a.length > 0) {
    int first = a[0];
    for (int i = 0; i < a.length - 1; i++) a[i] = a[i + 1];
    a[a.length - 1] = first;
}
System.out.println(Arrays.toString(a));
    }
}
