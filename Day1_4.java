import java.util.Scanner;

public class Day1_4 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("enter the a : ");
        int a = scanner.nextInt();

        System.out.println("Enter the b : ");
        int b = scanner.nextInt();

        int temp = a;
        a = b;
        b = temp;

        System.out.println("value Of a = " + a + " Value Of b = " + b);


    }


}
