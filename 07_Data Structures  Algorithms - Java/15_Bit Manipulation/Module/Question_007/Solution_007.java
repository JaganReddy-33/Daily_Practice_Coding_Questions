import java.util.Scanner;

class Main {
    public static int minBitsToFlip(int a, int b) {
        return Integer.bitCount(a ^ b);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        System.out.println(minBitsToFlip(a, b));
    }
}