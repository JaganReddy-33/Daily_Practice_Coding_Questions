import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Main {
    private static void printSubset(List<Integer> current) {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        for (int i = 0; i < current.size(); i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(current.get(i));
        }
        sb.append(']');
        System.out.println(sb.toString());
    }

    private static void generatePowerSet(int[] arr, int index, List<Integer> current) {

        if (index == arr.length) {
            printSubset(current);
            return;
        }

        generatePowerSet(arr, index + 1, current);

        current.add(arr[index]);
        generatePowerSet(arr, index + 1, current);
        current.remove(current.size() - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        generatePowerSet(arr, 0, new ArrayList<>());
    }
}