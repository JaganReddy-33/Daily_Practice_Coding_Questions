import java.util.Scanner;

class Main {
    public static int findKthBit(int n, int k) {
        return (n >> k) & 1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();
        System.out.println(findKthBit(n, k));
    }
}