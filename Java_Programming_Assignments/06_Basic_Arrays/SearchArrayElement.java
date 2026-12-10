import java.util.*;
public class SearchArrayElement {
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
System.out.print("Enter element to search: ");
int key = sc.nextInt();
boolean found = false;
for (int x : a) if (x == key) found = true;
System.out.println(found ? "Element found" : "Element not found");
    }
}
