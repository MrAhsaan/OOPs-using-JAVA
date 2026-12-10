import java.util.*;
public class DiagonalSum {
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
if (a.length != a[0].length) System.out.println("Matrix must be square");
else {
    int sum = 0;
    for (int i = 0; i < a.length; i++) sum += a[i][i];
    System.out.println("Main diagonal sum = " + sum);
}
    }
}
