import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] badWords = {"писи", "сиси", "попы"};

        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        for (String word : badWords) {
            text = text.replaceAll("(?i)" + word, "[CENSORED]");
        }

        System.out.println("Clean text: " + text);
    }
}