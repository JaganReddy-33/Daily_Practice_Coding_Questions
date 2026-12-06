import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine().trim();
        int k = scanner.nextInt();

        if (k <= 1 || s.isEmpty()) {
            System.out.println("None");
            return;
        }

        int n = s.length();
        int maxLen = Math.min(k - 1, n);

        for (int len = 1; len <= maxLen; len++) {
            for (int i = 0; i <= n - len; i++) {
                System.out.println(s.substring(i, i + len));
            }
        }
    }
}