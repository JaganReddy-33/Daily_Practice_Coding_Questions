import java.util.Scanner;

class Main {
    public static int reverseBits(long n) {
        return Integer.reverse((int) n);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextLong()) {
            return;
        }
        long n = scanner.nextLong();
        System.out.println(reverseBits(n));
    }
}