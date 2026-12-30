
import java.util.Scanner;

public class SwapNumbers {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int a, b, temp;

        System.out.print("Enter first number: ");
        a = input.nextInt();

        System.out.print("Enter second number: ");
        b = input.nextInt();

        System.out.println("Before swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        temp = a;
        a = b;
        b = temp;

        System.out.println("After swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        input.close();
    }
}
