import java.util.Scanner;

class Main {
    public static int findMin(int[] arr, int index) {

        if (index == arr.length - 1) {
            return arr[index];
        }

        int minOfRest = findMin(arr, index + 1);

        return Math.min(arr[index], minOfRest);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);       
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        System.out.println(findMin(arr, 0));
    }
}