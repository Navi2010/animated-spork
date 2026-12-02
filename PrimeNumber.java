import java.util.Scanner;

public class PrimeNumber {
    private static boolean isPrime(int num){
        for(int i = 2; i<num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    static void main() {
        Scanner kb = new Scanner(System.in);
        System.out.print("enter a number: ");
        int num = kb.nextInt();

        for(int i = 2; i <= num; i++){
            if(isPrime(i)){
                System.out.println(i);
            }
        }
    }
}
