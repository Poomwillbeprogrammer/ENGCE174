import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc  = new Scanner (System.in);
        int [] numbers = new int [8] ;
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = sc.nextInt();
        }
        sc.close();
        
        int target = numbers[7]; 
        int count = 0;     
        for ( int i = 0 ; i < 7; i++) {
            if (numbers[i] == target) {
                count++;
            }
        }
        System.out.println(count);
        
    }
    
}
