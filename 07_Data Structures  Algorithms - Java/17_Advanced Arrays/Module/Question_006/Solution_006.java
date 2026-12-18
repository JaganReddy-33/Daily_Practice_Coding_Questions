import java.util.*;

class Main {
    public static List<Integer> countDistinctInWindows(int[] arr, int k) {
        List<Integer> result = new ArrayList<>();
        Map<Integer, Integer> freq = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            freq.put(arr[i], freq.getOrDefault(arr[i], 0) + 1);

            if (i >= k) {
                int outVal = arr[i - k];
                int count = freq.get(outVal);
                if (count == 1) {
                    freq.remove(outVal);
                } else {
                    freq.put(outVal, count - 1);
                }
            }

            if (i >= k - 1) {
                result.add(freq.size());
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        List<Integer> counts = countDistinctInWindows(arr, k);
        for (int i = 0; i < counts.size(); i++) {
            System.out.print(counts.get(i)+" ");
        }
        System.out.println();
    }
}