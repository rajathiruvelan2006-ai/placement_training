public class Question6 {
    public static void main(String[] args) {
        int i = 1;
        while (i < 8) {
            do {
                i++;
                if (i == 3) {
                    break;
                }
                System.out.println(i);
            } while (i < 5);
        }
    }
}
