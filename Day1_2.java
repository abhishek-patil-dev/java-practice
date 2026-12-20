import java.util.Scanner;

public class Day1_2 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a name : ");
        String name = scanner.nextLine();


        System.out.println("Enter the age : ");
        int age = scanner.nextInt();

        System.out.println("Hello " + name + ", you are " + age + " years old.");
    }
}
