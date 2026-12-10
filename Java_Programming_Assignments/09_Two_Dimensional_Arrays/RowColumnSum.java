import java.util.*;
public class RowColumnSum {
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
for (int i = 0; i < a.length; i++) {
    int sum = 0;
    for (int j = 0; j < a[0].length; j++) sum += a[i][j];
    System.out.println("Row " + (i + 1) + " sum = " + sum);
}
for (int j = 0; j < a[0].length; j++) {
    int sum = 0;
    for (int i = 0; i < a.length; i++) sum += a[i][j];
    System.out.println("Column " + (j + 1) + " sum = " + sum);
}
    }
}
