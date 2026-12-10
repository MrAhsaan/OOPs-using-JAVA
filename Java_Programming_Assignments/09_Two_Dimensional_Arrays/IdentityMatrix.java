import java.util.*;
public class IdentityMatrix {
    static int[][] readMatrix(Scanner sc) {
        System.out.print("Enter rows and columns: ");
        int r = sc.nextInt(), c = sc.nextInt();
        int[][] a = new int[r][c];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++) a[i][j] = sc.nextInt();
        return a;
    }
    static void print(int[][] a) {
        for (int[] row : a) {
            for (int x : row) System.out.print(x + " ");
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] a = readMatrix(sc);
boolean identity = a.length == a[0].length;
for (int i = 0; i < a.length; i++)
    for (int j = 0; j < a[0].length; j++)
        if (a[i][j] != (i == j ? 1 : 0)) identity = false;
System.out.println(identity ? "Identity matrix" : "Not an identity matrix");
    }
}
