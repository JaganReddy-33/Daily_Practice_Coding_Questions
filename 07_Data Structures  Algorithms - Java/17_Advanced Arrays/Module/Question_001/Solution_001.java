import java.util.*;

class Main {
    public static boolean hasPairWithSum(int[] arr, long target) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            long sum = (long) arr[left] + arr[right];
            if (sum == target) {
                return true;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        long target = scanner.nextLong();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        System.out.println(hasPairWithSum(arr, target) ? "Yes" : "No");
    }
}