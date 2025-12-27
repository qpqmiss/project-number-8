import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter sentence: ");
        String text = scanner.nextLine();

        String[] words = text.split("[\\s,.]+");

        if (words.length == 0) return;

        String minWord = words[0];
        String maxWord = words[0];

        for (String word : words) {
            if (word.length() < minWord.length()) minWord = word;
            if (word.length() > maxWord.length()) maxWord = word;
        }

        System.out.println("Shortest: " + minWord + " (" + minWord.length() + ")");
        System.out.println("Longest: " + maxWord + " (" + maxWord.length() + ")");
    }
}