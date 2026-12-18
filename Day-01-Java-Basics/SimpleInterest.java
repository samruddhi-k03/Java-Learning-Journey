import java.util.Scanner;

public class SimpleInterest {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter principal amount: ");;
        double P = sc.nextDouble();

        System.out.println("Enter annual interest rate: ");;
        double R = sc.nextDouble();

        System.out.println("Enter time in years: ");;
        double T = sc.nextDouble();

        double si = (P*R*T)/100;
        System.out.println("Simple Interest = " + si);
    
}

}