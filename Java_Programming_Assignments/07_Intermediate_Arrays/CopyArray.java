import java.util.*;
public class CopyArray {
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
        int[] a = read(sc), b = new int[a.length];
for (int i = 0; i < a.length; i++) b[i] = a[i];
System.out.println("Copied array: " + Arrays.toString(b));
    }
}
