import java.util.Scanner;

class Main {
    public static long sumOfDigits(long n) {
        if (n < 0) {
            n = -n;
        }
        if (n == 0) {
            return 0;
        }
        return (n % 10) + sumOfDigits(n / 10);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long n = scanner.nextLong();
        System.out.println(sumOfDigits(n));
    }
}