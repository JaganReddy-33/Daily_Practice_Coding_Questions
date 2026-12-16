import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        long nLong = n;
        long expectedSum = nLong * (nLong + 1) / 2;
        long expectedSqSum = nLong * (nLong + 1) * (2 * nLong + 1) / 6;

        long actualSum = 0;
        long actualSqSum = 0;
        for (int i = 0; i < n; i++) {
            long val = arr[i];
            actualSum += val;
            actualSqSum += val * val;
        }

        long diffAB = actualSum - expectedSum;

        long sqDiffAB = actualSqSum - expectedSqSum;
        long sumAB = sqDiffAB / diffAB;

        long A = (diffAB + sumAB) / 2;
        long B = A - diffAB;

        System.out.println("[" + A + ", " + B + "]");
    }
}