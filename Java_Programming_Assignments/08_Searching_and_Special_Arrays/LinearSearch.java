import java.util.*;
public class LinearSearch {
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
System.out.print("Enter key: "); int key = sc.nextInt(), index = -1;
for (int i = 0; i < a.length; i++) if (a[i] == key) { index = i; break; }
System.out.println(index == -1 ? "Not found" : "Found at index " + index);
    }
}
