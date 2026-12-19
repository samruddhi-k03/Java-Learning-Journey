import java.util.Scanner;

public class ElectricityBill {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int units = sc.nextInt();

        switch (units/100) {
            case 0 :
                System.out.println(units*5);
                break;
            case 1 :
                System.out.println(500+(units-100)*7);
                break;
            case 2 :
                System.out.println(1200+(units-200)*10);
                break;
            case 3 :
                System.out.println(2200+(units-300)*12);
                break;
            default:
                System.out.println("Electricity Bill For This Month");
                break;
        }
    }
}
