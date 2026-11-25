import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++) {
            arr[i] = scanner.nextInt();
        }

        printOddNumsSubarray(arr, n);
    }

    public static void printOddNumsSubarray(int[] arr, int n) {
        boolean found = false;

        for(int len=1; len<=n; len++) {
            for(int i=0; i<=n-len; i++) {
                int j = i+len-1;

                boolean allOdds = true;
                for(int k=i; k<=j; k++) {
                    if(arr[k]%2 == 0){
                        allOdds = false;
                        break;
                    }
                }
                if(allOdds) {
                    found = true;
                    for(int m=i; m<=j; m++) {
                        System.out.print(arr[m] + " ");
                    }
                    System.out.println();
                }
            }
        }

        if(!found) {
            System.out.print("None");
        }
    }
}