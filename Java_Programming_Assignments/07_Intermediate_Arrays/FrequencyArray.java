import java.util.*;
public class FrequencyArray {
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
boolean[] visited = new boolean[a.length];
for (int i = 0; i < a.length; i++) {
    if (visited[i]) continue;
    int count = 1;
    for (int j = i + 1; j < a.length; j++)
        if (a[i] == a[j]) { count++; visited[j] = true; }
    System.out.println(a[i] + " occurs " + count + " time(s)");
}
    }
}
