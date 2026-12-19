import java.util.Scanner;

public class Divisibility {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if(a%5==0 && a%11==0){
            System.out.println("Divisible by both");
        }else if(a%5==0){
             System.out.println("Divisible by 5 only");
        }else if(a%11==0){
             System.out.println("Divisible by 11 only");
        }
        else{
            System.out.println("Not Divisible");
        }
    }
}
