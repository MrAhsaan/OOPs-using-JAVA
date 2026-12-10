import java.util.*;
public class BinarySearch {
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
Arrays.sort(a);
System.out.println("Sorted array: " + Arrays.toString(a));
System.out.print("Enter key: "); int key = sc.nextInt();
int low = 0, high = a.length - 1, index = -1;
while (low <= high) {
    int mid = low + (high - low) / 2;
    if (a[mid] == key) { index = mid; break; }
    else if (a[mid] < key) low = mid + 1;
    else high = mid - 1;
}
System.out.println(index == -1 ? "Not found" : "Found at sorted index " + index);
    }
}
