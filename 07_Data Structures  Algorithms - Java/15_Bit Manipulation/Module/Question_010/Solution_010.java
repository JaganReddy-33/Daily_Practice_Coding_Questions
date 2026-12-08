import java.util.Scanner;

class Main {
    public static long countTotalSetBits(long n) {
        if (n <= 0) {
            return 0;
        }
        long total = 0;
        long power = 1;
        while (power <= n) {
            long cycle = power << 1;
            long fullCycles = (n + 1) / cycle;
            long remainder = (n + 1) % cycle;
            total += fullCycles * power + Math.max(0L, remainder - power);
            power <<= 1;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long n = scanner.nextLong();
        System.out.println(countTotalSetBits(n));
    }
}