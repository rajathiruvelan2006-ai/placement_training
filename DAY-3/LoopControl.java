public class LoopControl {
    public static void main(String[] args) {
        System.out.println("Break:");
        int i = 0;
        while (i < 6) {
            i++;
            if (i == 3) {
                break;
            }
            System.out.println(i);
        }

        System.out.println("Continue:");
        i = 0;
        while (i < 6) {
            i++;
            if (i == 3) {
                continue;
            }
            System.out.println(i);
        }

        System.out.println("Labeled break:");
        i = 0;
        int j = 0;
        outer:
        while (i < 6) {
            i++;
            while (j < 5) {
                j++;
                if (j == 3) {
                    break outer;
                }
                System.out.println(i);
            }
        }
    }
}
