import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        int maxXor = 0;
        int mask = 0;
        Set<Integer> prefixes = new HashSet<>();

        for (int i = 30; i >= 0; i--) {
            mask |= (1 << i);
            prefixes.clear();

            for (int num : arr) {
                prefixes.add(num & mask);
            }

            int candidate = maxXor | (1 << i);

            for (int prefix : prefixes) {
                if (prefixes.contains(prefix ^ candidate)) {
                    maxXor = candidate;
                    break;
                }
            }
        }

        System.out.println(maxXor);
    }
}