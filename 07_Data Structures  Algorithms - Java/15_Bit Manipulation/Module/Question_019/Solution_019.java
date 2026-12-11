import java.util.Scanner;

class Main {
    private static long countUpTo(long x, int k) {
        if (x < 0 || k < 0 || k > 30) {
            return 0;
        }

        long count = 0;
        int setBitsSoFar = 0;

        for (int bit = 30; bit >= 0; bit--) {
            if (((x >> bit) & 1L) == 1L) {
                int remainingBitsToSet = k - setBitsSoFar;
                if (remainingBitsToSet >= 0 && remainingBitsToSet <= bit) {
                    count += nCr(bit, remainingBitsToSet);
                }
                setBitsSoFar++;
            }
        }

        if (setBitsSoFar == k) {
            count++;
        }

        return count;
    }

    private static long nCr(int n, int r) {
        if (r < 0 || r > n) {
            return 0;
        }
        r = Math.min(r, n - r);
        long res = 1;
        for (int i = 1; i <= r; i++) {
            res = res * (n - r + i) / i;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long l = scanner.nextLong();
        long r = scanner.nextLong();
        int k = scanner.nextInt();

        long ans = countUpTo(r, k) - countUpTo(l - 1, k);
        System.out.println(ans);
    }
}