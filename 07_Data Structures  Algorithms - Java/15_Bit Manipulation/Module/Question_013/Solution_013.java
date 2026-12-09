import java.util.Scanner;

class Main {
    public static boolean isSingleBitSet(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        System.out.println(isSingleBitSet(n));
    }
}