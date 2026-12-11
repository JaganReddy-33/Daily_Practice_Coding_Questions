import java.util.*;

class Main {
    public static int countNumbersWithKBits(int n, int k) {
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (Integer.bitCount(i) == k) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();

        System.out.println(countNumbersWithKBits(n, k));
    }
}