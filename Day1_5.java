import java.util.Scanner;

public class Day1_5 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the values of P , R , T : ");

        double p = scanner.nextDouble();
        double r = scanner.nextDouble();
        double t = scanner.nextDouble();

        double si = (p * r * t)/100;

        System.out.println("Simple interest = " + si);
    }
}
