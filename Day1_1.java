import java.util.Scanner;

public class Day1_1 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter First Number:  ");
        int number = scanner.nextInt();

        System.out.println("Enter second number:  ");
        int number1 = scanner.nextInt();

        int Sum = number + number1;

        System.out.println("Sum Of two numbers: " + Sum);

        scanner.close();


    }
}
