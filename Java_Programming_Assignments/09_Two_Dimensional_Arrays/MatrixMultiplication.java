import java.util.*;
public class MatrixMultiplication {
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
        System.out.println("First matrix:");
int[][] a = readMatrix(sc);
System.out.println("Second matrix:");
int[][] b = readMatrix(sc);
if (a[0].length != b.length) System.out.println("Columns of first must equal rows of second");
else {
    int[][] c = new int[a.length][b[0].length];
    for (int i = 0; i < a.length; i++)
        for (int j = 0; j < b[0].length; j++)
            for (int k = 0; k < b.length; k++) c[i][j] += a[i][k] * b[k][j];
    print(c);
}
    }
}
