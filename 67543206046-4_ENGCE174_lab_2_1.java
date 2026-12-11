import java.util.Scanner;
class Main {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i = 1;
        int sum = 0;
        while (i <= n) {
            if (i <= n) {
                sum += i;
            }
            i++;
            sc.close();
        }
        System.out.println("Sum = " + sum);
    }
    
}