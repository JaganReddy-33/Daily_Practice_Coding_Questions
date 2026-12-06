import java.util.Scanner;

class Main {

    public static boolean hasOppositeSigns(int a, int b) {
        return (a ^ b) < 0;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        System.out.println(hasOppositeSigns(a, b));
    }
}