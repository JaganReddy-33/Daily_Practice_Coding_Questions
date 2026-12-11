import java.util.Scanner;

class Main {
    public static int countNumbersWithOneBitSet(long n) {
        int count = 0;
        long powerOfTwo = 1; 

        while (powerOfTwo <= n) {
            count++;
            powerOfTwo <<= 1; 
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long n = scanner.nextLong();
        System.out.println(countNumbersWithOneBitSet(n));
    }
}