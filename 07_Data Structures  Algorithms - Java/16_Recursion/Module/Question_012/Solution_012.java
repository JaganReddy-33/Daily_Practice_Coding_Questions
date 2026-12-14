
import java.util.Scanner;

public class Main {

    static int countSubsets(int[] arr, int index, int sum,
                            int target, boolean picked) {

    
        if (index == arr.length) {
            if (sum == target && picked) {
                return 1;
            }
            return 0;
        }

        // Include current element
        int include = countSubsets(
            arr, index + 1,
            sum + arr[index], target, true
        );

        // Exclude current element
        int exclude = countSubsets(
            arr, index + 1,
            sum, target, picked
        );

        return include + exclude;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int target = sc.nextInt();

        int result = countSubsets(arr, 0, 0, target, false);
        System.out.println(result);
    }
}
