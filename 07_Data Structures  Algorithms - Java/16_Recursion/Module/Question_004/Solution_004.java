import java.util.*;

class Main {
    private static void findSubsets(int[] arr, int index, long currentSum, long target, List<Integer> currentSubset) {
        if (index == arr.length) {
            if (currentSum == target) {
                for (int i = 0; i < currentSubset.size(); i++) {
                    if (i > 0) {
                        System.out.print(" ");
                    }
                    System.out.print(currentSubset.get(i));
                }
                System.out.println();
            }
            return;
        }

        currentSubset.add(arr[index]);
        findSubsets(arr, index + 1, currentSum + arr[index], target, currentSubset);
        currentSubset.remove(currentSubset.size() - 1);

        findSubsets(arr, index + 1, currentSum, target, currentSubset);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        long x = scanner.nextLong();

        findSubsets(arr, 0, 0L, x, new ArrayList<>());
    }
}