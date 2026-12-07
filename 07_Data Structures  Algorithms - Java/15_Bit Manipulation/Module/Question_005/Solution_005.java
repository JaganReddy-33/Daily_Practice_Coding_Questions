import java.util.Scanner;

class Main {

    public static int minBitsForBinary(int n) {
        return 32 - Integer.numberOfLeadingZeros(n);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        System.out.println(minBitsForBinary(n));
    }
}