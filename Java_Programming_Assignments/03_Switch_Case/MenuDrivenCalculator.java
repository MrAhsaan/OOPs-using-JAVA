import java.util.Scanner;
public class MenuDrivenCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1.Add  2.Subtract  3.Multiply  4.Divide");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        System.out.print("Enter two numbers: ");
        double a = sc.nextDouble(), b = sc.nextDouble();
        switch (choice) {
            case 1: System.out.println("Result = " + (a + b)); break;
            case 2: System.out.println("Result = " + (a - b)); break;
            case 3: System.out.println("Result = " + (a * b)); break;
            case 4:
                if (b == 0) System.out.println("Cannot divide by zero");
                else System.out.println("Result = " + (a / b));
                break;
            default: System.out.println("Invalid choice");
        }
    }
}
