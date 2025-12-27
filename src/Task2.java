import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter string: ");
        String text = scanner.nextLine();

        StringBuilder reversed = new StringBuilder(text).reverse();

        System.out.println("Reversed: " + reversed);
    }
}