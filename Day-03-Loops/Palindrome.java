import java.util.Scanner;
public class Palindrome {

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int reverse = 0;
        int original = n;
        while(n > 0){
            int digit = n % 10;
            reverse = reverse * 10 + digit;
            n = n / 10;
        }
        System.out.println(reverse);
        if(original == reverse){
        System.out.println("palindrome");
    }
    }
}


