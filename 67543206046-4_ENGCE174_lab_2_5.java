import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n; col++) {
                if (col > 1) {
                    System.out.print(" ");
                }
                System.out.print(row * col);
            }
            System.out.println();
        }
        sc.close();
    }
}
