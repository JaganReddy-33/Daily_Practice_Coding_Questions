import java.util.Scanner;

class Main {
    public static int smallestIntegerWithSetBits(int a, int b) {
        int targetSetBits = Integer.bitCount(b);
        int x = a;
        while (Integer.bitCount(x) != targetSetBits) {
            x++;
        }
        return x;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        System.out.println(smallestIntegerWithSetBits(a, b));
    }
}