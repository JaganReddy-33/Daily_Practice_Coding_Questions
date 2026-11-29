import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String str = scanner.nextLine();

        NumericASCIIReplacer(str);
    }

    public static void NumericASCIIReplacer(String str) {
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<str.length(); i++) {
            char ch = str.charAt(i);
            if(Character.isDigit(ch)) {
                sb.append((int) ch);
            } else {
                sb.append(Character.toLowerCase(ch));
            }
        }
        System.out.print(sb.toString());
    }
}