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
                char current = encoded.charAt(index);
                if (current < '0' || current > '9') {
                    index++;
                    continue;
                }

                String segment = encoded.substring(segmentStart, index);
                int repeatCount = 0;
                while (index < encoded.length()
                        && encoded.charAt(index) >= '0' && encoded.charAt(index) <= '9') {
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
