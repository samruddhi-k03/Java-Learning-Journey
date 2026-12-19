import java.util.Scanner;

public class VotingEligibility {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int Age = sc.nextInt();

        if( Age >= 18){
            System.out.println("Eligible");
        
        }else {
            System.out.println( "Not Eligible Wait " +(18-Age) + " years for voting" );
        }
    }
    
}
