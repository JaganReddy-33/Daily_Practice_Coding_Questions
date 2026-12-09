import java.util.Scanner;

class Main {
    public static int maxPowerOfTwo(int n) {
        if (n <= 0) {
            return 0;
        }
        return Integer.highestOneBit(n);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        System.out.println(maxPowerOfTwo(n));
    }
}