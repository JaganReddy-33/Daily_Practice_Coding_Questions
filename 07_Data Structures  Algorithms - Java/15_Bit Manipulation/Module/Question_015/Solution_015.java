import java.util.*;

class Main {
    public static int countFlips(int a, int b) {
        int diff = a ^ b;
        return Integer.bitCount(diff);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();

        System.out.println(countFlips(a, b));
    }
}