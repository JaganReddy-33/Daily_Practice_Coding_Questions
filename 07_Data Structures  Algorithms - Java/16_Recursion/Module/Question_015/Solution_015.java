import java.util.Scanner;

class Main {

    private static int josephusZeroIndexed(int n, int k) {

        if (n == 1) {
            return 0;
        }

        return (josephusZeroIndexed(n - 1, k) + k) % n;
    }

    public static int josephus(int n, int k) {

        return josephusZeroIndexed(n, k) + 1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();

        System.out.println(josephus(n, k));
    }
}