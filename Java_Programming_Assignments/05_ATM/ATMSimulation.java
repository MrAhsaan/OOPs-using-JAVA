import java.util.Scanner;
public class ATMSimulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 1000.0;
        int choice;
        do {
            System.out.println("\n1.Check Balance  2.Deposit  3.Withdraw  4.Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1: System.out.println("Balance = Rs. " + balance); break;
                case 2:
                    System.out.print("Enter deposit amount: ");
                    double deposit = sc.nextDouble();
                    if (deposit > 0) { balance += deposit; System.out.println("Deposit successful"); }
                    else System.out.println("Enter a positive amount");
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double amount = sc.nextDouble();
                    if (amount <= 0) System.out.println("Enter a positive amount");
                    else if (amount > balance) System.out.println("Insufficient balance");
                    else { balance -= amount; System.out.println("Please collect your cash"); }
                    break;
                case 4: System.out.println("Thank you"); break;
                default: System.out.println("Invalid choice");
            }
        } while (choice != 4);
    }
}
