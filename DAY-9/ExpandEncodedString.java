import java.util.Scanner;

public class ExpandEncodedString {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            if (!sc.hasNext()) {
                return;
            }

            String encoded = sc.next();
            StringBuilder result = new StringBuilder();
            int segmentStart = 0;
            int index = 0;

            while (index < encoded.length()) {
                if (!Character.isDigit(encoded.charAt(index))) {
                    index++;
                    continue;
                }

                String segment = encoded.substring(segmentStart, index);
                int repeatCount = 0;
                while (index < encoded.length() && Character.isDigit(encoded.charAt(index))) {
                    repeatCount = repeatCount * 10 + (encoded.charAt(index) - '0');
                    index++;
                }

                for (int repeat = 0; repeat < repeatCount; repeat++) {
                    result.append(segment);
                }
                segmentStart = index;
            }

            result.append(encoded.substring(segmentStart));
            System.out.println(result);
        }
    }
}
