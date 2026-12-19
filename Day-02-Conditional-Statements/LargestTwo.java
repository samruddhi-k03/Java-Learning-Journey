import java.util.Scanner;

public class LargestTwo {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        if( a > b){
            System.out.println("First number is greater");

        }else if( a < b){
             System.out.println("First number is Smaller");
        }else{
             System.out.println("First number is Equal");
        }
    }
    
}
