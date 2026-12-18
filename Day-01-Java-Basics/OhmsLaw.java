import java.util.Scanner;
public class OhmsLaw {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter current in amperes: ");
        double current = sc.nextDouble();

        System.out.print("Enter resistance in ohms: ");
        double resistance = sc.nextDouble();

        double voltage = current * resistance;

        System.out.println("Voltage = " + voltage + " V");
    
}
}