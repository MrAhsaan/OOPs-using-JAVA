import java.util.*;
public class MatrixSubtraction {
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
if (a.length != b.length || a[0].length != b[0].length) System.out.println("Dimensions must match");
else {
    int[][] c = new int[a.length][a[0].length];
    for (int i = 0; i < a.length; i++)
        for (int j = 0; j < a[0].length; j++) c[i][j] = a[i][j] - b[i][j];
    print(c);
}
    }
}
