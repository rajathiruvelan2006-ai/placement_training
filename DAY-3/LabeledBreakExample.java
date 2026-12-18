class LabeledBreakExample {
    public static void main(String[] args) {
        int i = 0;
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
