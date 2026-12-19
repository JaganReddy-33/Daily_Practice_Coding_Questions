import java.util.*;

class Main {
    public static int maxNonAdjacentSum(int[] arr) {
        if (arr.length == 0) {
            return 0;
        }
        int prev2 = 0;
        int prev1 = 0;
        for (int num : arr) {
            int current = Math.max(prev1, prev2 + num);
            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        
        System.out.println(maxNonAdjacentSum(arr));
    }
}