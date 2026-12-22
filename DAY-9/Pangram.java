import java.util.Scanner;

public class Pangram {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String input = sc.nextLine();
            boolean[] seen = new boolean[26];
            int distinctLetters = 0;

            for (int i = 0; i < input.length(); i++) {
                char ch = Character.toLowerCase(input.charAt(i));
                if (ch >= 'a' && ch <= 'z' && !seen[ch - 'a']) {
                    seen[ch - 'a'] = true;
                    distinctLetters++;
                }
            }

            System.out.println(distinctLetters == 26 ? "Pangram" : "Not Pangram");
        }
    }
}
