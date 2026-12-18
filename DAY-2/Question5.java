public class Question5 {
    public static void main(String[] args) {
        int n = 2;
        int sum = 10;

        switch (n) {
            case 1:
                sum += 5;
            case 2:
                sum += 9;
            case 3:
                sum += 8;
            default:
                sum -= 5;
        }

        System.out.println(sum);
    }
}
