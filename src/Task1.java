import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter string: ");
        String text = scanner.nextLine();

        String cleanText = text.replaceAll("\\s+", "").toLowerCase();
        StringBuilder reversed = new StringBuilder(cleanText).reverse();

        if (cleanText.equals(reversed.toString())) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a palindrome");
        }
    }
}