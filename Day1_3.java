import java.util.Scanner;

public class Day1_3 {
    public static void main(String[] args){


        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the radius : ");
        double radius = scanner.nextDouble();


        System.out.println("Area of the circle : " + 3.14*radius*radius);

    }
}
