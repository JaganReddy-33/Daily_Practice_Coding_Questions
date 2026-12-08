import java.util.Scanner;

class Main {
    public static int countSetBits(int n) {
        return Integer.bitCount(n);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        System.out.println(countSetBits(n));
    }
}