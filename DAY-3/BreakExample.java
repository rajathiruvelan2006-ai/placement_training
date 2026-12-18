class BreakExample {
    public static void main(String[] args) {
        int i = 0;
        while (i < 6) {
            i++;
            if (i == 3) {
                break;
            }
            System.out.println(i);
        }
    }
}
