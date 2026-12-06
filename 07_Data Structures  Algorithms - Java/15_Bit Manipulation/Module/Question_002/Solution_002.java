import java.util.Scanner;

class Main {
    public static int hammingDistance(int a, int b) {
        return Integer.bitCount(a ^ b);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        System.out.println(hammingDistance(a, b));
    }
}