import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String str = scanner.nextLine();

        ASCIISumConcatenator(str);
    }

    public static void ASCIISumConcatenator(String str) {
        int acsiiSum = 0;
        for(int i=0; i<str.length(); i++) {
            acsiiSum += str.charAt(i);
        }
        System.out.print(str + acsiiSum);
    }
}