import java.util.Scanner;

public class NthPrimeNumber {
    static boolean prime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a value:");
        int n = scanner.nextInt();
        if (n <= 0) { System.out.println("Invalid input"); return; }
        int count = 0, number = 1;
        while (count < n) {
            number++;
            if (prime(number)) count++;
        }
        System.out.println(number);
    }
}
