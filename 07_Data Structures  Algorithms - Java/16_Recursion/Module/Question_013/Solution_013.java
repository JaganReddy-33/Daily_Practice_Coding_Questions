import java.util.Scanner;

class Main {
    private static void generateCombinations(String s, int k, int start, StringBuilder current) {

        if (current.length() == k) {
            System.out.println(current.toString());
            return;
        }

        for (int i = start; i < s.length(); i++) {
            current.append(s.charAt(i));
            generateCombinations(s, k, i + 1, current);
            current.deleteCharAt(current.length() - 1);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.next();
        int k = scanner.nextInt();

        generateCombinations(s, k, 0, new StringBuilder());
    }
}