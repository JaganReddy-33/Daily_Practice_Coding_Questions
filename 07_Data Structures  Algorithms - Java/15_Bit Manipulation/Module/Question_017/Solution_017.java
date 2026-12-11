import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int k = scanner.nextInt();

        int result = (int) ((1L << k) - 1);
        System.out.println(result);
    }
}