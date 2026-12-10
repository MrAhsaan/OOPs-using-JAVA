import java.util.*;
public class PairGivenSum {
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
System.out.print("Enter target sum: "); int target = sc.nextInt();
boolean found = false;
for (int i = 0; i < a.length; i++)
    for (int j = i + 1; j < a.length; j++)
        if (a[i] + a[j] == target) {
            System.out.println(a[i] + " + " + a[j]);
            found = true;
        }
if (!found) System.out.println("No pair found");
    }
}
