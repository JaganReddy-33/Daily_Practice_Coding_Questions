import java.util.*;

class Main {
    public static long largestSumAfterKNegations(int[] nums, int k) {
        Arrays.sort(nums);
        int i = 0;

        while (i < nums.length && k > 0 && nums[i] < 0) {
            nums[i] = -nums[i];
            i++;
            k--;
        }

        long sum = 0;
        int minAbs = Integer.MAX_VALUE;
        for (int num : nums) {
            sum += num;
            minAbs = Math.min(minAbs, Math.abs(num));
        }

        if (k % 2 == 1) {
            sum -= 2L * minAbs;
        }

        return sum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = scanner.nextInt();
        }

        System.out.println(largestSumAfterKNegations(nums, k));
    }
}