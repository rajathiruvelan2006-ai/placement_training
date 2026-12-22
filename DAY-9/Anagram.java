import java.util.Scanner;

public class Anagram {
    private static int[] letterCounts(String value) {
        int[] counts = new int[26];
        for (int i = 0; i < value.length(); i++) {
            char ch = Character.toLowerCase(value.charAt(i));
            if (ch >= 'a' && ch <= 'z') {
                counts[ch - 'a']++;
            }
        }
        return counts;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String first = sc.nextLine();
            String second = sc.nextLine();
            boolean isAnagram = java.util.Arrays.equals(letterCounts(first), letterCounts(second));
            System.out.println(isAnagram ? "Anagram" : "Not Anagram");
        }
    }
}
