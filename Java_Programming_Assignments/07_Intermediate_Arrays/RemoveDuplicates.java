import java.util.*;
public class RemoveDuplicates {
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
ArrayList<Integer> unique = new ArrayList<>();
for (int x : a) if (!unique.contains(x)) unique.add(x);
System.out.println("Without duplicates: " + unique);
    }
}
