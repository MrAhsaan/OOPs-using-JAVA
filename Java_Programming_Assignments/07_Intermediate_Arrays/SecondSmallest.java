import java.util.*;
public class SecondSmallest {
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
Integer first = null, second = null;
for (int x : a) {
    if (first == null || x < first) { if (first == null || x != first) second = first; first = x; }
    else if (x != first && (second == null || x < second)) second = x;
}
if (second == null) System.out.println("No distinct second smallest element");
else System.out.println("Second smallest = " + second);
    }
}
