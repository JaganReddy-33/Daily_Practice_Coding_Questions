import java.util.Scanner;

class Main {
    
    private static boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
    }

    public static int countVowels(String s, int index) {

        if (index == s.length()) {
            return 0;
        }

        int current = isVowel(s.charAt(index)) ? 1 : 0;
        return current + countVowels(s, index + 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine();
        
        System.out.println(countVowels(s, 0));
    }
}