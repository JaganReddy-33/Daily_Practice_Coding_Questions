import java.util.Scanner;

class Main {
    private static void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    private static void permute(char[] arr, int start) {
        // Base case: fixed all positions up to the end of the array
        if (start == arr.length - 1) {
            System.out.println(new String(arr));
            return;
        }

        boolean[] swappedAtLevel = new boolean[256];
        for (int i = start; i < arr.length; i++) {
            // Skip duplicate characters at this recursion level
            if (swappedAtLevel[arr[i]]) {
                continue;
            }
            swappedAtLevel[arr[i]] = true;

            swap(arr, start, i);
            permute(arr, start + 1);
            swap(arr, start, i); // bac
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.next();
        permute(s.toCharArray(), 0);
    }
}