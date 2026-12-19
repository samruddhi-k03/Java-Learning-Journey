import java.util.Scanner;

public class ATMWithdrawal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int balance = 10000;

        System.out.println("----- Welcome to ATM -----");
        System.out.println("Available Balance = Rs. " + balance);

        System.out.print("Enter withdrawal amount: ");
        int amount = sc.nextInt();

        if (amount <= 0) {
            System.out.println("Invalid Amount");
        }
        else if (amount > balance) {
            System.out.println("Insufficient Balance");
        }
        else if (amount % 100 != 0) {
            System.out.println("Enter amount in multiples of 100");
        }
        else {
            balance = balance - amount;

            System.out.println("Transaction Successful");
            System.out.println("Amount Withdrawn = Rs. " + amount);
            System.out.println("Remaining Balance = Rs. " + balance);
        }
    }
}