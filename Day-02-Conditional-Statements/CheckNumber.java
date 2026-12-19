import java.util.Scanner;

public class CheckNumber {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int Number = sc.nextInt();

        if(Number == 0){
            System.out.println("zero");
        
        }else if(Number > 0 ){
             System.out.println("Positive");
        }else{
             System.out.println("Negative");
        }
    }
    
}
