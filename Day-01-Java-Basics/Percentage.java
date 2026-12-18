import java.util.Scanner;
public class Percentage {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 5 subjects marks:");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        double d = sc.nextDouble();
        double e = sc.nextDouble();
        double marks = a+b+c+d+e;
        double percentage = (marks/500) * 100;
        System.out.println("Total marks :" + marks);
        System.out.println("Percentage :" + percentage);
    }
    
}
