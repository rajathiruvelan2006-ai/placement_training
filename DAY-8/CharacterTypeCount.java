import java.util.Scanner;

public class CharacterTypeCount {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String value = sc.nextLine();
            int upper = 0;
            int lower = 0;
            int digit = 0;
            int space = 0;
            int special = 0;

            for (int i = 0; i < value.length(); i++) {
                char ch = value.charAt(i);
                if (Character.isUpperCase(ch)) {
                    upper++;
                } else if (Character.isLowerCase(ch)) {
                    lower++;
                } else if (ch >= '0' && ch <= '9') {
                    digit++;
                } else if (ch == ' ') {
                    space++;
                } else {
                    special++;
                }
            }

            System.out.println(upper + " " + lower + " " + digit + " " + space + " " + special);
        }
    }
}
