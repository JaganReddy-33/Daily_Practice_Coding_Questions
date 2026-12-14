import java.util.Scanner;

class Main {
    public static long power(long base, long exp) {

        if (exp == 0) {
            return 1L;
        }

        long half = power(base, exp / 2);
        long result = half * half;

        if (exp % 2 != 0) {
            result *= base;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        long base = scanner.nextLong();
        long exp = scanner.nextLong();

        System.out.println(power(base, exp));
    }
}