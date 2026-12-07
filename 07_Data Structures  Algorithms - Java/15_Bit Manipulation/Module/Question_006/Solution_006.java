import java.util.Scanner;

class Main {
    public static int maxValueByFlippingBit(int n) {
        int maxVal = n;
        for (int i = 0; i < 31; i++) {
            int mask = 1 << i;
            if (mask > n) {
                break;
            }
            if ((n & mask) == 0) {
                maxVal = Math.max(maxVal, n | mask);
            }
        }
        return maxVal;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        System.out.println(maxValueByFlippingBit(n));
    }
}